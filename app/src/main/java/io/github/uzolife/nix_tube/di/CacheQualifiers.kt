package io.github.uzolife.nix_tube.di

import javax.inject.Qualifier

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class PlayerCache

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class MusicCache

@Qualifier
@Retention(AnnotationRetention.BINARY)
annotation class DownloadCache
