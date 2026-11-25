package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class qo50 {
    public final Context a;
    public final Executor b;
    public final av40 c;
    public final mj50 d;
    public final vo50 e;
    public eb40 f;
    public final is50 g;
    public final cq50 h;
    public qr50 i;

    public qo50(Context context, Executor executor, av40 av40Var, mj50 mj50Var, vo50 vo50Var, cq50 cq50Var) {
        this.a = context;
        this.b = executor;
        this.c = av40Var;
        this.d = mj50Var;
        this.h = cq50Var;
        this.e = vo50Var;
        this.g = av40Var.c();
    }

    public final boolean a() {
        qr50 qr50Var = this.i;
        return (qr50Var == null || qr50Var.d.isDone()) ? false : true;
    }

    public final boolean b(zzm zzmVar, String str, tj50 tj50Var, uj50 uj50Var) {
        iv40 iv40Var;
        hs50 hs50Var;
        Executor executor = this.b;
        if (str == null) {
            zvz.T("Ad unit ID should not be null for interstitial ad.");
            executor.execute(new kd50(this, (byte) 8));
            return false;
        }
        if (a()) {
            return false;
        }
        qa40 qa40Var = xa40.C8;
        qb40 qb40Var = qb40.d;
        boolean zBooleanValue = ((Boolean) qb40Var.c.a(qa40Var)).booleanValue();
        av40 av40Var = this.c;
        if (zBooleanValue && zzmVar.g) {
            ((ec50) av40Var.v.g()).f(true);
        }
        zzr zzrVar = ((oo50) tj50Var).a;
        Pair pair = new Pair(fa50.PUBLIC_API_CALL.zza(), Long.valueOf(zzmVar.A));
        String strZza = fa50.DYNAMITE_ENTER.zza();
        g470.A.getClass();
        Bundle bundleA = ha50.a(pair, new Pair(strZza, Long.valueOf(System.currentTimeMillis())));
        cq50 cq50Var = this.h;
        cq50Var.c = str;
        cq50Var.b = zzrVar;
        cq50Var.a = zzmVar;
        cq50Var.t = bundleA;
        dq50 dq50VarA = cq50Var.a();
        int iC = gs50.c(dq50VarA);
        Context context = this.a;
        ds50 ds50VarC = cs50.c(context, iC, 4, zzmVar);
        boolean zBooleanValue2 = ((Boolean) qb40Var.c.a(xa40.Q7)).booleanValue();
        byte b = 23;
        mj50 mj50Var = this.d;
        if (zBooleanValue2) {
            av40 av40Var2 = av40Var.b;
            m050 m050Var = new m050();
            m050Var.a = context;
            m050Var.b = dq50VarA;
            m050 m050Var2 = new m050(m050Var);
            e18 e18Var = new e18();
            e18Var.g(mj50Var, executor);
            e18Var.h(mj50Var, executor);
            iv40Var = new iv40(av40Var2, new kdw(b), new b350(e18Var), m050Var2, new gfz((byte) 22), new xi50(this.f, (byte) 0), null, null);
        } else {
            e18 e18Var2 = new e18();
            HashSet hashSet = (HashSet) e18Var2.g;
            HashSet hashSet2 = (HashSet) e18Var2.d;
            vo50 vo50Var = this.e;
            if (vo50Var != null) {
                hashSet2.add(new i450(vo50Var, executor));
                hashSet.add(new i450(vo50Var, executor));
                e18Var2.f(vo50Var, executor);
            }
            av40 av40Var3 = av40Var.b;
            m050 m050Var3 = new m050();
            m050Var3.a = context;
            m050Var3.b = dq50VarA;
            m050 m050Var4 = new m050(m050Var3);
            e18Var2.g(mj50Var, executor);
            hashSet2.add(new i450(mj50Var, executor));
            hashSet.add(new i450(mj50Var, executor));
            e18Var2.f(mj50Var, executor);
            ((HashSet) e18Var2.c).add(new i450(mj50Var, executor));
            e18Var2.i(mj50Var, executor);
            e18Var2.h(mj50Var, executor);
            ((HashSet) e18Var2.o).add(new i450(mj50Var, executor));
            ((HashSet) e18Var2.k).add(new i450(mj50Var, executor));
            iv40Var = new iv40(av40Var3, new kdw(b), new b350(e18Var2), m050Var4, new gfz((byte) 22), new xi50(this.f, (byte) 0), null, null);
        }
        if (((Boolean) xb40.c.e()).booleanValue()) {
            hs50Var = (hs50) iv40Var.A.g();
            hs50Var.i(4);
            hs50Var.b(zzmVar.q);
            hs50Var.f(zzmVar.n);
        } else {
            hs50Var = null;
        }
        hs50 hs50Var2 = hs50Var;
        nz40 nz40Var = (nz40) iv40Var.F.g();
        qr50 qr50VarA = nz40Var.a(nz40Var.b());
        this.i = qr50VarA;
        qr50VarA.k(new d660(qr50VarA, new f2w((byte) 21, (Object) this, (Object) uj50Var, (Object) hs50Var2, (Object) ds50VarC, (Object) iv40Var, false), (byte) 0), executor);
        return 1;
    }
}
