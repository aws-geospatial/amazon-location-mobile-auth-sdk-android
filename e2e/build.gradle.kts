plugins {
  // Same versions as the SDK's own build, so the composite build resolves one
  // set of plugins.
  id("org.jetbrains.kotlin.android") version "2.4.21" apply false
  id("com.android.library") version "9.5.3" apply false
}
