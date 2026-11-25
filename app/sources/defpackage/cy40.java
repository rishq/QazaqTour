package defpackage;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.client.zzr;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cy40 extends cz40 {
    public final Context j;
    public final View k;
    public final gt40 l;
    public final gp50 m;
    public final bz40 n;
    public final h650 o;
    public final p450 p;
    public final pl60 q;
    public final Executor r;
    public zzr s;

    public cy40(dl dlVar, Context context, gp50 gp50Var, View view, gt40 gt40Var, bz40 bz40Var, h650 h650Var, p450 p450Var, pl60 pl60Var, Executor executor) {
        super(dlVar);
        this.j = context;
        this.k = view;
        this.l = gt40Var;
        this.m = gp50Var;
        this.n = bz40Var;
        this.o = h650Var;
        this.p = p450Var;
        this.q = pl60Var;
        this.r = executor;
    }

    @Override // defpackage.cz40
    public final void a() {
        this.r.execute(new o340(this, (byte) 19));
        super.a();
    }

    public final int b() {
        qa40 qa40Var = xa40.A7;
        qb40 qb40Var = qb40.d;
        if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue() && this.b.g0) {
            if (!((Boolean) qb40Var.c.a(xa40.B7)).booleanValue()) {
                return 0;
            }
        }
        return ((hp50) this.a.b.d).c;
    }

    public final gp50 c() {
        zzr zzrVar = this.s;
        if (zzrVar != null) {
            return zzrVar.j ? new gp50(-3, 0, true) : new gp50(zzrVar.f, zzrVar.c, false);
        }
        fp50 fp50Var = this.b;
        if (fp50Var.c0) {
            for (String str : fp50Var.a) {
                if (str == null || !str.contains("FirstParty")) {
                }
            }
            View view = this.k;
            return new gp50(view.getWidth(), view.getHeight(), false);
        }
        return (gp50) fp50Var.r.get(0);
    }
}
