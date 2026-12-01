package com.moviro.app.ui.settings

import android.content.Context
import androidx.activity.compose.LocalActivity
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.fragment.app.FragmentActivity
import com.moviro.app.CommonActivity.activity
import com.moviro.app.CommonActivity.onDialogDismissedEvent
import com.moviro.app.R
import com.moviro.app.syncproviders.AccountManager.Companion.aniListApi
import com.moviro.app.syncproviders.AccountManager.Companion.animeSkipApi
import com.moviro.app.syncproviders.AccountManager.Companion.kitsuApi
import com.moviro.app.syncproviders.AccountManager.Companion.malApi
import com.moviro.app.syncproviders.AccountManager.Companion.openSubtitlesApi
import com.moviro.app.syncproviders.AccountManager.Companion.simklApi
import com.moviro.app.syncproviders.AccountManager.Companion.subDlApi
import com.moviro.app.syncproviders.PlainAuthRepo
import com.moviro.app.syncproviders.SubtitleRepo
import com.moviro.app.syncproviders.SyncRepo
import com.moviro.app.ui.settings.SettingsAccount.Companion.addAccount
import com.moviro.app.ui.settings.SettingsAccount.Companion.showLoginInfo
import com.moviro.app.utils.AppContextUtils.html
import com.moviro.app.utils.BackupUtils
import com.moviro.app.utils.BiometricAuthenticator
import com.moviro.app.utils.BiometricAuthenticator.authCallback
import com.moviro.app.utils.BiometricAuthenticator.biometricPrompt
import com.moviro.app.utils.BiometricAuthenticator.deviceHasPasswordPinLock
import com.moviro.app.utils.BiometricAuthenticator.isAuthEnabled
import com.moviro.app.utils.BiometricAuthenticator.promptInfo
import com.moviro.app.utils.BiometricAuthenticator.startBiometricAuthentication
import com.moviro.app.utils.SingleSelectionHelper.showBottomDialogText
import com.moviro.shared.AppSettings
import com.moviro.shared.compose.PHONE
import com.moviro.shared.compose.isLayout
import com.moviro.shared.rememberAppSettings
import com.mihon.presentation.settings.Preference
import com.mihon.presentation.settings.SearchableSettings
import kotlinx.collections.immutable.persistentListOf

object SettingsAccountScreen : SearchableSettings, BiometricAuthenticator.BiometricCallback {
    val syncApis = persistentListOf(
        SyncRepo(malApi),
        SyncRepo(kitsuApi),
        SyncRepo(aniListApi),
        SyncRepo(simklApi),
        SubtitleRepo(openSubtitlesApi),
        SubtitleRepo(subDlApi),
        PlainAuthRepo(animeSkipApi),
    )
    private fun updateAuthPreference(context: Context, enabled: Boolean) {
        val settings = AppSettings(context)
        settings.security.biometrics.set(enabled)
    }

    override fun onAuthenticationError() {
        val context = activity ?: return
        updateAuthPreference(context, !isAuthEnabled(context))
    }

    override fun onAuthenticationSuccess() {
        val context = activity ?: return

        if (isAuthEnabled(context)) {
            updateAuthPreference(context, true)
            BackupUtils.backup(context)
            context.showBottomDialogText(
                context.getString(R.string.biometric_setting),
                context.getString(R.string.biometric_warning).html()
            ) { onDialogDismissedEvent }
        } else {
            updateAuthPreference(context, false)
        }
    }

    @Composable
    override fun getTitleRes(): String = stringResource(R.string.category_sync_services)

    @Composable
    override fun getPreferences(): List<Preference> {
        val settings = rememberAppSettings()
        val activity = LocalActivity.current
        val context = LocalContext.current
        val hasSecurity = remember(context) {
            try {
                deviceHasPasswordPinLock(context)
            } catch (_ : Throwable) {
                // e.g preview
                false
            }
        }

        return persistentListOf(
            Preference.PreferenceGroup(
                title = stringResource(R.string.pref_category_sync_services),
                preferenceItems = syncApis.map { api ->
                    Preference.PreferenceItem.TextPreference(
                        title = api.name,
                        icon = api.icon?.let { painterResource(it) },
                        onClick = {
                            val activity = activity ?: return@TextPreference
                            val info = api.authUser()
                            val index =
                                api.accounts.indexOfFirst { account -> account.user.id == info?.id }
                            if (api.accounts.isNotEmpty()) {
                                showLoginInfo(activity, api, info, index)
                            } else {
                                addAccount(activity, api)
                            }
                        })
                },
            ), Preference.PreferenceGroup(
                enabled = hasSecurity && isLayout(PHONE),
                title = stringResource(R.string.pref_category_security),
                preferenceItems = persistentListOf(
                    Preference.PreferenceItem.SwitchPreference(
                        preference = settings.security.biometrics,
                        title = stringResource(R.string.biometric_setting),
                        subtitle = stringResource(R.string.biometric_setting_summary),
                        icon = painterResource(R.drawable.ic_fingerprint),
                        onValueChanged = { _ ->
                            val activity =
                                activity as? FragmentActivity ?: return@SwitchPreference false

                            if (deviceHasPasswordPinLock(activity)) {
                                startBiometricAuthentication(
                                    activity, R.string.biometric_authentication_title, false
                                )
                                promptInfo?.let {
                                    authCallback = this
                                    biometricPrompt?.authenticate(it)
                                }
                            }

                            return@SwitchPreference true
                        })
                )
            )
        )
    }
}
