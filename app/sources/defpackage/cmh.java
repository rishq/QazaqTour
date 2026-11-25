package defpackage;

import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cmh extends hos {
    public final plh b;
    public final rkh c;
    public final int d;
    public final ufh e;
    public final String f;
    public final xvh g;

    public cmh(plh plhVar, rkh rkhVar, int i, ufh ufhVar, a410 a410Var) {
        rkhVar.getClass();
        ufhVar.getClass();
        a410Var.getClass();
        this.b = plhVar;
        this.c = rkhVar;
        this.d = i;
        this.e = ufhVar;
        String str = rkhVar.b;
        this.f = c.t(str, "<", false) ? null : str;
        this.g = myh.a(f2i.PUBLICATION, new y5h((Object) this, (Object) a410Var, (byte) 7));
    }

    @Override // defpackage.vfh
    public final boolean D() {
        return this.c.d != null;
    }

    @Override // defpackage.vfh
    public final boolean G() {
        plh plhVar = this.b;
        if ((plhVar instanceof omh) || (plhVar.B() instanceof tfh) || fos.I(plhVar)) {
            dgh[] dghVarArr = nb2.a;
            rkh rkhVar = this.c;
            rkhVar.getClass();
            return nb2.E.p(rkhVar, nb2.a[56]);
        }
        StringBuilder sb = new StringBuilder("Only constructors and top-level callables are supported for now: ");
        sb.append(plhVar.B());
        ktg.m(sb, plhVar.getName(), this.f);
        return false;
    }

    @Override // defpackage.vfh
    public final ufh b() {
        return this.e;
    }

    @Override // defpackage.hos
    public final dos d() {
        return this.b;
    }

    @Override // defpackage.vfh
    public final int getIndex() {
        return this.d;
    }

    @Override // defpackage.vfh
    public final String getName() {
        return this.f;
    }

    @Override // defpackage.vfh
    public final fgh getType() {
        return (fgh) this.g.getValue();
    }

    @Override // defpackage.hos
    public final boolean n() {
        dgh[] dghVarArr = nb2.a;
        rkh rkhVar = this.c;
        rkhVar.getClass();
        return nb2.E.p(rkhVar, nb2.a[56]);
    }
}
