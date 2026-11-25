package defpackage;

import android.os.Bundle;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zh50 extends xh50 {
    public final av40 a;
    public final m050 b;
    public final xi50 c;
    public final b350 d;
    public final i550 e;
    public final c250 f;
    public final ViewGroup g;
    public final u250 h;
    public final ci50 i;
    public final rg50 j;

    public zh50(av40 av40Var, m050 m050Var, xi50 xi50Var, b350 b350Var, i550 i550Var, c250 c250Var, ViewGroup viewGroup, u250 u250Var, ci50 ci50Var, rg50 rg50Var) {
        this.a = av40Var;
        this.b = m050Var;
        this.c = xi50Var;
        this.d = b350Var;
        this.e = i550Var;
        this.f = c250Var;
        this.g = viewGroup;
        this.h = u250Var;
        this.i = ci50Var;
        this.j = rg50Var;
    }

    @Override // defpackage.xh50
    public final qr50 c(dq50 dq50Var, Bundle bundle, fp50 fp50Var, zp50 zp50Var) {
        m050 m050Var = this.b;
        m050Var.b = dq50Var;
        m050Var.c = bundle;
        m050Var.e = new mxt(zp50Var, fp50Var, this.i);
        if (((Boolean) qb40.d.c.a(xa40.z3)).booleanValue()) {
            m050Var.f = this.j;
        }
        av40 av40Var = this.a.b;
        m050 m050Var2 = new m050(m050Var);
        ne20 ne20Var = new ne20(this.f, this.h, (byte) 14);
        gfz gfzVar = new gfz(this.g, (byte) 14);
        b350 b350Var = this.d;
        av50.c(b350.class, b350Var);
        xi50 xi50Var = this.c;
        av50.c(xi50.class, xi50Var);
        gfz gfzVar2 = new gfz((byte) 22);
        i550 i550Var = this.e;
        av50.c(i550.class, i550Var);
        nz40 nz40Var = (nz40) new fv40(av40Var, gfzVar, i550Var, new kdw((byte) 23), b350Var, m050Var2, gfzVar2, xi50Var, ne20Var, null, null).N.g();
        return nz40Var.a(nz40Var.b());
    }
}
