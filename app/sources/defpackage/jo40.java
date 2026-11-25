package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jo40 implements sl60 {
    public final /* synthetic */ byte a;
    public final rl60 b;
    public final tl60 c;

    public jo40(rl60 rl60Var, tl60 tl60Var) {
        this.a = (byte) 0;
        this.c = tl60Var;
        this.b = rl60Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        byte b2 = 0;
        tl60 tl60Var = this.c;
        rl60 rl60Var = this.b;
        switch (b) {
            case 0:
                return new m330((vl8) tl60Var.a, (io40) rl60Var.g(), (byte) 9);
            case 1:
                Context context = (Context) rl60Var.g();
                dv40 dv40Var = (dv40) tl60Var.a;
                pp40 pp40Var = qp40.a;
                av50.b(pp40Var);
                return new wg50(context, dv40Var, pp40Var, b2);
            case 2:
                return new yg50(b2, (Context) rl60Var.g(), (dv40) tl60Var.a);
            case 3:
                return new gh50((Context) rl60Var.g(), (py40) tl60Var.a);
            case 4:
                return new yg50((byte) 1, (Context) rl60Var.g(), (iv40) tl60Var.a);
            default:
                return new yg50((byte) 2, (Context) rl60Var.g(), (mv40) tl60Var.a);
        }
    }

    public /* synthetic */ jo40(rl60 rl60Var, tl60 tl60Var, byte b) {
        this.a = b;
        this.b = rl60Var;
        this.c = tl60Var;
    }
}
