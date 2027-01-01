package io.github.uzolife.nix_tube.data.local.dao

data class ChannelLatestUploadRow(
    val channelId: String,
    val latestUploadAt: Long,
)
