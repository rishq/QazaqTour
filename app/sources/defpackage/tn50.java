package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import android.widget.FrameLayout;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class tn50 {
    public final Context a;
    public final Executor b;
    public final av40 c;
    public final sn50 d;
    public final lo50 e;
    public final VersionInfoParcel f;
    public final FrameLayout g;
    public final is50 h;
    public final cq50 i;
    public lpi j;

    public tn50(Context context, Executor executor, av40 av40Var, lo50 lo50Var, sn50 sn50Var, cq50 cq50Var, VersionInfoParcel versionInfoParcel) {
        this.a = context;
        this.b = executor;
        this.c = av40Var;
        this.e = lo50Var;
        this.d = sn50Var;
        this.i = cq50Var;
        this.f = versionInfoParcel;
        this.g = new FrameLayout(context);
        this.h = av40Var.c();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0030  */
    public final synchronized boolean a(zzm zzmVar, String str, tj50 tj50Var, uj50 uj50Var) throws Throwable {
        tn50 tn50Var;
        Throwable th;
        boolean z;
        hs50 hs50Var;
        dv40 dv40Var;
        try {
            try {
                try {
                    if (!zzmVar.d.getBoolean("is_sdk_preload", false)) {
                        try {
                            if (((Boolean) ac40.b.e()).booleanValue()) {
                                try {
                                    if (((Boolean) qb40.d.c.a(xa40.Oa)).booleanValue()) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    tn50Var = this;
                                }
                            } else {
                                z = false;
                            }
                            if (this.f.d < ((Integer) qb40.d.c.a(xa40.Pa)).intValue() || !z) {
                                cn1.t("loadAd must be called on the main UI thread.");
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            tn50Var = this;
                            th = th;
                        }
                    }
                    if (str == null) {
                        zvz.T("Ad unit ID should not be null for app open ad.");
                        this.b.execute(new kd50(this, (byte) 5));
                        return false;
                    }
                    if (this.j != null) {
                        return false;
                    }
                    if (!((Boolean) xb40.c.e()).booleanValue() || (dv40Var = (dv40) this.e.k()) == null) {
                        hs50Var = null;
                    } else {
                        hs50 hs50Var2 = (hs50) dv40Var.f.g();
                        hs50Var2.i(7);
                        hs50Var2.b(zzmVar.q);
                        hs50Var2.f(zzmVar.n);
                        hs50Var = hs50Var2;
                    }
                    nq50.b(this.a, zzmVar.g);
                    if (((Boolean) qb40.d.c.a(xa40.C8)).booleanValue() && zzmVar.g) {
                        ((ec50) this.c.v.g()).f(true);
                    }
                    Pair pair = new Pair(fa50.PUBLIC_API_CALL.zza(), Long.valueOf(zzmVar.A));
                    String strZza = fa50.DYNAMITE_ENTER.zza();
                    g470.A.getClass();
                    Bundle bundleA = ha50.a(pair, new Pair(strZza, Long.valueOf(System.currentTimeMillis())));
                    cq50 cq50Var = this.i;
                    cq50Var.c = str;
                    cq50Var.b = zzr.Z();
                    cq50Var.a = zzmVar;
                    cq50Var.t = bundleA;
                    Context context = this.a;
                    dq50 dq50VarA = cq50Var.a();
                    ds50 ds50VarC = cs50.c(context, gs50.c(dq50VarA), 7, zzmVar);
                    rn50 rn50Var = new rn50();
                    rn50Var.a = dq50VarA;
                    lpi lpiVarJ = this.e.j(new ne20(rn50Var, null, false, (byte) 22), new yg20(this, (byte) 16));
                    this.j = lpiVarJ;
                    tn50Var = this;
                    try {
                        try {
                            lpiVarJ.k(new d660(lpiVarJ, new f2w((byte) 20, (Object) tn50Var, (Object) uj50Var, (Object) hs50Var, (Object) ds50VarC, (Object) rn50Var, false), (byte) 0), tn50Var.b);
                            return true;
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    tn50Var = this;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
            tn50Var = this;
        }
        th = th;
        throw th;
    }

    public final synchronized cv40 b(jo50 jo50Var) {
        rn50 rn50Var = (rn50) jo50Var;
        if (((Boolean) qb40.d.c.a(xa40.P7)).booleanValue()) {
            m050 m050Var = new m050();
            m050Var.a = this.a;
            m050Var.b = rn50Var.a;
            m050 m050Var2 = new m050(m050Var);
            e18 e18Var = new e18();
            ((HashSet) e18Var.k).add(new i450(this.d, this.b));
            e18Var.i(this.d, this.b);
            b350 b350Var = new b350(e18Var);
            cv40 cv40Var = new cv40(this.c.b, (byte) 0);
            cv40Var.f = m050Var2;
            cv40Var.e = b350Var;
            return cv40Var;
        }
        sn50 sn50Var = this.d;
        sn50 sn50Var2 = new sn50(sn50Var.b);
        sn50Var2.i = sn50Var;
        e18 e18Var2 = new e18();
        e18Var2.f(sn50Var2, this.b);
        ((HashSet) e18Var2.f).add(new i450(sn50Var2, this.b));
        ((HashSet) e18Var2.p).add(new i450(sn50Var2, this.b));
        ((HashSet) e18Var2.o).add(new i450(sn50Var2, this.b));
        ((HashSet) e18Var2.k).add(new i450(sn50Var2, this.b));
        e18Var2.i(sn50Var2, this.b);
        e18Var2.q = sn50Var2;
        m050 m050Var3 = new m050();
        m050Var3.a = this.a;
        m050Var3.b = rn50Var.a;
        m050 m050Var4 = new m050(m050Var3);
        b350 b350Var2 = new b350(e18Var2);
        cv40 cv40Var2 = new cv40(this.c.b, (byte) 0);
        cv40Var2.f = m050Var4;
        cv40Var2.e = b350Var2;
        return cv40Var2;
    }
}
