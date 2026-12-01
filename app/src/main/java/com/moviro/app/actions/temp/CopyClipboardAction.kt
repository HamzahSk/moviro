package com.moviro.app.actions.temp

import android.content.Context
import com.moviro.app.actions.VideoClickAction
import com.moviro.app.ui.result.LinkLoadingResult
import com.moviro.app.ui.result.ResultEpisode
import com.moviro.app.utils.txt
import com.moviro.app.utils.UIHelper.clipboardHelper

object CopyClipboardAction: VideoClickAction() {
    override val name = txt("Copy to clipboard")

    override val oneSource = true

    override fun shouldShow(context: Context?, video: ResultEpisode?) = true

    override suspend fun runAction(
        context: Context?,
        video: ResultEpisode,
        result: LinkLoadingResult,
        index: Int?
    ) {
        if (index == null) return
        val link = result.links.getOrNull(index) ?: return
        clipboardHelper(txt(link.name), link.url)
    }
}