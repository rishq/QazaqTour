package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yh50 extends xh50 {
    public final av40 a;
    public final m050 b;
    public final b350 c;
    public final ci50 d;
    public final rg50 e;

    public yh50(av40 av40Var, m050 m050Var, b350 b350Var, ci50 ci50Var, rg50 rg50Var) {
        this.a = av40Var;
        this.b = m050Var;
        this.c = b350Var;
        this.d = ci50Var;
        this.e = rg50Var;
    }

    @Override // defpackage.xh50
    public final qr50 c(dq50 dq50Var, Bundle bundle, fp50 fp50Var, zp50 zp50Var) {
        m050 m050Var = this.b;
        m050Var.b = dq50Var;
        m050Var.c = bundle;
        m050Var.e = new mxt(zp50Var, fp50Var, this.d);
        if (((Boolean) qb40.d.c.a(xa40.z3)).booleanValue()) {
            m050Var.f = this.e;
        }
        av40 av40Var = this.a.b;
        m050 m050Var2 = new m050(m050Var);
        b350 b350Var = this.c;
        av50.c(b350.class, b350Var);
        nz40 nz40VarG = new dv40(av40Var, new kdw((byte) 23), b350Var, m050Var2, new gfz((byte) 22), null, null).g();
        return nz40VarG.a(nz40VarG.b());
    }
}
