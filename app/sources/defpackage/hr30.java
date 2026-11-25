package defpackage;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class hr30 implements Runnable {
    public final /* synthetic */ byte b;
    public /* synthetic */ long c;
    public /* synthetic */ Object d;
    public /* synthetic */ Object e;

    public /* synthetic */ hr30(ir30 ir30Var, Object obj, long j) {
        this.b = (byte) 0;
        this.d = ir30Var;
        this.e = obj;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = null;
        boolean z = false;
        switch (this.b) {
            case 0:
                ir30 ir30Var = (ir30) this.d;
                Object obj = this.e;
                long j = this.c;
                int i = vi50.a;
                fq60 fq60Var = ir30Var.b.b;
                ow60 ow60Var = fq60Var.s;
                gu60 gu60VarL = ow60Var.l();
                ow60Var.i(gu60VarL, 26, new x4c(gu60VarL, obj, j));
                if (fq60Var.J == obj) {
                    q7c q7cVar = fq60Var.n;
                    q7cVar.i(26, new l060((byte) 8));
                    q7cVar.h();
                }
                break;
            case 1:
                k040 k040Var = (k040) this.e;
                r040 r040Var = k040Var.b;
                r040Var.a(this.c, (String) this.d);
                r040Var.b(k040Var.toString());
                break;
            case 2:
                kt50 kt50Var = (kt50) this.d;
                long j2 = this.c;
                vd50 vd50Var = (vd50) this.e;
                qt50 qt50Var = kt50Var.n;
                if (qt50Var != null) {
                    qt50Var.f(jo.getAdFormat(kt50Var.e.c), null, "pano_ts", j2, vd50Var instanceof r050 ? ((r050) vd50Var).e : null);
                }
                break;
            case 3:
                uq60 uq60Var = (uq60) this.d;
                Bundle bundle = (Bundle) this.e;
                long j3 = this.c;
                if (!TextUtils.isEmpty(((ln60) uq60Var.c).o().c2())) {
                    uq60Var.j().m.b("Using developer consent only; google app id found");
                } else {
                    uq60Var.e2(bundle, 0, j3);
                }
                break;
            default:
                cu60 cu60Var = (cu60) this.e;
                cu60Var.g2((du60) this.d, false, this.c);
                cu60Var.g = null;
                ou60 ou60VarQ = ((ln60) cu60Var.c).q();
                ou60VarQ.S1();
                ou60VarQ.Y1();
                ou60VarQ.c2(new l650(ou60VarQ, str, z, (byte) 17));
                break;
        }
    }

    public /* synthetic */ hr30(Object obj, Object obj2, long j, byte b) {
        this.b = b;
        this.d = obj2;
        this.c = j;
        this.e = obj;
    }

    public /* synthetic */ hr30() {
        this.b = (byte) 3;
    }

    public /* synthetic */ hr30(kt50 kt50Var, long j, vd50 vd50Var) {
        this.b = (byte) 2;
        this.d = kt50Var;
        this.c = j;
        this.e = vd50Var;
    }
}
