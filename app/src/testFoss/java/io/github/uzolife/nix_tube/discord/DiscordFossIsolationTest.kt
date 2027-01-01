package io.github.uzolife.nix_tube.discord

import com.google.common.truth.Truth.assertThat
import org.junit.Test

class DiscordFossIsolationTest {
    @Test
    fun `foss classpath excludes functional Discord implementation`() {
        val forbiddenClasses = listOf(
            "io.github.uzolife.nix_tube.discord.DiscordTokenStore",
            "io.github.uzolife.nix_tube.discord.DiscordAuthTokens",
            "io.github.uzolife.nix_tube.discord.DiscordPlaybackSource",
            "io.github.uzolife.nix_tube.discord.DiscordPresenceCoordinator",
            "io.github.uzolife.nix_tube.discord.KizzyDiscordPresenceTransport",
            "io.github.uzolife.nix_tube.discord.KizzyGatewayProtocol",
        )

        forbiddenClasses.forEach { className ->
            assertThat(runCatching { Class.forName(className) }.isFailure).isTrue()
        }
    }

    @Test
    fun `foss runtime reports Discord unavailable`() {
        assertThat(DiscordPresenceRuntime.settingsState.value.isAvailable).isFalse()
        assertThat(DiscordPresenceRuntime.settingsState.value.isEnabled).isFalse()
        assertThat(DiscordPresenceRuntime.settingsState.value.summary)
            .isEqualTo(DiscordSettingsSummary.UNAVAILABLE)
    }
}
