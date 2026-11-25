package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ht40 implements y070 {
    public final pt40 b;
    public final y070 c;

    public ht40(pt40 pt40Var, y070 y070Var) {
        this.b = pt40Var;
        this.c = y070Var;
    }

    @Override // defpackage.y070
    public final void E1(int i) {
        y070 y070Var = this.c;
        if (y070Var != null) {
            y070Var.E1(i);
        }
        st40 st40Var = this.b.b;
        shj.b0((cb40) st40Var.M.d, st40Var.K, "aeh2");
        HashMap map = new HashMap(1);
        map.put("version", st40Var.f.b);
        st40Var.c("onhide", map);
    }

    @Override // defpackage.y070
    public final void g0() {
        y070 y070Var = this.c;
        if (y070Var != null) {
            y070Var.g0();
        }
    }

    @Override // defpackage.y070
    public final void i1() {
        y070 y070Var = this.c;
        if (y070Var != null) {
            y070Var.i1();
        }
        this.b.k0();
    }

    @Override // defpackage.y070
    public final void l0() {
        y070 y070Var = this.c;
        if (y070Var != null) {
            y070Var.l0();
        }
    }

    @Override // defpackage.y070
    public final void C2() {
    }

    @Override // defpackage.y070
    public final void U2() {
    }
}
