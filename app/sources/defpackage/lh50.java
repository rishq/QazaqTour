package defpackage;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import io.netty.handler.codec.http.HttpConstants;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lh50 implements ng50 {
    public final Context b;
    public final i950 c;
    public final dq50 d;
    public final Executor e;
    public final VersionInfoParcel f;
    public final lf40 g;
    public final cg50 i;
    public final ia50 j;
    public final pa50 k;
    public final Object l;
    public final /* synthetic */ byte a = 0;
    public final boolean h = ((Boolean) qb40.d.c.a(xa40.B8)).booleanValue();

    public lh50(Context context, VersionInfoParcel versionInfoParcel, dq50 dq50Var, Executor executor, iv40 iv40Var, i950 i950Var, lf40 lf40Var, cg50 cg50Var, ia50 ia50Var, pa50 pa50Var) {
        this.b = context;
        this.d = dq50Var;
        this.l = iv40Var;
        this.e = executor;
        this.f = versionInfoParcel;
        this.c = i950Var;
        this.g = lf40Var;
        this.i = cg50Var;
        this.j = ia50Var;
        this.k = pa50Var;
    }

    @Override // defpackage.ng50
    public final lpi a(zp50 zp50Var, fp50 fp50Var) {
        byte b = this.a;
        Executor executor = this.e;
        switch (b) {
            case 0:
                kmu kmuVar = new kmu((byte) 24);
                y460 y460VarH = ha50.h(f660.c, new zt30(this, fp50Var, zp50Var, kmuVar, (byte) 7), executor);
                y460VarH.k(new hl30(kmuVar, (byte) 12), executor);
                return y460VarH;
            default:
                kmu kmuVar2 = new kmu((byte) 24);
                y460 y460VarH2 = ha50.h(f660.c, new zt30(this, fp50Var, zp50Var, kmuVar2, (byte) 9), executor);
                y460VarH2.k(new hl30(kmuVar2, HttpConstants.CR), executor);
                return y460VarH2;
        }
    }

    @Override // defpackage.ng50
    public final boolean b(zp50 zp50Var, fp50 fp50Var) {
        switch (this.a) {
            case 0:
                ip50 ip50Var = fp50Var.s;
                return (ip50Var == null || ip50Var.a == null) ? false : true;
            default:
                ip50 ip50Var2 = fp50Var.s;
                return (ip50Var2 == null || ip50Var2.a == null) ? false : true;
        }
    }

    public lh50(Context context, VersionInfoParcel versionInfoParcel, dq50 dq50Var, Executor executor, mv40 mv40Var, i950 i950Var, lf40 lf40Var, cg50 cg50Var, ia50 ia50Var, pa50 pa50Var) {
        this.b = context;
        this.d = dq50Var;
        this.l = mv40Var;
        this.e = executor;
        this.f = versionInfoParcel;
        this.c = i950Var;
        this.g = lf40Var;
        this.i = cg50Var;
        this.j = ia50Var;
        this.k = pa50Var;
    }
}
