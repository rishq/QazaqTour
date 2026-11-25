package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class r850 implements Callable {
    public final g620 b;
    public final Context c;
    public final pa50 d;
    public final cf50 e;
    public final Executor f;
    public final x340 g;
    public final VersionInfoParcel h;
    public final it50 i;
    public final cg50 j;
    public final eq50 k;

    public r850(Context context, Executor executor, x340 x340Var, VersionInfoParcel versionInfoParcel, g620 g620Var, cf50 cf50Var, it50 it50Var, pa50 pa50Var, cg50 cg50Var, eq50 eq50Var) {
        this.c = context;
        this.f = executor;
        this.g = x340Var;
        this.h = versionInfoParcel;
        this.b = g620Var;
        this.e = cf50Var;
        this.i = it50Var;
        this.d = pa50Var;
        this.j = cg50Var;
        this.k = eq50Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        t850 t850Var = new t850(this);
        synchronized (t850Var) {
            z460 z460VarG = ha50.g(ha50.f(new ov9(t850Var.c, t850Var.f, t850Var.g, t850Var.b, t850Var.k, t850Var.l, (String) qb40.d.c.a(xa40.I3)), qp40.f), new dx30((Object) t850Var, (byte) 2), t850Var.e);
            t850Var.m = z460VarG;
            rp40.b(z460VarG, "NativeJavascriptExecutor.initializeEngine");
        }
        return t850Var;
    }
}
