package com.shorttv.box.drama.shortquick.utils

import android.content.Context

object UnlockEpisodeManager {
    private const val UNLIMITED_REWARDS = Int.MAX_VALUE

    fun canWatchReward(context: Context): Boolean {
        return true
    }

    fun incrementRewardCount(context: Context) {
        // Episodes are always unlocked, so reward views do not need to be counted.
    }

    fun getRemainingRewards(context: Context): Int {
        return UNLIMITED_REWARDS
    }
}
