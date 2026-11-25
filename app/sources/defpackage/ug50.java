package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ug50 implements ng50 {
    public final dv40 a;
    public final i950 b;
    public final dq50 c;
    public final Executor d;
    public final VersionInfoParcel e;
    public final lf40 f;
    public final boolean g = ((Boolean) qb40.d.c.a(xa40.B8)).booleanValue();
    public final cg50 h;
    public final ia50 i;
    public final pa50 j;

    public ug50(dv40 dv40Var, Context context, Executor executor, i950 i950Var, dq50 dq50Var, VersionInfoParcel versionInfoParcel, lf40 lf40Var, cg50 cg50Var, ia50 ia50Var, pa50 pa50Var) {
        this.a = dv40Var;
        this.d = executor;
        this.b = i950Var;
        this.c = dq50Var;
        this.e = versionInfoParcel;
        this.f = lf40Var;
        this.h = cg50Var;
        this.i = ia50Var;
        this.j = pa50Var;
    }

    @Override // defpackage.ng50
    public final lpi a(zp50 zp50Var, fp50 fp50Var) {
        kmu kmuVar = new kmu((byte) 24);
        f660 f660Var = f660.c;
        zt30 zt30Var = new zt30(this, fp50Var, zp50Var, kmuVar, (byte) 3);
        Executor executor = this.d;
        y460 y460VarH = ha50.h(f660Var, zt30Var, executor);
        y460VarH.k(new hl30(kmuVar, (byte) 11), executor);
        return y460VarH;
    }

    @Override // defpackage.ng50
    public final boolean b(zp50 zp50Var, fp50 fp50Var) {
        ip50 ip50Var = fp50Var.s;
        return (ip50Var == null || ip50Var.a == null) ? false : true;
    }
}
