package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ka0 implements hhm, uo6 {
    public final w17 b;
    public final yif c;
    public final io6 d;
    public final e6x e;
    public final g1s f;
    public final e6x g;

    public ka0(w17 w17Var, yif yifVar, io6 io6Var) {
        yifVar.getClass();
        io6Var.getClass();
        this.b = w17Var;
        this.c = yifVar;
        this.d = io6Var;
        e6x e6xVarO = al6.O(la0.j);
        this.e = e6xVarO;
        this.f = oo3.s(e6xVarO);
        this.g = al6.O(Boolean.FALSE);
    }

    @Override // defpackage.hhm
    public final void R(fhm fhmVar) {
        Object value;
        jaa jaaVar;
        Object value2;
        la0 la0Var;
        Object value3;
        Object value4;
        la0 la0Var2;
        Object value5;
        e6x e6xVar;
        Object value6;
        fhmVar.getClass();
        if (fhmVar instanceof ea0) {
            do {
                e6xVar = this.g;
                value6 = e6xVar.getValue();
                ((Boolean) value6).getClass();
            } while (!e6xVar.k(value6, Boolean.valueOf(((ea0) fhmVar).b)));
            return;
        }
        boolean zEquals = fhmVar.equals(da0.b);
        e6x e6xVar2 = this.e;
        if (zEquals) {
            do {
                value5 = e6xVar2.getValue();
            } while (!e6xVar2.k(value5, la0.a((la0) value5, false, false, false, true, null, null, 55)));
            return;
        }
        if (fhmVar.equals(ca0.b)) {
            do {
                value4 = e6xVar2.getValue();
                la0Var2 = (la0) value4;
            } while (!e6xVar2.k(value4, la0.a(la0Var2, false, false, false, false, null, la0Var2.e, 23)));
        } else if (fhmVar instanceof fa0) {
            do {
                value3 = e6xVar2.getValue();
            } while (!e6xVar2.k(value3, la0.a((la0) value3, false, false, false, false, null, ((fa0) fhmVar).b, 31)));
        } else if (fhmVar.equals(aa0.b)) {
            do {
                value2 = e6xVar2.getValue();
                la0Var = (la0) value2;
            } while (!e6xVar2.k(value2, la0.a(la0Var, false, false, false, false, la0Var.f, null, 39)));
        } else if (fhmVar.equals(ba0.b)) {
            do {
                value = e6xVar2.getValue();
                jaaVar = jaa.b;
            } while (!e6xVar2.k(value, la0.a((la0) value, false, false, false, false, jaaVar, jaaVar, 15)));
        }
    }

    @Override // defpackage.uo6
    public final void d4(mr4 mr4Var) {
        ln1.f0(mr4Var, this.d, null, new l0(this, null, (byte) 9), 2);
    }
}
