# BeatOn does not use R8/ProGuard (isMinifyEnabled = false in app/build.gradle.kts), so no rules are needed.
# The code has no reflection, no serialization and no third-party libraries. If you enable minification later,
# nothing has to be kept explicitly: the Activity is kept through the manifest, resources are referenced via R.
