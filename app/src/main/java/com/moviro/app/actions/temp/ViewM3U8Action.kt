package com.moviro.app.actions.temp

import android.content.Context
import android.content.Intent
import com.moviro.app.R
import com.moviro.app.actions.VideoClickAction
import com.moviro.app.actions.makeTempM3U8Intent
import com.moviro.app.ui.result.LinkLoadingResult
import com.moviro.app.ui.result.ResultEpisode
import com.moviro.app.utils.txt

object ViewM3U8Action: VideoClickAction() {
    override val name = txt(R.string.episode_action_play_in_format, "m3u8 player")

    override val isPlayer = true

    override fun shouldShow(context: Context?, video: ResultEpisode?) = true

    override suspend fun runAction(
        context: Context?,
        video: ResultEpisode,
        result: LinkLoadingResult,
        index: Int?
    ) {
        if (context == null) return
        val i = Intent(Intent.ACTION_VIEW)
        makeTempM3U8Intent(context, i, result)
        launch(i)
    }
}