package com.amplitude.android.plugins;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.amplitude.core.platform.Plugin;
import defpackage.a01;
import defpackage.al6;
import defpackage.boj;
import defpackage.cax;
import defpackage.e0;
import defpackage.f04;
import defpackage.hct;
import defpackage.j62;
import defpackage.ji;
import defpackage.ko40;
import defpackage.l91;
import defpackage.ln1;
import defpackage.m7h;
import defpackage.mj6;
import defpackage.n640;
import defpackage.njq;
import defpackage.pi9;
import defpackage.sm3;
import defpackage.tar;
import defpackage.u61;
import defpackage.v39;
import defpackage.va0;
import defpackage.x1e;
import defpackage.x61;
import defpackage.xv2;
import defpackage.yrx;
import defpackage.zhf;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/amplitude/android/plugins/AndroidLifecyclePlugin;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "Lcom/amplitude/core/platform/Plugin;", "android"}, k = 1, mv = {1, 9, 0}, xi = 48)
@v39
public final class AndroidLifecyclePlugin implements Application.ActivityLifecycleCallbacks, Plugin {
    public final ji b;
    public final tar c;
    public final njq d;
    public va0 e;
    public PackageInfo f;
    public ko40 g;
    public va0 h;
    public x1e i;
    public f04 j;
    public final LinkedHashMap k;
    public final LinkedHashSet l;
    public final LinkedHashMap m;
    public boolean n;
    public mj6 o;
    public boolean p;
    public volatile String q;
    public volatile String r;

    public AndroidLifecyclePlugin(ji jiVar) {
        jiVar.getClass();
        tar tarVar = new tar();
        this.b = jiVar;
        this.c = tarVar;
        this.d = njq.Utility;
        this.k = new LinkedHashMap();
        this.l = new LinkedHashSet();
        this.m = new LinkedHashMap();
    }

    @Override // com.amplitude.core.platform.Plugin
    public final void a(va0 va0Var) {
        PackageInfo packageInfo;
        super.a(va0Var);
        this.h = va0Var;
        CoroutineContext coroutineContext = va0Var.c.getCoroutineContext();
        this.o = al6.J(coroutineContext.plus(new yrx((m7h) coroutineContext.get(hct.j))));
        Context context = va0Var.a.b;
        context.getClass();
        Application application = (Application) context;
        try {
            packageInfo = application.getPackageManager().getPackageInfo(application.getPackageName(), 0);
            packageInfo.getClass();
        } catch (PackageManager.NameNotFoundException unused) {
            va0Var.f().error("Cannot find package with application.packageName: " + application.getPackageName());
            packageInfo = new PackageInfo();
        }
        this.f = packageInfo;
        va0 va0Var2 = this.h;
        Continuation continuation = null;
        if (va0Var2 == null) {
            Intrinsics.l("androidAmplitude");
            throw null;
        }
        this.g = new ko40(va0Var2);
        PackageInfo packageInfo2 = this.f;
        if (packageInfo2 == null) {
            Intrinsics.l("packageInfo");
            throw null;
        }
        String str = packageInfo2.versionName;
        if (str == null) {
            str = "Unknown";
        }
        String string = j62.M(packageInfo2).toString();
        l91 l91Var = (l91) g().g();
        this.q = l91Var.c(cax.APP_VERSION);
        this.r = l91Var.c(cax.APP_BUILD);
        ln1.f0(g().c, g().f, null, new x61(this, l91Var, str, string, (Continuation) null), 2);
        mj6 mj6Var = this.o;
        if (mj6Var == null) {
            Intrinsics.l("pluginScope");
            throw null;
        }
        pi9 pi9Var = pi9.a;
        zhf zhfVar = boj.a;
        ln1.f0(mj6Var, zhfVar, null, new e0((Object) this, (Object) application, continuation, (byte) 24), 2);
        sm3 sm3VarA = this.b.a();
        ji jiVar = this.b;
        WeakReference weakReference = new WeakReference(this);
        tar tarVar = this.c;
        mj6 mj6Var2 = this.o;
        if (mj6Var2 == null) {
            Intrinsics.l("pluginScope");
            throw null;
        }
        ln1.f0(mj6Var2, zhfVar.e, null, new e0((Object) tarVar, (Object) weakReference, continuation, (byte) 25), 2);
        mj6 mj6Var3 = this.o;
        if (mj6Var3 != null) {
            ln1.f0(mj6Var3, zhfVar, null, new a01((Object) sm3VarA, (Object) weakReference, (Object) application, (Object) jiVar, (Continuation) null, (byte) 2), 2);
        } else {
            Intrinsics.l("pluginScope");
            throw null;
        }
    }

    @Override // com.amplitude.core.platform.Plugin
    public final void b() {
        mj6 mj6Var = this.o;
        if (mj6Var != null) {
            al6.Z(mj6Var, null);
        }
        f04 f04Var = this.j;
        if (f04Var != null) {
            f04Var.h();
        }
        x1e x1eVar = this.i;
        if (x1eVar != null) {
            x1eVar.c();
        }
    }

    @Override // com.amplitude.core.platform.Plugin
    public final void e(va0 va0Var) {
        this.e = va0Var;
    }

    public final va0 g() {
        va0 va0Var = this.e;
        if (va0Var != null) {
            return va0Var;
        }
        Intrinsics.l("amplitude");
        throw null;
    }

    @Override // com.amplitude.core.platform.Plugin
    /* JADX INFO: renamed from: getType, reason: from getter */
    public final njq getB() {
        return this.d;
    }

    public final xv2 h() {
        va0 va0Var = this.h;
        if (va0Var == null) {
            Intrinsics.l("androidAmplitude");
            throw null;
        }
        n640 n640Var = va0Var.v;
        if (n640Var != null) {
            return (xv2) n640Var.x().b.getValue();
        }
        Intrinsics.l("autocaptureManager");
        throw null;
    }

    public final void i(Activity activity) {
        int iHashCode = activity.hashCode();
        Integer numValueOf = Integer.valueOf(iHashCode);
        LinkedHashSet linkedHashSet = this.l;
        if (linkedHashSet.contains(numValueOf)) {
            return;
        }
        linkedHashSet.add(Integer.valueOf(iHashCode));
        ko40 ko40Var = this.g;
        if (ko40Var != null) {
            ko40Var.F(activity, new u61(this, (byte) 0));
        } else {
            Intrinsics.l("defaultEventUtils");
            throw null;
        }
    }

    public final void j(Activity activity) {
        Intent intent = activity.getIntent();
        if (intent == null) {
            return;
        }
        int iIdentityHashCode = System.identityHashCode(intent);
        int iHashCode = activity.hashCode();
        Integer numValueOf = Integer.valueOf(iHashCode);
        LinkedHashMap linkedHashMap = this.m;
        Integer num = (Integer) linkedHashMap.get(numValueOf);
        if (num != null && num.intValue() == iIdentityHashCode) {
            return;
        }
        linkedHashMap.put(Integer.valueOf(iHashCode), Integer.valueOf(iIdentityHashCode));
        ko40 ko40Var = this.g;
        if (ko40Var != null) {
            ko40Var.I(activity);
        } else {
            Intrinsics.l("defaultEventUtils");
            throw null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        this.k.put(Integer.valueOf(activity.hashCode()), new WeakReference(activity));
        if (h().b()) {
            i(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
        int iHashCode = activity.hashCode();
        this.k.remove(Integer.valueOf(iHashCode));
        this.l.remove(Integer.valueOf(iHashCode));
        this.m.remove(Integer.valueOf(iHashCode));
        ko40 ko40Var = this.g;
        if (ko40Var != null) {
            ko40Var.G(activity);
        } else {
            Intrinsics.l("defaultEventUtils");
            throw null;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
        if (h().a()) {
            j(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
        if (!this.k.containsKey(Integer.valueOf(activity.hashCode()))) {
            Intent intent = activity.getIntent();
            onActivityCreated(activity, intent != null ? intent.getExtras() : null);
        }
        if (h().a()) {
            j(activity);
        }
        if (h().b()) {
            ko40 ko40Var = this.g;
            if (ko40Var != null) {
                ko40Var.J(activity);
            } else {
                Intrinsics.l("defaultEventUtils");
                throw null;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
    }
}
