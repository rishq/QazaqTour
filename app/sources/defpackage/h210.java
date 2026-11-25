package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h210 {
    public final fgr a;

    public h210(fgr fgrVar) {
        fgrVar.getClass();
        this.a = fgrVar;
    }

    public final y110 a(xz6 xz6Var, double d, List list, k03 k03Var, boolean z) {
        double d2 = xz6Var.c;
        String str = xz6Var.b;
        double d3 = d2 - d;
        m17 m17VarE = o2o.E(xz6Var.d, list);
        cpy cpyVarA = this.a.a(new n3l(d3), z || str == null, cgr.a);
        apy apyVar = str != null ? new apy(str) : null;
        new n3l(d3);
        return new y110(m17VarE, cpyVarA, apyVar, d3 <= 15.0d, k03Var);
    }
}
