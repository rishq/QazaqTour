package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f9o extends oao {
    public static final f9o d = new f9o(0, 2, 1);

    @Override // defpackage.oao
    public final void a(m13 m13Var, dr1 dr1Var, ekw ekwVar, i60 i60Var, pao paoVar) {
        rce rceVar = (rce) m13Var.d(0);
        Object objD = m13Var.d(1);
        if (objD instanceof uxs) {
            uxs uxsVar = (uxs) objD;
            ((cil) i60Var.g).c(uxsVar);
            ((ohl) i60Var.f).a(uxsVar);
        }
        if (ekwVar.n != 0) {
            wk5.a("Can only append a slot if not current inserting");
        }
        int i = ekwVar.i;
        int i2 = ekwVar.j;
        int iC = ekwVar.c(rceVar);
        int iF = ekwVar.f(ekwVar.u(iC + 1), ekwVar.b);
        ekwVar.i = iF;
        ekwVar.j = iF;
        ekwVar.B(1, iC);
        if (i >= iF) {
            i++;
            i2++;
        }
        ekwVar.c[iF] = objD;
        ekwVar.i = i;
        ekwVar.j = i2;
    }
}
