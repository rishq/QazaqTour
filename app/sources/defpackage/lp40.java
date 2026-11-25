package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.ads.internal.util.client.zzr;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lp40 {
    public final Object a = new Object();
    public final mp60 b;
    public final np40 c;
    public boolean d;
    public Context e;
    public VersionInfoParcel f;
    public String g;
    public dl h;
    public Boolean i;
    public final AtomicInteger j;
    public final AtomicInteger k;
    public final kp40 l;
    public final Object m;
    public lpi n;
    public final AtomicBoolean o;

    public lp40() {
        mp60 mp60Var = new mp60();
        this.b = mp60Var;
        this.c = new np40(ua40.f.c, mp60Var);
        this.d = false;
        this.h = null;
        this.i = null;
        this.j = new AtomicInteger(0);
        this.k = new AtomicInteger(0);
        this.l = new kp40();
        this.m = new Object();
        this.o = new AtomicBoolean();
    }

    public final boolean a(Context context) {
        if (((Boolean) qb40.d.c.a(xa40.b8)).booleanValue()) {
            return this.o.get();
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final Resources b() {
        if (this.f.e) {
            return this.e.getResources();
        }
        try {
            boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.za)).booleanValue();
            Context context = this.e;
            if (zBooleanValue) {
                return zs40.d(context).a.getResources();
            }
            zs40.d(context).a.getResources();
            return null;
        } catch (zzr e) {
            zvz.X("Cannot load resource from dynamite apk or local jar", e);
            return null;
        }
    }

    public final dl c() {
        dl dlVar;
        synchronized (this.a) {
            dlVar = this.h;
        }
        return dlVar;
    }

    public final mp60 d() {
        mp60 mp60Var;
        synchronized (this.a) {
            mp60Var = this.b;
        }
        return mp60Var;
    }

    public final lpi e() {
        if (this.e != null) {
            if (!((Boolean) qb40.d.c.a(xa40.O2)).booleanValue()) {
                synchronized (this.m) {
                    try {
                        lpi lpiVar = this.n;
                        if (lpiVar != null) {
                            return lpiVar;
                        }
                        lpi lpiVarB = qp40.a.b(new mh9(this, (byte) 7));
                        this.n = lpiVarB;
                        return lpiVarB;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return ha50.e(new ArrayList());
    }

    public final void f(Context context, VersionInfoParcel versionInfoParcel) {
        dl dlVar;
        synchronized (this.a) {
            try {
                if (!this.d) {
                    this.e = context.getApplicationContext();
                    this.f = versionInfoParcel;
                    g470.A.f.z(this.c);
                    this.b.p(this.e);
                    vl40.f(this.e, this.f);
                    qa40 qa40Var = xa40.W1;
                    qb40 qb40Var = qb40.d;
                    if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                        dlVar = new dl();
                    } else {
                        zvz.N("CsiReporterFactory: CSI is not enabled. No CSI reporter created.");
                        dlVar = null;
                    }
                    this.h = dlVar;
                    if (dlVar != null) {
                        rp40.b(new jp40(this, (byte) 0).B1(), "AppState.registerCsiReporter");
                    }
                    Context context2 = this.e;
                    if (((Boolean) qb40Var.c.a(xa40.b8)).booleanValue()) {
                        try {
                            ((ConnectivityManager) context2.getSystemService("connectivity")).registerDefaultNetworkCallback(new vgw(this, (byte) 2));
                        } catch (RuntimeException e) {
                            zvz.X("Failed to register network callback", e);
                            this.o.set(true);
                        }
                    }
                    this.d = true;
                    e();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g470.A.c.x(context, versionInfoParcel.b);
    }

    public final void g(String str, Throwable th) {
        vl40.f(this.e, this.f).d(th, str, ((Double) lc40.f.e()).floatValue());
    }

    public final void h(String str, Throwable th) {
        vl40.f(this.e, this.f).c(str, th);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:4:0x0007, B:6:0x000b, B:8:0x001d, B:10:0x002d, B:13:0x0037, B:14:0x0040), top: B:19:0x0007 }] */
    public final void i(String str, Throwable th) {
        wl40 kdwVar;
        Context context = this.e;
        VersionInfoParcel versionInfoParcel = this.f;
        synchronized (vl40.l) {
            try {
                kdwVar = vl40.n;
                if (kdwVar == null) {
                    qa40 qa40Var = xa40.r7;
                    qb40 qb40Var = qb40.d;
                    if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue()) {
                        if (((Boolean) qb40Var.c.a(xa40.q7)).booleanValue()) {
                            kdwVar = new kdw((byte) 14);
                            vl40.n = kdwVar;
                        } else {
                            kdwVar = new vl40(context, versionInfoParcel);
                            vl40.n = kdwVar;
                        }
                    } else {
                        kdwVar = new kdw((byte) 14);
                        vl40.n = kdwVar;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        kdwVar.c(str, th);
    }
}
