package com.bumptech.glide;

import android.app.ActivityManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Looper;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import com.bumptech.glide.integration.okhttp3.OkHttpGlideModule;
import defpackage.cv5;
import defpackage.e0f;
import defpackage.fb20;
import defpackage.ga6;
import defpackage.h0f;
import defpackage.i0f;
import defpackage.i1f;
import defpackage.j0f;
import defpackage.j52;
import defpackage.k530;
import defpackage.kf60;
import defpackage.lwh;
import defpackage.m7t;
import defpackage.mcj;
import defpackage.mnj;
import defpackage.n030;
import defpackage.n0e;
import defpackage.n7t;
import defpackage.o38;
import defpackage.qnj;
import defpackage.qyk;
import defpackage.rbc;
import defpackage.rc2;
import defpackage.s2j;
import defpackage.sx5;
import defpackage.t6;
import defpackage.ta20;
import defpackage.ud;
import defpackage.xc3;
import defpackage.ykg;
import defpackage.zna;
import io.ktor.utils.io.ByteChannelKt;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements ComponentCallbacks2 {
    public static volatile a j;
    public static volatile boolean k;
    public final zna b;
    public final xc3 c;
    public final qnj d;
    public final e0f e;
    public final lwh f;
    public final n7t g;
    public final cv5 h;
    public final ArrayList i = new ArrayList();

    public a(Context context, zna znaVar, qnj qnjVar, xc3 xc3Var, lwh lwhVar, n7t n7tVar, cv5 cv5Var, ga6 ga6Var, j52 j52Var, List list, List list2, kf60 kf60Var, n030 n030Var) {
        this.b = znaVar;
        this.c = xc3Var;
        this.f = lwhVar;
        this.d = qnjVar;
        this.g = n7tVar;
        this.h = cv5Var;
        this.e = new e0f(context, lwhVar, new rc2(this, list2, kf60Var), new sx5(), ga6Var, j52Var, list, znaVar, n030Var);
    }

    public static a a(Context context) {
        if (j == null) {
            GeneratedAppGlideModule generatedAppGlideModule = null;
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Glide", 5)) {
                    Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
            } catch (IllegalAccessException e) {
                i1f.n("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e);
                return null;
            } catch (InstantiationException e2) {
                i1f.n("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e2);
                return null;
            } catch (NoSuchMethodException e3) {
                i1f.n("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e3);
                return null;
            } catch (InvocationTargetException e4) {
                i1f.n("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e4);
                return null;
            }
            synchronized (a.class) {
                if (j == null) {
                    if (k) {
                        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
                    }
                    k = true;
                    try {
                        b(context, generatedAppGlideModule);
                        k = false;
                    } catch (Throwable th) {
                        k = false;
                        throw th;
                    }
                }
            }
        }
        return j;
    }

    public static void b(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        List list;
        o38 o38Var = new o38();
        Context applicationContext = context.getApplicationContext();
        List list2 = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == null || !(generatedAppGlideModule instanceof GeneratedAppGlideModuleImpl)) {
            if (Log.isLoggable("ManifestParser", 3)) {
                Log.d("ManifestParser", "Loading Glide modules");
            }
            ArrayList arrayList = new ArrayList();
            try {
                ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
                if (applicationInfo != null && applicationInfo.metaData != null) {
                    if (Log.isLoggable("ManifestParser", 2)) {
                        Log.v("ManifestParser", "Got app info metadata: " + applicationInfo.metaData);
                    }
                    for (String str : applicationInfo.metaData.keySet()) {
                        if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                            arrayList.add(s2j.c0(str));
                            if (Log.isLoggable("ManifestParser", 3)) {
                                Log.d("ManifestParser", "Loaded Glide module: " + str);
                            }
                        }
                    }
                    if (Log.isLoggable("ManifestParser", 3)) {
                        Log.d("ManifestParser", "Finished loading Glide modules");
                    }
                } else if (Log.isLoggable("ManifestParser", 3)) {
                    Log.d("ManifestParser", "Got null app info metadata");
                }
                list = arrayList;
            } catch (PackageManager.NameNotFoundException e) {
                rbc.i("Unable to find metadata to parse GlideModules", e);
                return;
            }
        } else {
            list = list2;
        }
        if (generatedAppGlideModule != null && !new HashSet().isEmpty()) {
            HashSet hashSet = new HashSet();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                OkHttpGlideModule okHttpGlideModule = (OkHttpGlideModule) it.next();
                if (hashSet.contains(okHttpGlideModule.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        Log.d("Glide", "AppGlideModule excludes manifest GlideModule: " + okHttpGlideModule);
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Log.d("Glide", "Discovered GlideModule from manifest: " + ((OkHttpGlideModule) it2.next()).getClass());
            }
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            ((OkHttpGlideModule) it3.next()).getClass();
        }
        if (generatedAppGlideModule != null) {
            generatedAppGlideModule.t(applicationContext, o38Var);
        }
        byte b = 1;
        if (((i0f) o38Var.e) == null) {
            ud udVar = new ud(b);
            if (i0f.c == 0) {
                i0f.c = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i = i0f.c;
            if (TextUtils.isEmpty("source")) {
                k530.l("Name must be non-null and non-empty, but given: source");
                return;
            }
            o38Var.e = new i0f(new ThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new h0f(udVar, "source", false)));
        }
        if (((i0f) o38Var.f) == null) {
            ud udVar2 = new ud(b);
            if (TextUtils.isEmpty("disk-cache")) {
                k530.l("Name must be non-null and non-empty, but given: disk-cache");
                return;
            }
            o38Var.f = new i0f(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new h0f(udVar2, "disk-cache", true)));
        }
        if (((i0f) o38Var.o) == null) {
            if (i0f.c == 0) {
                i0f.c = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i2 = i0f.c >= 4 ? 2 : 1;
            ud udVar3 = new ud(b);
            if (TextUtils.isEmpty("animation")) {
                k530.l("Name must be non-null and non-empty, but given: animation");
                return;
            }
            o38Var.o = new i0f(new ThreadPoolExecutor(i2, i2, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new h0f(udVar3, "animation", true)));
        }
        t6 t6Var = (t6) o38Var.h;
        if (t6Var == null) {
            qyk qykVar = new qyk(applicationContext);
            t6 t6Var2 = new t6();
            Context context2 = qykVar.a;
            float f = qykVar.d;
            ActivityManager activityManager = qykVar.b;
            int i3 = activityManager.isLowRamDevice() ? 2097152 : 4194304;
            t6Var2.c = i3;
            int iRound = Math.round(activityManager.getMemoryClass() * ByteChannelKt.CHANNEL_MAX_SIZE * (activityManager.isLowRamDevice() ? 0.33f : 0.4f));
            DisplayMetrics displayMetrics = (DisplayMetrics) qykVar.c.c;
            float f2 = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
            int iRound2 = Math.round(f2 * f);
            int iRound3 = Math.round(f2 * 2.0f);
            int i4 = iRound - i3;
            int i5 = iRound3 + iRound2;
            if (i5 <= i4) {
                t6Var2.b = iRound3;
                t6Var2.a = iRound2;
            } else {
                float f3 = i4 / (f + 2.0f);
                int iRound4 = Math.round(2.0f * f3);
                t6Var2.b = iRound4;
                iRound2 = Math.round(f3 * f);
                t6Var2.a = iRound2;
                iRound3 = iRound4;
            }
            if (Log.isLoggable("MemorySizeCalculator", 3)) {
                StringBuilder sb = new StringBuilder("Calculation complete, Calculated memory cache size: ");
                sb.append(Formatter.formatFileSize(context2, iRound3));
                sb.append(", pool size: ");
                sb.append(Formatter.formatFileSize(context2, iRound2));
                sb.append(", byte array size: ");
                sb.append(Formatter.formatFileSize(context2, i3));
                sb.append(", memory class limited? ");
                sb.append(i5 > iRound);
                sb.append(", max size: ");
                sb.append(Formatter.formatFileSize(context2, iRound));
                sb.append(", memoryClass: ");
                sb.append(activityManager.getMemoryClass());
                sb.append(", isLowMemoryDevice: ");
                sb.append(activityManager.isLowRamDevice());
                Log.d("MemorySizeCalculator", sb.toString());
            }
            o38Var.h = t6Var2;
            t6Var = t6Var2;
        } else {
            list = list;
        }
        if (((cv5) o38Var.i) == null) {
            o38Var.i = new cv5();
        }
        if (((xc3) o38Var.c) == null) {
            int i6 = t6Var.a;
            if (i6 > 0) {
                o38Var.c = new mnj(i6);
            } else {
                o38Var.c = new fb20((byte) 25);
            }
        }
        if (((lwh) o38Var.m) == null) {
            o38Var.m = new lwh(((t6) o38Var.h).c);
        }
        if (((qnj) o38Var.d) == null) {
            o38Var.d = new qnj(((t6) o38Var.h).b, (byte) 2);
        }
        if (((ykg) o38Var.g) == null) {
            o38Var.g = new ykg(applicationContext);
        }
        if (((zna) o38Var.l) == null) {
            o38Var.l = new zna((qnj) o38Var.d, (ykg) o38Var.g, (i0f) o38Var.f, (i0f) o38Var.e, new i0f(new ThreadPoolExecutor(0, Integer.MAX_VALUE, 10000L, TimeUnit.MILLISECONDS, new SynchronousQueue(), new h0f(new ud((byte) 1), "source-unlimited", false))), (i0f) o38Var.o);
        }
        List list3 = (List) o38Var.p;
        if (list3 == null) {
            o38Var.p = Collections.EMPTY_LIST;
        } else {
            o38Var.p = Collections.unmodifiableList(list3);
        }
        j0f j0fVar = (j0f) o38Var.k;
        n030 n030Var = new n030();
        n030Var.b = Collections.unmodifiableMap(new HashMap(j0fVar.a));
        a aVar = new a(applicationContext, (zna) o38Var.l, (qnj) o38Var.d, (xc3) o38Var.c, (lwh) o38Var.m, new n7t(n030Var), (cv5) o38Var.i, (ga6) o38Var.n, (j52) o38Var.j, (List) o38Var.p, list, generatedAppGlideModule, n030Var);
        applicationContext.registerComponentCallbacks(aVar);
        j = aVar;
    }

    public static m7t c(Context context) {
        mcj.I(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return a(context).g.b(context);
    }

    public static m7t d(Fragment fragment) {
        Context context = fragment.getContext();
        mcj.I(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        n7t n7tVar = a(context).g;
        n7tVar.getClass();
        mcj.I(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (!(Looper.myLooper() == Looper.getMainLooper())) {
            return n7tVar.b(fragment.getContext().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            n0e n0eVar = n7tVar.g;
            fragment.getActivity();
            n0eVar.getClass();
        }
        y childFragmentManager = fragment.getChildFragmentManager();
        Context context2 = fragment.getContext();
        return n7tVar.h.a(context2, a(context2.getApplicationContext()), fragment.getLifecycle(), childFragmentManager, fragment.isVisible());
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        ta20.w();
        this.d.j(0L);
        this.c.i();
        lwh lwhVar = this.f;
        synchronized (lwhVar) {
            lwhVar.c(0);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        long j2;
        ta20.w();
        synchronized (this.i) {
            try {
                Iterator it = this.i.iterator();
                while (it.hasNext()) {
                    ((m7t) it.next()).getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        qnj qnjVar = this.d;
        qnjVar.getClass();
        if (i >= 40) {
            qnjVar.j(0L);
        } else if (i >= 20 || i == 15) {
            synchronized (qnjVar) {
                j2 = qnjVar.b;
            }
            qnjVar.j(j2 / 2);
        }
        this.c.b(i);
        lwh lwhVar = this.f;
        synchronized (lwhVar) {
            try {
                if (i >= 40) {
                    synchronized (lwhVar) {
                        lwhVar.c(0);
                    }
                } else if (i >= 20 || i == 15) {
                    lwhVar.c(lwhVar.a / 2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
