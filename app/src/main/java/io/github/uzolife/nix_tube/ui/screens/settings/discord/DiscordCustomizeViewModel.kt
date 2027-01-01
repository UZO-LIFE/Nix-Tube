package io.github.uzolife.nix_tube.ui.screens.settings.discord

import dagger.hilt.android.lifecycle.HiltViewModel
import io.github.uzolife.nix_tube.discord.DiscordCustomization
import io.github.uzolife.nix_tube.discord.DiscordPresenceController
import io.github.uzolife.nix_tube.ui.screens.settings.SettingsViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class DiscordCustomizeViewModel
    @Inject
    constructor(
        private val discord: DiscordPresenceController,
    ) : SettingsViewModel() {
        val customization: StateFlow<DiscordCustomization> = discord.customization

        fun update(transform: (DiscordCustomization) -> DiscordCustomization) = write { discord.updateCustomization(transform) }
    }
