package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.google.android.gms.common.a;
import io.ktor.http.ContentType;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nm40 {
    public int a;
    public int b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final String i;
    public final String j;
    public final float k;
    public final int l;
    public final int m;
    public final String n;

    /* JADX WARN: Code duplicated, block: B:12:0x0063  */
    public nm40(Context context) {
        ActivityInfo activityInfo;
        String str;
        DisplayMetrics displayMetrics;
        PackageManager packageManager = context.getPackageManager();
        xa40.a(context);
        c(context);
        e(context);
        d(context);
        Locale locale = Locale.getDefault();
        this.c = b(packageManager, "geo:0,0?q=donuts") != null;
        this.d = b(packageManager, "http://www.google.com") != null;
        this.e = locale.getCountry();
        m170 m170Var = g470.A.c;
        sp50 sp50Var = ua40.f.a;
        this.f = sp50.l();
        this.g = cn3.d0(context);
        this.h = cn3.y0(context);
        this.i = locale.getLanguage();
        ResolveInfo resolveInfoB = b(packageManager, "market://details?id=com.google.android.gms.ads");
        String str2 = null;
        if (resolveInfoB == null || (activityInfo = resolveInfoB.activityInfo) == null) {
            str = null;
        } else {
            try {
                PackageInfo packageInfoC = va30.a(context).c(0, activityInfo.packageName);
                if (packageInfoC != null) {
                    str = packageInfoC.versionCode + "." + activityInfo.packageName;
                } else {
                    str = null;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        this.j = str;
        try {
            PackageInfo packageInfoC2 = va30.a(context).c(128, a.GOOGLE_PLAY_STORE_PACKAGE);
            if (packageInfoC2 != null) {
                str2 = packageInfoC2.versionCode + "." + packageInfoC2.packageName;
            }
        } catch (Exception unused2) {
        }
        this.n = str2;
        Resources resources = context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return;
        }
        this.k = displayMetrics.density;
        this.l = displayMetrics.widthPixels;
        this.m = displayMetrics.heightPixels;
    }

    public static ResolveInfo b(PackageManager packageManager, String str) {
        try {
            return packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)), AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        } catch (Throwable th) {
            g470.A.g.h("DeviceInfo.getResolveInfo", th);
            return null;
        }
    }

    public final om40 a() {
        return new om40(this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.n, this.a, this.b, this.k, this.l, this.m);
    }

    public final void c(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService(ContentType.Audio.TYPE);
        if (audioManager != null) {
            try {
                audioManager.getMode();
                audioManager.isMusicActive();
                audioManager.isSpeakerphoneOn();
                audioManager.getStreamVolume(3);
                audioManager.getRingerMode();
                audioManager.getStreamVolume(2);
            } catch (Throwable th) {
                g470.A.g.h("DeviceInfo.gatherAudioInfo", th);
            }
        }
    }

    public final void d(Context context) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        Intent intentRegisterReceiver = (!((Boolean) qb40.d.c.a(xa40.Fa)).booleanValue() || Build.VERSION.SDK_INT < 33) ? context.registerReceiver(null, intentFilter) : context.registerReceiver(null, intentFilter, 4);
        if (intentRegisterReceiver != null) {
            intentRegisterReceiver.getIntExtra("status", -1);
            intentRegisterReceiver.getIntExtra("level", -1);
            intentRegisterReceiver.getIntExtra("scale", -1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002d  */
    public final void e(Context context) {
        int networkType;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        telephonyManager.getNetworkOperator();
        if (szr.B()) {
            if (((Boolean) qb40.d.c.a(xa40.n8)).booleanValue()) {
                networkType = 0;
            } else {
                networkType = telephonyManager.getNetworkType();
            }
        } else {
            networkType = telephonyManager.getNetworkType();
        }
        this.b = networkType;
        telephonyManager.getPhoneType();
        this.a = -2;
        m170 m170Var = g470.A.c;
        if (m170.b(context, "android.permission.ACCESS_NETWORK_STATE")) {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                this.a = activeNetworkInfo.getType();
                activeNetworkInfo.getDetailedState().ordinal();
            } else {
                this.a = -1;
            }
            connectivityManager.isActiveNetworkMetered();
        }
    }

    public nm40(Context context, om40 om40Var) {
        xa40.a(context);
        c(context);
        e(context);
        d(context);
        String str = Build.FINGERPRINT;
        String str2 = Build.DEVICE;
        hb40.a(context);
        this.c = om40Var.a;
        this.d = om40Var.b;
        this.e = om40Var.c;
        this.f = om40Var.d;
        this.g = om40Var.e;
        this.h = om40Var.f;
        this.i = om40Var.g;
        this.j = om40Var.h;
        this.n = om40Var.i;
        this.k = om40Var.l;
        this.l = om40Var.m;
        this.m = om40Var.n;
    }
}
