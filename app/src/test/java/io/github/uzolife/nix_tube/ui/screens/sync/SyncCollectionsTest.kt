package io.github.uzolife.nix_tube.ui.screens.sync

import com.google.common.truth.Truth.assertThat
import io.github.uzolife.nix_tube.sync.protocol.SyncCollection
import org.junit.Test

class SyncCollectionsTest {
    @Test
    fun `an Android receiver accepts everything the picker lets a sender choose`() {
        assertThat(SyncCollection.ANDROID_SYNCABLE).containsAtLeastElementsIn(COLLECTION_KEYS)
    }
}
