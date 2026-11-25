package defpackage;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.util.Log;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Arrays;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y8c {
    public static final y8c a = new y8c();
    public static final HashSet b = muv.c(ohj.DEVELOPER_ERRORS);
    public static Executor c;
    public static volatile String d;
    public static volatile String e;
    public static volatile String f;
    public static volatile Boolean g;
    public static Context h;
    public static int i;
    public static final ReentrantLock j;
    public static final String k;
    public static boolean l;
    public static boolean m;
    public static boolean n;
    public static final AtomicBoolean o;
    public static volatile String p;
    public static volatile String q;
    public static final lr6 r;
    public static boolean s;

    static {
        new AtomicLong(65536L);
        i = 64206;
        j = new ReentrantLock();
        k = "v15.0";
        o = new AtomicBoolean(false);
        p = "instagram.com";
        q = "facebook.com";
        r = new lr6((byte) 24);
    }

    public static final Context a() {
        roy.m();
        Context context = h;
        if (context != null) {
            return context;
        }
        Intrinsics.l("applicationContext");
        throw null;
    }

    public static final String b() {
        roy.m();
        String str = d;
        if (str != null) {
            return str;
        }
        lr6.k("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
        return null;
    }

    public static final Executor c() {
        ReentrantLock reentrantLock = j;
        reentrantLock.lock();
        try {
            if (c == null) {
                c = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            Unit unit = Unit.a;
            reentrantLock.unlock();
            Executor executor = c;
            if (executor != null) {
                return executor;
            }
            k530.f("Required value was null.");
            return null;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String d() {
        String str = k;
        String.format("getGraphApiVersion: %s", Arrays.copyOf(new Object[]{str}, 1));
        return str;
    }

    public static final String e() {
        Date date = AccessToken.m;
        AccessToken accessTokenW = hzg.w();
        String str = accessTokenW != null ? accessTokenW.l : null;
        String str2 = q;
        if (str != null) {
            if (str.equals("gaming")) {
                return c.q(str2, "facebook.com", "fb.gg", false);
            }
            if (str.equals("instagram")) {
                return c.q(str2, "facebook.com", "instagram.com", false);
            }
        }
        return str2;
    }

    public static final boolean f(Context context) {
        context.getClass();
        roy.m();
        return context.getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("limitEventUsage", false);
    }

    public static final synchronized boolean g() {
        return s;
    }

    public static final void h(ohj ohjVar) {
        ohjVar.getClass();
        synchronized (b) {
        }
    }

    public static final void i(Context context) {
        if (context == null) {
            return;
        }
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo.metaData == null) {
                return;
            }
            if (d == null) {
                Object obj = applicationInfo.metaData.get("com.facebook.sdk.ApplicationId");
                if (obj instanceof String) {
                    String str = (String) obj;
                    Locale locale = Locale.ROOT;
                    locale.getClass();
                    String lowerCase = str.toLowerCase(locale);
                    lowerCase.getClass();
                    if (c.t(lowerCase, "fb", false)) {
                        d = str.substring(2);
                    } else {
                        d = str;
                    }
                } else if (obj instanceof Number) {
                    lr6.k("App Ids cannot be directly placed in the manifest.They must be prefixed by 'fb' or be placed in the string resource file.");
                    return;
                }
            }
            if (e == null) {
                e = applicationInfo.metaData.getString("com.facebook.sdk.ApplicationName");
            }
            if (f == null) {
                f = applicationInfo.metaData.getString("com.facebook.sdk.ClientToken");
            }
            if (i == 64206) {
                i = applicationInfo.metaData.getInt("com.facebook.sdk.CallbackOffset", 64206);
            }
            if (g == null) {
                g = Boolean.valueOf(applicationInfo.metaData.getBoolean("com.facebook.sdk.CodelessDebugLogEnabled", false));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public static final synchronized void j(Context context) {
        context.getClass();
        k(context);
    }

    public static final synchronized void k(Context context) {
        ActivityInfo activityInfo;
        boolean zA;
        try {
            context.getClass();
            if (o.get()) {
                return;
            }
            PackageManager packageManager = context.getPackageManager();
            byte b2 = 1;
            if (packageManager != null) {
                try {
                    activityInfo = packageManager.getActivityInfo(new ComponentName(context, "com.facebook.FacebookActivity"), 1);
                } catch (PackageManager.NameNotFoundException unused) {
                    activityInfo = null;
                }
            } else {
                activityInfo = null;
            }
            if (activityInfo == null) {
                Log.w("roy", "FacebookActivity is not declared in the AndroidManifest.xml. If you are using the facebook-common module or dependent modules please add com.facebook.FacebookActivity to your AndroidManifest.xml file. See https://developers.facebook.com/docs/android/getting-started for more info.");
            }
            if (context.checkCallingOrSelfPermission("android.permission.INTERNET") == -1) {
                Log.w("roy", "No internet permissions granted for the app, please add <uses-permission android:name=\"android.permission.INTERNET\" /> to your AndroidManifest.xml.");
            }
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            h = applicationContext;
            ln1.T(context);
            Context context2 = h;
            if (context2 == null) {
                Intrinsics.l("applicationContext");
                throw null;
            }
            i(context2);
            String str = d;
            if (str == null || str.length() == 0) {
                throw new FacebookException("A valid Facebook app id must be set in the AndroidManifest.xml or set by calling FacebookSdk.setApplicationId before initializing the sdk.");
            }
            String str2 = f;
            if (str2 == null || str2.length() == 0) {
                throw new FacebookException("A valid Facebook app client token must be set in the AndroidManifest.xml or set by calling FacebookSdk.setClientToken before initializing the sdk.");
            }
            o.set(true);
            s620 s620Var = s620.a;
            byte b3 = 0;
            if (qp6.a.contains(s620.class)) {
                zA = false;
            } else {
                try {
                    s620.a.d();
                    zA = s620.d.a();
                } catch (Throwable th) {
                    qp6.a(s620.class, th);
                    zA = false;
                }
            }
            if (zA) {
                s = true;
            }
            Context context3 = h;
            if (context3 == null) {
                Intrinsics.l("applicationContext");
                throw null;
            }
            if ((context3 instanceof Application) && s620.b()) {
                String str3 = oi.a;
                Context context4 = h;
                if (context4 == null) {
                    Intrinsics.l("applicationContext");
                    throw null;
                }
                oi.d((Application) context4, d);
            }
            avc.c();
            dml.l();
            yf3 yf3Var = yf3.c;
            Context context5 = h;
            if (context5 == null) {
                Intrinsics.l("applicationContext");
                throw null;
            }
            j740.F(context5);
            w8c w8cVar = new w8c(b3);
            k930 k930Var = new k930(HttpConstants.CR);
            k930Var.d = new CountDownLatch(1);
            c().execute(new FutureTask(new qq5(k930Var, w8cVar, (byte) 3)));
            ehc ehcVar = ehc.a;
            ehc.a(new lr6((byte) 25), bhc.Instrument);
            ehc.a(new lr6((byte) 26), bhc.AppEvents);
            ehc.a(new lr6((byte) 27), bhc.ChromeCustomTabsPrefetching);
            ehc.a(new lr6((byte) 28), bhc.IgnoreAppSwitchToLoggedOut);
            ehc.a(new lr6((byte) 29), bhc.BypassAppSwitch);
            c().execute(new FutureTask(new w8c(b2)));
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
