package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fs40 implements sl60 {
    public final /* synthetic */ byte a;
    public final iu40 b;

    public /* synthetic */ fs40(iu40 iu40Var, byte b) {
        this.a = b;
        this.b = iu40Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        iu40 iu40Var = this.b;
        switch (b) {
            case 0:
                return new qr40(iu40Var.a());
            case 1:
                ApplicationInfo applicationInfo = iu40Var.a().getApplicationInfo();
                av50.b(applicationInfo);
                return applicationInfo;
            case 2:
                return new sv50(iu40Var.a(), g470.A.r.q());
            case 3:
                return mq50.G(iu40Var.a());
            case 4:
                return new rb50(iu40Var.a());
            case 5:
                return new qc50(iu40Var.a());
            case 6:
                Context contextA = iu40Var.a();
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                return new cf50(contextA, pp40Var);
            case 7:
                return new r350(iu40Var.a());
            case 8:
                pp40 pp40Var2 = qp40.a;
                av50.b(pp40Var2);
                return new mk50(pp40Var2, iu40Var.a(), (byte) 2);
            case 9:
                Context contextA2 = iu40Var.a();
                pp40 pp40Var3 = qp40.a;
                av50.b(pp40Var3);
                return new mk50(contextA2, pp40Var3, (byte) 6);
            case 10:
                pp40 pp40Var4 = qp40.a;
                av50.b(pp40Var4);
                return new mk50(pp40Var4, iu40Var.a(), (byte) 7);
            default:
                return new dn50(iu40Var.a());
        }
    }
}
