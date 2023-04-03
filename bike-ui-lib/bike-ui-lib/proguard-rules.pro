# required for replacing elements in PreferenceFragment
-keep class org.codelinaro.bike.ui.preference.CarUiDropDownPreference {*;}
-keep class org.codelinaro.bike.ui.preference.CarUiListPreference {*;}
-keep class org.codelinaro.bike.ui.preference.CarUiMultiSelectListPreference {*;}
-keep class org.codelinaro.bike.ui.preference.CarUiEditTextPreference {*;}
-keep class org.codelinaro.bike.ui.preference.CarUiSwitchPreference {*;}
-keep class org.codelinaro.bike.ui.preference.CarUiPreference {*;}
-keep class org.codelinaro.bike.ui.preference.** extends org.codelinaro.bike.ui.preference.CarUiPreference {*;}

# required for default scrollbar implementation.
-keep class org.codelinaro.bike.ui.recyclerview.DefaultScrollBar {*;}

# required for MenuItem click listeners
-keepclasseswithmembers class * extends android.app.Activity {
  public void * (org.codelinaro.bike.ui.toolbar.MenuItem);
}

# We dynamically link the oem apis, and proguard can't see them
# when running, so it errors out without -dontwarn
-dontwarn com.android.car.ui.plugin.oemapis.**

# Required because the static lib doesn't call most of the methods
# on adapters, but instead passes it to the plugin, where they
# are called. Since proguard can't even see that those methods are
# overriding oem api interfaces (since the oem apis are dynamically
# linked and marked with -dontwarn), it thinks they're unused.
-keep class org.codelinaro.bike.ui.**AdapterV* {*;}

# required for accessing oem apis
-keep class org.codelinaro.bike.ui.pluginsupport.OemApiUtil {*;}

# Required for AppCompat instantiating our layout inflater factory,
# Otherwise it will be obfuscated and the reference to it in xml won't match
-keep class org.codelinaro.bike.ui.CarUiLayoutInflaterFactory {*;}

# Required for reflection code in CarUiInstaller
-keep class org.codelinaro.bike.ui.baselayout.Insets {*;}
-keep class org.codelinaro.bike.ui.core.BaseLayoutController {*;}

# Required for car-lib APIs
# One of the GAS apps is failing during obfuscation by CrossReferenceValidator.
# The root cause is unknown, and the suggestion from the team was to
# suppress this warning.
-dontwarn codelinaro.bike.Bike

# This is needed so proguard would ignore the missing content provider.
-dontwarn org.codelinaro.bike.ui.plugin.PluginNameProvider
