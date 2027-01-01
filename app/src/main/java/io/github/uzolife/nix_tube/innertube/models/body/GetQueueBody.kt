package io.github.uzolife.nix_tube.innertube.models.body

import io.github.uzolife.nix_tube.innertube.models.Context
import kotlinx.serialization.Serializable

@Serializable
data class GetQueueBody(
    val context: Context,
    val videoIds: List<String>?,
    val playlistId: String?,
)
