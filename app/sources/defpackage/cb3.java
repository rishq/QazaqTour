package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cb3 implements e2o, yd20 {
    public int b;
    public int c;
    public Object d;

    public cb3(int i, int i2, ux9 ux9Var) {
        this.b = i;
        this.c = i2;
        this.d = new q3y(new icd(i, i2, ux9Var));
    }

    public db3 a() {
        db3 db3Var = new db3();
        db3Var.a = this.b;
        db3Var.b = this.c;
        db3Var.c = (String) this.d;
        return db3Var;
    }

    @Override // defpackage.e2o
    public int d(int i) {
        int iD = ((e2o) this.d).d(i);
        if (i >= 0 && i <= this.c) {
            vb20.c(iD, this.b, i);
        }
        return iD;
    }

    @Override // defpackage.e2o
    public int e(int i) {
        int iE = ((e2o) this.d).e(i);
        if (i >= 0 && i <= this.b) {
            vb20.b(iE, this.c, i);
        }
        return iE;
    }

    @Override // defpackage.yd20
    public int j() {
        return this.c;
    }

    @Override // defpackage.yd20
    public int k() {
        return this.b;
    }

    @Override // defpackage.wd20
    public af1 o(long j, af1 af1Var, af1 af1Var2, af1 af1Var3) {
        return ((q3y) this.d).o(j, af1Var, af1Var2, af1Var3);
    }

    @Override // defpackage.wd20
    public af1 u(long j, af1 af1Var, af1 af1Var2, af1 af1Var3) {
        return ((q3y) this.d).u(j, af1Var, af1Var2, af1Var3);
    }

    public cb3() {
        this.d = new cb3[256];
        this.b = 0;
        this.c = 0;
    }

    public cb3(e2o e2oVar, int i, int i2) {
        this.d = e2oVar;
        this.b = i;
        this.c = i2;
    }
}
