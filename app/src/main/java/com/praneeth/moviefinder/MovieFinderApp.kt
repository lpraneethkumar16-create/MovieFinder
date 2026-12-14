package com.praneeth.moviefinder

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Entry point of the whole dependency graph.
 *
 * @HiltAndroidApp makes Hilt generate `Hilt_MovieFinderApp` at compile time. That generated
 * base class creates the SingletonComponent (the app-wide container) in onCreate(),
 * before any Activity exists. Every other Hilt component is a child of this one.
 */
@HiltAndroidApp
class MovieFinderApp : Application()
