package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class tgh {
    public final int a;
    public final int b;
    public final kd20 c;
    public final kd20 d;
    public final imk e;
    public final imk f;
    public final imk g;
    public final imk h;
    public final kd20 i;
    public final imk j;
    public final imk k;
    public final imk l;
    public imk m;
    public final imk n;
    public final imk o;
    public final imk p;
    public final imk q;
    public final imk r;
    public final imk s;
    public final imk t;

    public tgh(int i, int i2) {
        this.a = i;
        this.b = i2;
        this.c = new kd20(i);
        this.d = new kd20(i);
        this.e = fv5.k(i, i);
        this.f = fv5.k(i, i);
        this.g = fv5.c(i);
        this.h = fv5.c(i);
        this.i = new kd20(i2);
        this.j = fv5.k(i2, i);
        this.k = fv5.c(i2);
        this.l = fv5.k(i2, i2);
        this.m = fv5.k(i2, i2);
        this.n = fv5.k(i, i2);
        this.o = fv5.k(i, Math.max(1, 0));
        this.p = fv5.k(i, i);
        this.q = fv5.k(i, i2);
        new kd20(i);
        this.r = fv5.k(i, i);
        this.s = fv5.k(i, i);
        this.t = fv5.c(i);
        new kd20(i2);
        fv5.k(i2, i2);
        if (i < 1) {
            k530.l("KalmanFilter.init: Invalid state dimensions: must be 1 or greater");
            throw null;
        }
        if (i2 >= 1) {
            return;
        }
        k530.l("KalmanFilter.init: Invalid measurement dimensions: must be 1 or greater");
        throw null;
    }

    public final void a() {
        imk imkVar = this.g;
        kd20 kd20Var = this.d;
        kd20 kd20Var2 = this.c;
        khg.h0(imkVar, kd20Var, null, kd20Var2, 92);
        imk imkVar2 = this.f;
        imk imkVar3 = this.p;
        khg.h0(imkVar, imkVar2, null, imkVar3, 92);
        dr00 dr00Var = dr00.GEMM_2_T;
        imk imkVar4 = this.h;
        imk imkVar5 = this.e;
        khg.i0(imkVar3, imkVar, imkVar4, imkVar5, dr00Var, 16);
        imkVar5.a(imkVar2);
        kd20Var2.a(kd20Var);
    }

    public final void b(id20 id20Var) {
        imk imkVar = this.j;
        kd20 kd20Var = this.c;
        kd20 kd20Var2 = this.i;
        khg.h0(imkVar, kd20Var, id20Var, kd20Var2, 80);
        dr00 dr00Var = dr00.GEMM_2_T;
        imk imkVar2 = this.e;
        imk imkVar3 = this.q;
        khg.i0(imkVar2, imkVar, null, imkVar3, dr00Var, 28);
        imk imkVar4 = this.k;
        imk imkVar5 = this.l;
        khg.h0(imkVar, imkVar3, imkVar4, imkVar5, 84);
        imk imkVarE = cd2.E(imkVar5);
        this.m = imkVarE;
        imk imkVar6 = this.n;
        khg.h0(imkVar3, imkVarE, null, imkVar6, 92);
        khg.h0(imkVar6, kd20Var2, kd20Var, this.d, 84);
        imk imkVar7 = this.t;
        imk imkVar8 = this.r;
        khg.h0(imkVar6, imkVar, imkVar7, imkVar8, 80);
        imk imkVar9 = this.s;
        khg.h0(imkVar8, imkVar2, null, imkVar9, 92);
        khg.h0(imkVar6, imkVar4, null, imkVar3, 92);
        imk imkVar10 = this.p;
        khg.i0(imkVar3, imkVar6, null, imkVar10, dr00Var, 28);
        khg.i0(imkVar9, imkVar8, imkVar10, this.f, dr00Var, 20);
    }
}
