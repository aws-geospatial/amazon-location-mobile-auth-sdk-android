plugins {
  // Same versions as the SDK's own build, so the composite build resolves one
  // set of plugins.
  id("org.jetbrains.kotlin.android") version "1.9.21" apply false
  id("com.android.library") version "8.3.2" apply false
}
