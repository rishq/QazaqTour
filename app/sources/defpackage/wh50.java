package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wh50 extends xh50 {
    public final /* synthetic */ byte a = 0;
    public final av40 b;
    public final m050 c;
    public final b350 d;
    public final ci50 e;
    public final rg50 f;
    public final Object g;

    public wh50(av40 av40Var, m050 m050Var, b350 b350Var, aq50 aq50Var, ci50 ci50Var, rg50 rg50Var) {
        this.b = av40Var;
        this.c = m050Var;
        this.d = b350Var;
        this.g = aq50Var;
        this.e = ci50Var;
        this.f = rg50Var;
    }

    @Override // defpackage.xh50
    public final qr50 c(dq50 dq50Var, Bundle bundle, fp50 fp50Var, zp50 zp50Var) {
        aq50 aq50Var;
        byte b = this.a;
        av40 av40Var = this.b;
        rg50 rg50Var = this.f;
        Object obj = this.g;
        ci50 ci50Var = this.e;
        m050 m050Var = this.c;
        switch (b) {
            case 0:
                m050Var.b = dq50Var;
                m050Var.c = bundle;
                m050Var.e = new mxt(zp50Var, fp50Var, ci50Var);
                if (((Boolean) qb40.d.c.a(xa40.z3)).booleanValue()) {
                    m050Var.f = rg50Var;
                }
                av40 av40Var2 = av40Var.b;
                m050 m050Var2 = new m050(m050Var);
                i550 i550Var = (i550) obj;
                gfz gfzVar = new gfz((Object) null, (byte) 14);
                b350 b350Var = this.d;
                av50.c(b350.class, b350Var);
                av50.c(i550.class, i550Var);
                nz40 nz40Var = (nz40) new vu40(av40Var2, gfzVar, i550Var, new kdw((byte) 23), b350Var, m050Var2, new gfz((byte) 22), null, null).B.g();
                return nz40Var.a(nz40Var.b());
            case 1:
                m050Var.b = dq50Var;
                m050Var.c = bundle;
                m050Var.e = new mxt(zp50Var, fp50Var, ci50Var);
                if (((Boolean) qb40.d.c.a(xa40.z3)).booleanValue()) {
                    m050Var.f = rg50Var;
                }
                av40 av40Var3 = av40Var.b;
                m050 m050Var3 = new m050(m050Var);
                xi50 xi50Var = (xi50) obj;
                b350 b350Var2 = this.d;
                av50.c(b350.class, b350Var2);
                av50.c(xi50.class, xi50Var);
                nz40 nz40Var2 = (nz40) new iv40(av40Var3, new kdw((byte) 23), b350Var2, m050Var3, new gfz((byte) 22), xi50Var, null, null).F.g();
                return nz40Var2.a(nz40Var2.b());
            default:
                m050Var.b = dq50Var;
                m050Var.c = bundle;
                m050Var.e = new mxt(zp50Var, fp50Var, ci50Var);
                qa40 qa40Var = xa40.y3;
                qb40 qb40Var = qb40.d;
                if (((Boolean) qb40Var.c.a(qa40Var)).booleanValue() && (aq50Var = (aq50) obj) != null) {
                    m050Var.d = aq50Var;
                }
                if (((Boolean) qb40Var.c.a(xa40.z3)).booleanValue()) {
                    m050Var.f = rg50Var;
                }
                av40 av40Var4 = av40Var.b;
                m050 m050Var4 = new m050(m050Var);
                b350 b350Var3 = this.d;
                av50.c(b350.class, b350Var3);
                nz40 nz40VarG = new mv40(av40Var4, new kdw((byte) 23), b350Var3, m050Var4, new gfz((byte) 22), null, null).g();
                return nz40VarG.a(nz40VarG.b());
        }
    }

    public wh50(av40 av40Var, m050 m050Var, xi50 xi50Var, b350 b350Var, ci50 ci50Var, rg50 rg50Var) {
        this.b = av40Var;
        this.c = m050Var;
        this.g = xi50Var;
        this.d = b350Var;
        this.e = ci50Var;
        this.f = rg50Var;
    }

    public wh50(av40 av40Var, i550 i550Var, m050 m050Var, b350 b350Var, ci50 ci50Var, rg50 rg50Var) {
        this.b = av40Var;
        this.g = i550Var;
        this.c = m050Var;
        this.d = b350Var;
        this.e = ci50Var;
        this.f = rg50Var;
    }
}
