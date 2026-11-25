Startup and profile-login patches applied to the signed APK in dist/.

StartActivity.smali
  Both "proceedToNextActivity" branches that launched AuthActivity now start
  com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity instead, so the app
  opens straight into the functional UI.

ProfileActivity.smali
  - onCreate adds a Button labelled "Вход или регистрация" to the decor view.
  - onResume no longer runs performAuthenticationCheck (zup.a), so the profile
    screen stays open instead of redirecting to login.

LoginButtonListener.smali
  On click, starts com.qazaqtour.qazaqtour.ui.authentication.AuthActivity.
