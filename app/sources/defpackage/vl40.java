package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.navigator.listdetails.ListDetailsFragment;
import com.appsflyer.AppsFlyerProperties;
import com.google.android.gms.ads.internal.overlay.AdOverlayInfoParcel;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.zzl;
import com.google.android.gms.common.a;
import io.ktor.sse.ServerSentEventKt;
import io.netty.handler.codec.http.HttpConstants;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class vl40 implements wl40, gc6, d550 {
    public static final Object l = new Object();
    public static wl40 m;
    public static wl40 n;
    public static wl40 o;
    public static Boolean p;
    public boolean b;
    public final Object c;
    public final Object d;
    public final Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;

    /* JADX WARN: Code duplicated, block: B:11:0x004d  */
    public vl40(Context context, VersionInfoParcel versionInfoParcel) {
        PackageInfo packageInfoC;
        String country;
        this.c = new Object();
        this.e = new WeakHashMap();
        this.f = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        this.k = new AtomicBoolean();
        context = context.getApplicationContext() != null ? context.getApplicationContext() : context;
        this.d = context;
        this.g = versionInfoParcel;
        String string = null;
        if (((Boolean) qb40.d.c.a(xa40.x7)).booleanValue()) {
            ap30 ap30Var = sp50.b;
            if (context == null || context.getApplicationInfo() == null) {
                packageInfoC = null;
            } else {
                try {
                    packageInfoC = va30.a(context).c(0, context.getApplicationInfo().packageName);
                } catch (PackageManager.NameNotFoundException unused) {
                    packageInfoC = null;
                }
            }
        } else {
            packageInfoC = null;
        }
        this.h = packageInfoC;
        qa40 qa40Var = xa40.v7;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            ap30 ap30Var2 = sp50.b;
            country = Locale.getDefault().getCountry();
        } else {
            country = "unknown";
        }
        this.i = country;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
            Context context2 = (Context) this.d;
            ap30 ap30Var3 = sp50.b;
            if (context2 != null) {
                try {
                    PackageInfo packageInfoC2 = va30.a(context2).c(128, a.GOOGLE_PLAY_STORE_PACKAGE);
                    if (packageInfoC2 != null) {
                        string = Integer.toString(packageInfoC2.versionCode);
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                }
            }
        } else {
            string = "unknown";
        }
        this.j = string;
    }

    public static yzi a(hpp hppVar, long j, long j2) {
        xzi xziVar = new xzi(hppVar.a, hppVar.b, j);
        a8x a8xVar = hppVar.d;
        xziVar.f = a8xVar.d;
        xziVar.g = a8xVar.e;
        xziVar.c = j2;
        xziVar.d = a8xVar.c;
        return new yzi(xziVar);
    }

    public static wl40 e(Context context) {
        wl40 kdwVar;
        synchronized (l) {
            try {
                kdwVar = m;
                if (kdwVar == null) {
                    if (o(context)) {
                        kdwVar = new vl40(context, VersionInfoParcel.Z());
                        m = kdwVar;
                    } else {
                        kdwVar = new kdw((byte) 14);
                        m = kdwVar;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return kdwVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0039  */
    public static wl40 f(Context context, VersionInfoParcel versionInfoParcel) {
        wl40 wl40Var;
        boolean z;
        wl40 kdwVar;
        synchronized (l) {
            try {
                wl40 wl40Var2 = o;
                wl40Var = wl40Var2;
                if (wl40Var2 == null) {
                    byte b = 0;
                    if (((Boolean) wb40.c.e()).booleanValue()) {
                        if (!((Boolean) qb40.d.c.a(xa40.q7)).booleanValue() || ((Boolean) wb40.a.e()).booleanValue()) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (o(context)) {
                        vl40 vl40Var = new vl40(context, versionInfoParcel);
                        vl40Var.n();
                        Thread.setDefaultUncaughtExceptionHandler(new rl40(vl40Var, Thread.getDefaultUncaughtExceptionHandler(), b));
                        o = vl40Var;
                        wl40Var = vl40Var;
                    } else {
                        if (!z || context == null) {
                            kdwVar = new kdw((byte) 14);
                        } else {
                            vl40 vl40Var2 = new vl40(context, versionInfoParcel);
                            vl40Var2.b = true;
                            vl40Var2.n();
                            Thread.setDefaultUncaughtExceptionHandler(new rl40(vl40Var2, Thread.getDefaultUncaughtExceptionHandler(), b));
                            kdwVar = vl40Var2;
                        }
                        o = kdwVar;
                        wl40Var = kdwVar;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return wl40Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x0019, B:10:0x0029, B:13:0x0037, B:14:0x0040), top: B:18:0x0003 }] */
    public static wl40 g(Context context) {
        wl40 kdwVar;
        synchronized (l) {
            try {
                kdwVar = n;
                if (kdwVar == null) {
                    qa40 qa40Var = xa40.r7;
                    qb40 qb40Var = qb40.d;
                    if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                        if (((Boolean) qb40Var.c.a(xa40.q7)).booleanValue()) {
                            kdwVar = new kdw((byte) 14);
                            n = kdwVar;
                        } else {
                            kdwVar = new vl40(context, VersionInfoParcel.Z());
                            n = kdwVar;
                        }
                    } else {
                        kdwVar = new kdw((byte) 14);
                        n = kdwVar;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return kdwVar;
    }

    public static String h(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    public static boolean o(Context context) {
        Boolean boolValueOf;
        if (context != null) {
            synchronized (l) {
                try {
                    boolValueOf = p;
                    if (boolValueOf == null) {
                        boolValueOf = Boolean.valueOf(ua40.f.e.nextInt(100) < ((Integer) qb40.d.c.a(xa40.oc)).intValue());
                        p = boolValueOf;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (boolValueOf.booleanValue()) {
                if (!((Boolean) qb40.d.c.a(xa40.q7)).booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public void b() {
        ln1.F(this.b);
        Uri uri = (Uri) this.f;
        uri.getClass();
        Uri.Builder builderBuildUpon = uri.buildUpon();
        xp30 xp30Var = (xp30) this.g;
        xp30Var.getClass();
        ivf ivfVar = (ivf) xp30Var.b;
        ln1.F(ivfVar.c);
        for (Map.Entry entry : new TreeMap(xfg.g("_HLS_pathway", ivfVar.b, "_HLS_throughput", String.valueOf(((nl8) ivfVar.f).b()))).entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri uriBuild = builderBuildUpon.build();
        uriBuild.getClass();
        hpp hppVar = new hpp(((hvf) this.c).a(), new j98(uriBuild, 0L, 1, null, map, 0L, -1L, null, 0), 8, new iyu((byte) 2));
        mq50 mq50Var = (mq50) this.k;
        mq50Var.getClass();
        mq50Var.D(hppVar, (j3h) this.d, 0);
    }

    @Override // defpackage.wl40
    public void c(String str, Throwable th) {
        if (this.b) {
            return;
        }
        d(th, str, 1.0f);
    }

    @Override // defpackage.wl40
    public void d(Throwable th, String str, float f) {
        Throwable th2;
        int i;
        int i2;
        boolean zD;
        String packageName;
        ActivityManager activityManager;
        ActivityManager.MemoryInfo memoryInfo;
        String strA;
        PackageInfo packageInfo = (PackageInfo) this.h;
        String str2 = (String) this.j;
        String str3 = (String) this.i;
        VersionInfoParcel versionInfoParcel = (VersionInfoParcel) this.g;
        Context context = (Context) this.d;
        if (this.b) {
            return;
        }
        ap30 ap30Var = sp50.b;
        int i3 = 1;
        if (((Boolean) lc40.e.e()).booleanValue()) {
            th2 = th;
        } else {
            LinkedList linkedList = new LinkedList();
            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                linkedList.push(cause);
            }
            th2 = null;
            while (!linkedList.isEmpty()) {
                Throwable th3 = (Throwable) linkedList.pop();
                StackTraceElement[] stackTrace = th3.getStackTrace();
                int i4 = (((Boolean) qb40.d.c.a(xa40.j2)).booleanValue() && stackTrace != null && stackTrace.length == 0 && sp50.j(th3.getClass().getName())) ? i3 : 0;
                ArrayList arrayList = new ArrayList();
                LinkedList linkedList2 = linkedList;
                arrayList.add(new StackTraceElement(th3.getClass().getName(), "<filtered>", "<filtered>", i3));
                int length = stackTrace.length;
                int i5 = 0;
                while (i5 < length) {
                    StackTraceElement stackTraceElement = stackTrace[i5];
                    if (sp50.j(stackTraceElement.getClassName())) {
                        arrayList.add(stackTraceElement);
                        i = length;
                        i2 = i5;
                        i4 = 1;
                    } else {
                        i = length;
                        String className = stackTraceElement.getClassName();
                        if (TextUtils.isEmpty(className)) {
                            i2 = i5;
                        } else {
                            i2 = i5;
                            if (className.startsWith("android.") || className.startsWith("java.")) {
                                arrayList.add(stackTraceElement);
                            }
                        }
                        arrayList.add(new StackTraceElement("<filtered>", "<filtered>", "<filtered>", 1));
                    }
                    i5 = i2 + 1;
                    length = i;
                }
                if (i4 != 0) {
                    th2 = th2 == null ? new Throwable(th3.getMessage()) : new Throwable(th3.getMessage(), th2);
                    th2.setStackTrace((StackTraceElement[]) arrayList.toArray(new StackTraceElement[0]));
                }
                linkedList = linkedList2;
                i3 = 1;
            }
        }
        if (th2 != null) {
            String name = th.getClass().getName();
            String strH = h(th);
            String str4 = "";
            if (((Boolean) qb40.d.c.a(xa40.x8)).booleanValue() && (strA = sp50.a(h(th), "SHA-256")) != null) {
                str4 = strA;
            }
            double d = f;
            double dRandom = Math.random();
            int i6 = f > 0.0f ? (int) (1.0f / f) : 1;
            if (dRandom < d) {
                ArrayList arrayList2 = new ArrayList();
                try {
                    zD = va30.a(context).d();
                } catch (Throwable th4) {
                    zvz.U("Error fetching instant app info", th4);
                    zD = false;
                }
                try {
                    packageName = context.getPackageName();
                } catch (Throwable unused) {
                    zvz.W("Cannot obtain package name, proceeding.");
                    packageName = "unknown";
                }
                Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").path("//pagead2.googlesyndication.com/pagead/gen_204").appendQueryParameter("is_aia", Boolean.toString(zD)).appendQueryParameter("id", "gmob-apps-report-exception").appendQueryParameter("os", Build.VERSION.RELEASE).appendQueryParameter("api", String.valueOf(Build.VERSION.SDK_INT));
                String str5 = Build.MANUFACTURER;
                String strO = Build.MODEL;
                if (!strO.startsWith(str5)) {
                    strO = d6e.o(str5, ServerSentEventKt.SPACE, strO);
                }
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("device", strO).appendQueryParameter("js", versionInfoParcel.b).appendQueryParameter(AppsFlyerProperties.APP_ID, packageName).appendQueryParameter("exceptiontype", name).appendQueryParameter("stacktrace", strH);
                qb40 qb40Var = qb40.d;
                x99 x99Var = qb40Var.a;
                wa40 wa40Var = qb40Var.c;
                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("eids", TextUtils.join(",", x99Var.a())).appendQueryParameter("exceptionkey", str).appendQueryParameter("cl", "726272644").appendQueryParameter("rc", "dev").appendQueryParameter("sampling_rate", Integer.toString(i6)).appendQueryParameter("pb_tm", String.valueOf(lc40.c.e())).appendQueryParameter("gmscv", String.valueOf(a.getInstance().getApkVersion(context))).appendQueryParameter("lite", true != versionInfoParcel.f ? "0" : "1");
                if (!TextUtils.isEmpty(str4)) {
                    builderAppendQueryParameter3.appendQueryParameter("hash", str4);
                }
                if (((Boolean) wa40Var.a(xa40.w7)).booleanValue()) {
                    if (context == null || (activityManager = (ActivityManager) context.getSystemService(ggz.ACTIVITY)) == null) {
                        memoryInfo = null;
                    } else {
                        memoryInfo = new ActivityManager.MemoryInfo();
                        try {
                            activityManager.getMemoryInfo(memoryInfo);
                        } catch (NullPointerException unused2) {
                            zvz.W("Error retrieving the memory information.");
                        }
                    }
                    if (memoryInfo != null) {
                        builderAppendQueryParameter3.appendQueryParameter("available_memory", Long.toString(memoryInfo.availMem));
                        builderAppendQueryParameter3.appendQueryParameter("total_memory", Long.toString(memoryInfo.totalMem));
                        builderAppendQueryParameter3.appendQueryParameter("is_low_memory", true != memoryInfo.lowMemory ? "0" : "1");
                    }
                }
                if (((Boolean) wa40Var.a(xa40.v7)).booleanValue()) {
                    if (!TextUtils.isEmpty(str3)) {
                        builderAppendQueryParameter3.appendQueryParameter("countrycode", str3);
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        builderAppendQueryParameter3.appendQueryParameter("psv", str2);
                    }
                    PackageInfo currentWebViewPackage = WebView.getCurrentWebViewPackage();
                    if (currentWebViewPackage != null) {
                        builderAppendQueryParameter3.appendQueryParameter("wvvc", Integer.toString(currentWebViewPackage.versionCode));
                        builderAppendQueryParameter3.appendQueryParameter("wvvn", currentWebViewPackage.versionName);
                        builderAppendQueryParameter3.appendQueryParameter("wvpn", currentWebViewPackage.packageName);
                    }
                }
                if (packageInfo != null) {
                    builderAppendQueryParameter3.appendQueryParameter("appvc", String.valueOf(packageInfo.versionCode));
                    builderAppendQueryParameter3.appendQueryParameter("appvn", packageInfo.versionName);
                }
                arrayList2.add(builderAppendQueryParameter3.toString());
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((ExecutorService) this.f).execute(new b6e(new g370(null), (String) it.next(), (byte) 22));
                }
            }
        }
    }

    @Override // defpackage.gc6
    public prj i(zz9 zz9Var) {
        zz9Var.getClass();
        return new sfi(this, zz9Var);
    }

    @Override // defpackage.gc6
    public ygz j() {
        return (tfi) this.e;
    }

    public void k(Throwable th) {
        Context context;
        SharedPreferences sharedPreferences;
        if (th != null) {
            boolean zJ = false;
            boolean zEquals = false;
            for (Throwable cause = th; cause != null; cause = cause.getCause()) {
                for (StackTraceElement stackTraceElement : cause.getStackTrace()) {
                    zJ |= sp50.j(stackTraceElement.getClassName());
                    zEquals |= vl40.class.getName().equals(stackTraceElement.getClassName());
                }
            }
            if (!zJ || zEquals) {
                return;
            }
            if (!this.b) {
                c("", th);
            }
            if (((AtomicBoolean) this.k).getAndSet(true) || !((Boolean) wb40.c.e()).booleanValue() || (sharedPreferences = (context = (Context) this.d).getSharedPreferences("admob", 0)) == null) {
                return;
            }
            sharedPreferences.edit().putInt("crash_without_write", wgj.Z(context, "crash_without_write") + 1).commit();
        }
    }

    public void l(AudioDeviceInfo audioDeviceInfo) {
        vo30 vo30Var = (vo30) this.i;
        AudioDeviceInfo audioDeviceInfo2 = vo30Var == null ? null : (AudioDeviceInfo) vo30Var.c;
        int i = vi50.a;
        if (Objects.equals(audioDeviceInfo, audioDeviceInfo2)) {
            return;
        }
        vo30 vo30Var2 = audioDeviceInfo != null ? new vo30((Object) audioDeviceInfo, (byte) 29) : null;
        this.i = vo30Var2;
        m(yx60.b((Context) this.d, (if50) this.j, vo30Var2));
    }

    public void m(yx60 yx60Var) {
        z570 z570Var;
        if (!this.b || yx60Var.equals((yx60) this.h)) {
            return;
        }
        this.h = yx60Var;
        o070 o070Var = (o070) ((vp40) this.k).c;
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = o070Var.T;
        if (looper != looperMyLooper) {
            k530.f(u.k("Current looper (", looperMyLooper == null ? "null" : looperMyLooper.getThread().getName(), ") is not the playback looper (", looper == null ? "null" : looper.getThread().getName(), ")"));
            return;
        }
        yx60 yx60Var2 = o070Var.q;
        if (yx60Var2 == null || yx60Var.equals(yx60Var2)) {
            return;
        }
        o070Var.q = yx60Var;
        ym60 ym60Var = o070Var.l;
        if (ym60Var != null) {
            q070 q070Var = (q070) ym60Var.c;
            synchronized (q070Var.b) {
                z570Var = q070Var.r;
            }
            if (z570Var != null) {
                synchronized (z570Var.c) {
                    z570Var.f.getClass();
                }
            }
        }
    }

    public void n() {
        Thread thread = Looper.getMainLooper().getThread();
        if (thread == null) {
            return;
        }
        synchronized (this.c) {
            ((WeakHashMap) this.e).put(thread, Boolean.TRUE);
        }
        thread.setUncaughtExceptionHandler(new rl40(this, thread.getUncaughtExceptionHandler(), (byte) 1));
    }

    @Override // defpackage.d550
    public void y(boolean z, Context context, d150 d150Var) {
        float f;
        fp50 fp50Var = (fp50) this.e;
        lf40 lf40Var = (lf40) this.i;
        hv40 hv40Var = (hv40) ha50.k((sp40) this.c);
        gt40 gt40Var = (gt40) this.f;
        gt40Var.S0(true);
        boolean z2 = this.b;
        boolean z3 = false;
        boolean zA = z2 ? lf40Var.a(false) : false;
        m170 m170Var = g470.A.c;
        boolean zH = m170.h((Context) this.d);
        if (z2) {
            synchronized (lf40Var) {
                z3 = lf40Var.b;
            }
        }
        if (z2) {
            synchronized (lf40Var) {
                f = lf40Var.c;
            }
        } else {
            f = 0.0f;
        }
        zzl zzlVar = new zzl(zA, zH, z3, f, z, fp50Var.O, false);
        if (d150Var != null) {
            d150Var.d();
        }
        c550 c550Var = (c550) hv40Var.w.g();
        gt40 gt40Var2 = (gt40) this.f;
        VersionInfoParcel versionInfoParcel = (VersionInfoParcel) this.g;
        int i = fp50Var.Q;
        String str = fp50Var.B;
        ip50 ip50Var = fp50Var.s;
        r760.c(context, new AdOverlayInfoParcel(c550Var, gt40Var2, i, versionInfoParcel, str, zzlVar, ip50Var.b, ip50Var.a, ((dq50) this.h).f, d150Var, fp50Var.b() ? (cg50) this.j : null, gt40Var.E()), true, (pa50) this.k);
    }

    public vl40() {
        this.c = new HashMap();
        this.d = new HashMap();
        this.f = new HashMap();
        this.g = new HashSet();
        this.h = new HashSet();
        this.i = new HashSet();
        this.j = new HashMap();
        this.k = new HashSet();
        this.e = new WeakHashMap();
    }

    public vl40(Context context, VersionInfoParcel versionInfoParcel, sp40 sp40Var, fp50 fp50Var, gt40 gt40Var, dq50 dq50Var, boolean z, lf40 lf40Var, cg50 cg50Var, pa50 pa50Var) {
        this.d = context;
        this.g = versionInfoParcel;
        this.c = sp40Var;
        this.e = fp50Var;
        this.f = gt40Var;
        this.h = dq50Var;
        this.i = lf40Var;
        this.b = z;
        this.j = cg50Var;
        this.k = pa50Var;
    }

    public vl40(Context context, vp40 vp40Var, if50 if50Var, vo30 vo30Var) {
        vl40 vl40Var;
        Context applicationContext = context.getApplicationContext();
        this.d = applicationContext;
        this.k = vp40Var;
        this.j = if50Var;
        this.i = vo30Var;
        int i = vi50.a;
        Looper looperMyLooper = Looper.myLooper();
        vc2 vc2Var = null;
        Handler handler = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, null);
        this.c = handler;
        this.e = new uc2(this, (byte) 1);
        this.f = new fl1(this, HttpConstants.CR);
        yx60 yx60Var = yx60.c;
        String str = Build.MANUFACTURER;
        Uri uriFor = (str.equals("Amazon") || str.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        if (uriFor != null) {
            vl40Var = this;
            vc2Var = new vc2(vl40Var, handler, applicationContext.getContentResolver(), uriFor, (byte) 1);
        } else {
            vl40Var = this;
        }
        vl40Var.g = vc2Var;
    }

    public vl40(Context context, vo30 vo30Var) {
        vo30 vo30Var2 = new vo30((Object) vo30Var, (byte) 24);
        sr1 sr1Var = new sr1(context);
        ho3 ho3Var = new ho3(context, (byte) 5);
        r160 r160Var = new r160((byte) 7);
        fn3 fn3Var = new fn3(context);
        context.getClass();
        this.d = context;
        this.c = vo30Var2;
        this.e = sr1Var;
        this.f = ho3Var;
        this.g = r160Var;
        this.h = fn3Var;
        int i = vi50.a;
        Looper looperMyLooper = Looper.myLooper();
        this.i = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
        if50 if50Var = if50.b;
        this.j = zt60.c;
        this.k = new pm60(vi50.t(20L), vi50.t(500L));
    }

    public vl40(xvk xvkVar, gwo gwoVar, dgn dgnVar, n030 n030Var) {
        xvkVar.getClass();
        gwoVar.getClass();
        this.c = xvkVar;
        this.d = gwoVar;
        this.e = dgnVar;
        this.f = n030Var;
        e6x e6xVarO = al6.O(nwk.a);
        this.g = e6xVarO;
        this.h = oo3.s(e6xVarO);
        this.i = y9a.b;
        this.j = al6.O(0);
        this.k = al6.O(jaa.b);
    }

    public vl40(hvf hvfVar) {
        this.c = hvfVar;
        this.d = new j3h((Object) this, (byte) 17);
        this.e = new n3y(new Handler(va20.x(), null));
    }

    public vl40(ListDetailsFragment listDetailsFragment, el20 el20Var, da2 da2Var, har harVar, jiu jiuVar, r7s r7sVar, prj prjVar) {
        this.f = listDetailsFragment;
        this.g = da2Var;
        this.h = harVar;
        this.i = jiuVar;
        this.j = r7sVar;
        this.k = prjVar;
        ll20 viewModelStore = listDetailsFragment.getViewModelStore();
        hw6 hw6VarS = baj.S(listDetailsFragment);
        viewModelStore.getClass();
        hw6VarS.getClass();
        this.c = (wfi) euw.m(new euw(viewModelStore, el20Var, hw6VarS), tos.a.b(wfi.class));
        Bundle arguments = listDetailsFragment.getArguments();
        this.b = arguments != null ? arguments.getBoolean("arg:log_activation_analytics") : false;
        y childFragmentManager = listDetailsFragment.getChildFragmentManager();
        childFragmentManager.getClass();
        Context contextRequireContext = listDetailsFragment.requireContext();
        contextRequireContext.getClass();
        this.d = new q06(contextRequireContext, childFragmentManager);
        this.e = new tfi(this);
    }
}
