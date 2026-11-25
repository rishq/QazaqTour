package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bta extends fn4 {
    /* JADX WARN: Illegal instructions before constructor call */
    public bta(ckl cklVar) {
        oua ouaVar = oua.a;
        uta utaVar = oua.b;
        i6l i6lVar = i6l.OPEN;
        ln4 ln4Var = ln4.CLASS;
        List list = y9a.b;
        super(utaVar, cklVar, i6lVar, ln4Var, list, fcj.e);
        zm4 zm4Var = new zm4(this, null, ofj.d, true, ew3.DECLARATION, ysw.P0);
        zm4Var.E0(list, a79.e);
        gua guaVar = gua.SCOPE_FOR_ERROR_CLASS;
        String str = zm4Var.getName().b;
        str.getClass();
        fua fuaVarB = oua.b(guaVar, str, "");
        mua muaVar = mua.ERROR_CLASS;
        zm4Var.i = new jua(oua.d(muaVar, new String[0]), fuaVarB, muaVar, list, false, new String[0]);
        r0(fuaVarB, luv.b(zm4Var), zm4Var);
    }

    @Override // defpackage.x9l
    public final kuk a0(i410 i410Var, bnh bnhVar) {
        gua guaVar = gua.SCOPE_FOR_ERROR_CLASS;
        String str = getName().b;
        str.getClass();
        return oua.b(guaVar, str, i410Var.toString());
    }

    @Override // defpackage.l1, defpackage.tnx
    public final gh8 e(m410 m410Var) {
        m410Var.getClass();
        return this;
    }

    @Override // defpackage.l1
    /* JADX INFO: renamed from: q0 */
    public final x9l e(m410 m410Var) {
        m410Var.getClass();
        return this;
    }

    @Override // defpackage.fn4
    public final String toString() {
        String strB = getName().b();
        strB.getClass();
        return strB;
    }
}
