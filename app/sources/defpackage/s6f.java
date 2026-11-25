package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class s6f implements hhm, eum {
    public final e6x b;
    public final e6x c;
    public final ycd d;

    public s6f(iib iibVar, zt9 zt9Var, s0o s0oVar) {
        s0oVar.getClass();
        e6x e6xVarO = al6.O(Boolean.FALSE);
        this.b = e6xVarO;
        e6x e6xVarO2 = al6.O(Boolean.TRUE);
        this.c = e6xVarO2;
        this.d = j740.v(ut3.e0(new ubk(iibVar.b.g(ynl.h), (byte) 4), zt9Var.u(), j740.v(s0oVar.b(0L)), e6xVarO, e6xVarO2, new r6f(null, (byte) 0)));
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        fhmVar.getClass();
        if (fhmVar instanceof qkm) {
            this.b.m(null, Boolean.valueOf(((qkm) fhmVar).b instanceof tkm));
        } else if (fhmVar instanceof hbm) {
            Double d = ((hbm) fhmVar).c;
            boolean z = true;
            if (d != null && d.doubleValue() > 1.0d) {
                z = false;
            }
            this.c.m(null, Boolean.valueOf(z));
        }
    }

    @Override // defpackage.eum
    public final bum a(bum bumVar, Object obj) {
        return bum.a(bumVar, null, null, null, ((Boolean) obj).booleanValue(), null, 23);
    }

    @Override // defpackage.eum
    public final ycd b() {
        return this.d;
    }
}
