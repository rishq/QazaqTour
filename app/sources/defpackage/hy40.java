package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class hy40 implements sl60 {
    public final /* synthetic */ byte a = 0;
    public final wl60 b;
    public final wl60 c;
    public final lz40 d;
    public final wl60 e;

    public hy40(gi40 gi40Var, rl60 rl60Var, su40 su40Var, lz40 lz40Var, q050 q050Var) {
        this.b = rl60Var;
        this.c = su40Var;
        this.d = lz40Var;
        this.e = q050Var;
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        wl60 wl60Var = this.e;
        lz40 lz40Var = this.d;
        wl60 wl60Var2 = this.c;
        wl60 wl60Var3 = this.b;
        switch (b) {
            case 0:
                return new i450(new ey40((Context) wl60Var3.g(), ((su40) wl60Var2).a(), lz40Var.a(), ((q050) wl60Var).a(), (byte) 0), qp40.g);
            default:
                return new i450(new ey40((Context) wl60Var3.g(), ((su40) wl60Var2).a(), lz40Var.a(), ((q050) wl60Var).a(), (byte) 1), qp40.g);
        }
    }

    public hy40(rl60 rl60Var, su40 su40Var, lz40 lz40Var, q050 q050Var) {
        this.b = rl60Var;
        this.c = su40Var;
        this.d = lz40Var;
        this.e = q050Var;
    }
}
