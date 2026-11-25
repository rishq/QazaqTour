package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import ch.qos.logback.core.CoreConstants;
import com.facebook.FacebookSdkNotInitializedException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class s620 {
    public static final s620 a = new s620();
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final r620 d = new r620("com.facebook.sdk.AutoInitEnabled", true);
    public static final r620 e = new r620("com.facebook.sdk.AutoLogAppEventsEnabled", true);
    public static final r620 f = new r620("com.facebook.sdk.AdvertiserIDCollectionEnabled", true);
    public static final r620 g = new r620("auto_event_setup_enabled", false);
    public static final r620 h = new r620("com.facebook.sdk.MonitorEnabled", true);
    public static SharedPreferences i;

    public static final boolean a() {
        if (qp6.a.contains(s620.class)) {
            return false;
        }
        try {
            a.d();
            return f.a();
        } catch (Throwable th) {
            qp6.a(s620.class, th);
            return false;
        }
    }

    public static final boolean b() {
        if (qp6.a.contains(s620.class)) {
            return false;
        }
        try {
            a.d();
            return e.a();
        } catch (Throwable th) {
            qp6.a(s620.class, th);
            return false;
        }
    }

    public final void c() {
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            r620 r620Var = g;
            h(r620Var);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            if (r620Var.c == null || jCurrentTimeMillis - r620Var.d >= CoreConstants.MILLIS_IN_ONE_WEEK) {
                r620Var.c = null;
                r620Var.d = 0L;
                if (c.compareAndSet(false, true)) {
                    y8c.c().execute(new Runnable() { // from class: q620
                        @Override // java.lang.Runnable
                        public final void run() {
                            long j = jCurrentTimeMillis;
                            if (qp6.a.contains(s620.class)) {
                                return;
                            }
                            try {
                                if (s620.f.a()) {
                                    avc avcVar = avc.a;
                                    xuc xucVarF = avc.f(y8c.b(), false);
                                    if (xucVarF != null && xucVarF.g) {
                                        fc2 fc2VarL = k4q.L(y8c.a());
                                        String strA = (fc2VarL == null || fc2VarL.a() == null) ? null : fc2VarL.a();
                                        if (strA != null) {
                                            Bundle bundle = new Bundle();
                                            bundle.putString("advertiser_id", strA);
                                            bundle.putString("fields", "auto_event_setup_enabled");
                                            String str = e4f.j;
                                            e4f e4fVarN = jq6.N(null, "app", null);
                                            e4fVarN.d = bundle;
                                            JSONObject jSONObject = e4fVarN.c().b;
                                            if (jSONObject != null) {
                                                r620 r620Var2 = s620.g;
                                                r620Var2.c = Boolean.valueOf(jSONObject.optBoolean("auto_event_setup_enabled", false));
                                                r620Var2.d = j;
                                                s620.a.j(r620Var2);
                                            }
                                        }
                                    }
                                }
                                s620.c.set(false);
                            } catch (Throwable th) {
                                qp6.a(s620.class, th);
                            }
                        }
                    });
                }
            }
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    public final void d() {
        Set set = qp6.a;
        if (set.contains(this)) {
            return;
        }
        try {
            if (y8c.o.get()) {
                int i2 = 0;
                if (b.compareAndSet(false, true)) {
                    SharedPreferences sharedPreferences = y8c.a().getSharedPreferences("com.facebook.sdk.USER_SETTINGS", 0);
                    sharedPreferences.getClass();
                    i = sharedPreferences;
                    r620[] r620VarArr = {e, f, d};
                    if (!set.contains(this)) {
                        while (i2 < 3) {
                            try {
                                r620 r620Var = r620VarArr[i2];
                                i2++;
                                if (r620Var == g) {
                                    c();
                                } else if (r620Var.c == null) {
                                    h(r620Var);
                                    if (r620Var.c == null) {
                                        e(r620Var);
                                    }
                                } else {
                                    j(r620Var);
                                }
                            } catch (Throwable th) {
                                qp6.a(this, th);
                                c();
                                g();
                                f();
                            }
                        }
                    }
                    c();
                    g();
                    f();
                }
            }
        } catch (Throwable th2) {
            qp6.a(this, th2);
        }
    }

    public final void e(r620 r620Var) {
        String str = r620Var.b;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            i();
            try {
                Context contextA = y8c.a();
                ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                if ((applicationInfo == null ? null : applicationInfo.metaData) == null || !applicationInfo.metaData.containsKey(str)) {
                    return;
                }
                r620Var.c = Boolean.valueOf(applicationInfo.metaData.getBoolean(str, r620Var.a));
                return;
            } catch (PackageManager.NameNotFoundException unused) {
                y8c y8cVar = y8c.a;
                return;
            }
        } catch (Throwable th) {
            qp6.a(this, th);
        }
        qp6.a(this, th);
    }

    public final void f() {
        int i2;
        int i3;
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            if (b.get() && y8c.o.get()) {
                Context contextA = y8c.a();
                int i4 = (d.a() ? 1 : 0) | ((e.a() ? 1 : 0) << 1) | ((f.a() ? 1 : 0) << 2) | ((h.a() ? 1 : 0) << 3);
                SharedPreferences sharedPreferences = i;
                if (sharedPreferences == null) {
                    Intrinsics.l("userSettingPref");
                    throw null;
                }
                int i5 = sharedPreferences.getInt("com.facebook.sdk.USER_SETTINGS_BITMASK", 0);
                if (i5 != i4) {
                    SharedPreferences sharedPreferences2 = i;
                    if (sharedPreferences2 == null) {
                        Intrinsics.l("userSettingPref");
                        throw null;
                    }
                    sharedPreferences2.edit().putInt("com.facebook.sdk.USER_SETTINGS_BITMASK", i4).apply();
                    try {
                        ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
                        if ((applicationInfo == null ? null : applicationInfo.metaData) != null) {
                            String[] strArr = {"com.facebook.sdk.AutoInitEnabled", "com.facebook.sdk.AutoLogAppEventsEnabled", "com.facebook.sdk.AdvertiserIDCollectionEnabled", "com.facebook.sdk.MonitorEnabled"};
                            boolean[] zArr = {true, true, true, true};
                            int i6 = 0;
                            i2 = 0;
                            i3 = 0;
                            while (true) {
                                int i7 = i6 + 1;
                                try {
                                    i2 |= (applicationInfo.metaData.containsKey(strArr[i6]) ? 1 : 0) << i6;
                                    i3 |= (applicationInfo.metaData.getBoolean(strArr[i6], zArr[i6]) ? 1 : 0) << i6;
                                    if (i7 > 3) {
                                        break;
                                    } else {
                                        i6 = i7;
                                    }
                                } catch (PackageManager.NameNotFoundException unused) {
                                }
                            }
                        } else {
                            i2 = 0;
                            i3 = 0;
                        }
                    } catch (PackageManager.NameNotFoundException unused2) {
                    }
                    ao1 ao1Var = new ao1(contextA, (String) null);
                    Bundle bundle = new Bundle();
                    bundle.putInt("usage", i2);
                    bundle.putInt("initial", i3);
                    bundle.putInt("previous", i5);
                    bundle.putInt("current", i4);
                    if (!((bundle.getInt("previous") & 2) != 0)) {
                        y8c y8cVar = y8c.a;
                        if (!b()) {
                            return;
                        }
                    }
                    ao1Var.f(bundle, "fb_sdk_settings_changed");
                }
            }
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    public final void g() {
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            Context contextA = y8c.a();
            ApplicationInfo applicationInfo = contextA.getPackageManager().getApplicationInfo(contextA.getPackageName(), 128);
            if ((applicationInfo == null ? null : applicationInfo.metaData) != null) {
                if (!applicationInfo.metaData.containsKey("com.facebook.sdk.AutoLogAppEventsEnabled")) {
                    Log.w("s620", "Please set a value for AutoLogAppEventsEnabled. Set the flag to TRUE if you want to collect app install, app launch and in-app purchase events automatically. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.");
                }
                if (!applicationInfo.metaData.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled")) {
                    Log.w("s620", "You haven't set a value for AdvertiserIDCollectionEnabled. Set the flag to TRUE if you want to collect Advertiser ID for better advertising and analytics results. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.");
                }
                if (a()) {
                    return;
                }
                Log.w("s620", "The value for AdvertiserIDCollectionEnabled is currently set to FALSE so you're sending app events without collecting Advertiser ID. This can affect the quality of your advertising and analytics results.");
            }
        } catch (PackageManager.NameNotFoundException unused) {
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    public final void h(r620 r620Var) {
        String str = "";
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            i();
            try {
                SharedPreferences sharedPreferences = i;
                if (sharedPreferences == null) {
                    Intrinsics.l("userSettingPref");
                    throw null;
                }
                String string = sharedPreferences.getString(r620Var.b, "");
                if (string != null) {
                    str = string;
                }
                if (str.length() > 0) {
                    JSONObject jSONObject = new JSONObject(str);
                    r620Var.c = Boolean.valueOf(jSONObject.getBoolean("value"));
                    r620Var.d = jSONObject.getLong("last_timestamp");
                }
            } catch (JSONException unused) {
                y8c y8cVar = y8c.a;
            }
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    public final void i() {
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            if (b.get()) {
            } else {
                throw new FacebookSdkNotInitializedException("The UserSettingManager has not been initialized successfully");
            }
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }

    public final void j(r620 r620Var) {
        if (qp6.a.contains(this)) {
            return;
        }
        try {
            i();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("value", r620Var.c);
                jSONObject.put("last_timestamp", r620Var.d);
                SharedPreferences sharedPreferences = i;
                if (sharedPreferences == null) {
                    Intrinsics.l("userSettingPref");
                    throw null;
                }
                sharedPreferences.edit().putString(r620Var.b, jSONObject.toString()).apply();
                f();
            } catch (Exception unused) {
                y8c y8cVar = y8c.a;
            }
        } catch (Throwable th) {
            qp6.a(this, th);
        }
    }
}
