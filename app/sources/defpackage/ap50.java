package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Pair;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ap50 {
    public final Context a;
    public final Executor b;
    public final av40 c;
    public final vo50 d;
    public final lo50 e;
    public final aq50 f;
    public final is50 g;
    public final cq50 h;
    public lpi i;

    public ap50(Context context, Executor executor, av40 av40Var, lo50 lo50Var, vo50 vo50Var, cq50 cq50Var, aq50 aq50Var) {
        this.a = context;
        this.b = executor;
        this.c = av40Var;
        this.e = lo50Var;
        this.d = vo50Var;
        this.h = cq50Var;
        this.f = aq50Var;
        this.g = av40Var.c();
    }

    public final boolean a(zzm zzmVar, String str, tj50 tj50Var, uj50 uj50Var) {
        hs50 hs50Var;
        byte b = 0;
        Executor executor = this.b;
        if (str == null) {
            zvz.T("Ad unit ID should not be null for rewarded video ad.");
            executor.execute(new kd50((Object) this, (byte) 9));
            return false;
        }
        lpi lpiVar = this.i;
        if (lpiVar != null && !lpiVar.isDone()) {
            return false;
        }
        boolean zBooleanValue = ((Boolean) xb40.c.e()).booleanValue();
        lo50 lo50Var = this.e;
        if (!zBooleanValue || lo50Var.k() == null) {
            hs50Var = null;
        } else {
            hs50Var = (hs50) ((mv40) lo50Var.k()).g.g();
            hs50Var.i(5);
            hs50Var.b(zzmVar.q);
            hs50Var.f(zzmVar.n);
        }
        boolean z = zzmVar.g;
        Context context = this.a;
        nq50.b(context, z);
        if (((Boolean) qb40.d.c.a(xa40.C8)).booleanValue() && zzmVar.g) {
            ((ec50) this.c.v.g()).f(true);
        }
        Pair pair = new Pair(fa50.PUBLIC_API_CALL.zza(), Long.valueOf(zzmVar.A));
        String strZza = fa50.DYNAMITE_ENTER.zza();
        g470.A.getClass();
        Bundle bundleA = ha50.a(pair, new Pair(strZza, Long.valueOf(System.currentTimeMillis())));
        cq50 cq50Var = this.h;
        cq50Var.c = str;
        cq50Var.b = new zzr("reward_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false);
        cq50Var.a = zzmVar;
        cq50Var.t = bundleA;
        dq50 dq50VarA = cq50Var.a();
        ds50 ds50VarC = cs50.c(context, gs50.c(dq50VarA), 5, zzmVar);
        zo50 zo50Var = new zo50();
        zo50Var.a = dq50VarA;
        lpi lpiVarJ = lo50Var.j(new ne20(zo50Var, null, false, (byte) 22), new qvy((Object) this, (byte) 26));
        this.i = lpiVarJ;
        lpiVarJ.k(new d660(lpiVarJ, new f2w((byte) 22, (Object) this, (Object) uj50Var, (Object) hs50Var, (Object) ds50VarC, (Object) zo50Var, false), b), executor);
        return true;
    }

    public final cv40 b(jo50 jo50Var) {
        cv40 cv40Var = new cv40(this.c.b, (byte) 1);
        m050 m050Var = new m050();
        m050Var.a = this.a;
        m050Var.b = ((zo50) jo50Var).a;
        m050Var.d = this.f;
        cv40Var.f = new m050(m050Var);
        cv40Var.e = new b350(new e18());
        return cv40Var;
    }
}
