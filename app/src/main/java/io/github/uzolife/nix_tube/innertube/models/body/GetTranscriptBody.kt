package io.github.uzolife.nix_tube.innertube.models.body

import io.github.uzolife.nix_tube.innertube.models.Context
import kotlinx.serialization.Serializable

@Serializable
data class GetTranscriptBody(
    val context: Context,
    val params: String,
)
