package com.lagradost.cloudstream3.plugins

/**
 * Binary compatibility entry point for existing CloudStream Android extensions.
 *
 * The host application is MovieRo, but compiled .cs3 files still extend this exact JVM
 * class name. Inheriting the host implementation also preserves Android load(context),
 * resources and settings dispatch without rewriting extension archives.
 */
abstract class Plugin : com.moviro.app.plugins.Plugin()
