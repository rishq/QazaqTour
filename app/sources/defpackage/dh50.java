package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dh50 implements ng50 {
    public final py40 a;
    public final Context b;
    public final i950 c;
    public final dq50 d;
    public final Executor e;
    public final iz50 f;
    public final ia50 g;

    public dh50(py40 py40Var, Context context, Executor executor, i950 i950Var, dq50 dq50Var, iz50 iz50Var, ia50 ia50Var) {
        this.b = context;
        this.a = py40Var;
        this.e = executor;
        this.c = i950Var;
        this.d = dq50Var;
        this.f = iz50Var;
        this.g = ia50Var;
    }

    @Override // defpackage.ng50
    public final lpi a(zp50 zp50Var, fp50 fp50Var) {
        return ha50.h(f660.c, new zt30(this, zp50Var, fp50Var, (byte) 4), this.e);
    }

    @Override // defpackage.ng50
    public final boolean b(zp50 zp50Var, fp50 fp50Var) {
        ip50 ip50Var = fp50Var.s;
        return (ip50Var == null || ip50Var.a == null) ? false : true;
    }
}
