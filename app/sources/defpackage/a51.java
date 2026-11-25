package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.lang.reflect.InvocationTargetException;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a51 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final /* synthetic */ b51 k;

    public a51(b51 b51Var) {
        String string;
        String str;
        String networkOperatorName;
        String country;
        String networkCountryIso;
        Context context = (Context) b51Var.c;
        this.k = b51Var;
        String str2 = Build.VERSION.RELEASE;
        str2.getClass();
        this.d = str2;
        String str3 = Build.BRAND;
        str3.getClass();
        this.e = str3;
        String str4 = Build.MANUFACTURER;
        str4.getClass();
        this.f = str4;
        String str5 = Build.MODEL;
        str5.getClass();
        this.g = str5;
        String language = a().getLanguage();
        language.getClass();
        this.i = language;
        String str6 = null;
        if (!b51Var.a) {
            string = null;
        } else if ("Amazon".equals(str4)) {
            ContentResolver contentResolver = context.getContentResolver();
            Settings.Secure.getInt(contentResolver, "limit_ad_tracking", 0);
            string = Settings.Secure.getString(contentResolver, "advertising_id");
        } else {
            try {
                Object objInvoke = nw.class.getMethod("getAdvertisingIdInfo", Context.class).invoke(null, context);
                Object objInvoke2 = objInvoke.getClass().getMethod("isLimitAdTrackingEnabled", null).invoke(objInvoke, null);
                Boolean bool = objInvoke2 instanceof Boolean ? (Boolean) objInvoke2 : null;
                if (bool != null) {
                    bool.booleanValue();
                }
                Object objInvoke3 = objInvoke.getClass().getMethod("getId", null).invoke(objInvoke, null);
                objInvoke3.getClass();
                string = (String) objInvoke3;
            } catch (ClassNotFoundException unused) {
                jgj.b.warn("Google Play Services SDK not found for advertising id!");
                string = null;
            } catch (InvocationTargetException unused2) {
                jgj.b.warn("Google Play Services not available for advertising id");
                string = null;
            } catch (Exception unused3) {
                jgj.b.error("Encountered an error connecting to Google Play Services for advertising id");
                string = null;
            }
        }
        this.a = string;
        Context context2 = (Context) this.k.c;
        try {
            PackageInfo packageInfo = context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0);
            packageInfo.getClass();
            str = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException | Exception unused4) {
            str = null;
        }
        this.c = str;
        try {
            Object systemService = ((Context) this.k.c).getSystemService("phone");
            systemService.getClass();
            networkOperatorName = ((TelephonyManager) systemService).getNetworkOperatorName();
        } catch (Exception unused5) {
            networkOperatorName = null;
        }
        this.h = networkOperatorName;
        try {
            Object systemService2 = ((Context) this.k.c).getSystemService("phone");
            systemService2.getClass();
            TelephonyManager telephonyManager = (TelephonyManager) systemService2;
            if (telephonyManager.getPhoneType() == 2 || (networkCountryIso = telephonyManager.getNetworkCountryIso()) == null) {
                country = null;
            } else {
                Locale locale = Locale.US;
                locale.getClass();
                country = networkCountryIso.toUpperCase(locale);
                country.getClass();
            }
        } catch (Exception unused6) {
        }
        if (country == null || country.length() == 0) {
            country = a().getCountry();
            country.getClass();
        }
        this.b = country;
        try {
            AtomicBoolean atomicBoolean = p1f.a;
            Object objInvoke4 = p1f.class.getMethod("isGooglePlayServicesAvailable", Context.class).invoke(null, (Context) this.k.c);
            Integer num = objInvoke4 instanceof Integer ? (Integer) objInvoke4 : null;
            if (num != null) {
                num.intValue();
            }
        } catch (ClassNotFoundException unused7) {
            jgj.b.warn("Google Play Services Util not found!");
        } catch (IllegalAccessException unused8) {
            jgj.b.warn("Google Play Services not available");
        } catch (NoSuchMethodException unused9) {
            jgj.b.warn("Google Play Services not available");
        } catch (Exception e) {
            jgj.b.warn("Error when checking for Google Play Services: " + e);
        } catch (NoClassDefFoundError unused10) {
            jgj.b.warn("Google Play Services Util not found!");
        } catch (InvocationTargetException unused11) {
            jgj.b.warn("Google Play Services not available");
        }
        if (this.k.b) {
            try {
                Object objInvoke5 = AppSet.class.getMethod("getClient", Context.class).invoke(null, (Context) this.k.c);
                Object objInvoke6 = Tasks.class.getMethod("await", Task.class).invoke(null, objInvoke5.getClass().getMethod("getAppSetIdInfo", null).invoke(objInvoke5, null));
                Object objInvoke7 = objInvoke6.getClass().getMethod("getId", null).invoke(objInvoke6, null);
                objInvoke7.getClass();
                str6 = (String) objInvoke7;
            } catch (ClassNotFoundException unused12) {
                jgj.b.warn("Google Play Services SDK not found for app set id!");
            } catch (InvocationTargetException unused13) {
                jgj.b.warn("Google Play Services not available for app set id");
            } catch (Exception unused14) {
                jgj.b.error("Encountered an error connecting to Google Play Services for app set id");
            }
        }
        this.j = str6;
    }

    public static Locale a() {
        LocaleList locales = Resources.getSystem().getConfiguration().getLocales();
        locales.getClass();
        Locale locale = locales.isEmpty() ? Locale.getDefault() : locales.get(0);
        locale.getClass();
        return locale;
    }
}
