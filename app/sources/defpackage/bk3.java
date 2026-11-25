package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bk3 implements yj3, bw30 {
    public final int b;
    public final int c;
    public int d;
    public short e;
    public final Object f;

    public bk3(ok50 ok50Var) {
        rd50 rd50Var = ok50Var.d;
        this.f = rd50Var;
        rd50Var.j(12);
        this.c = rd50Var.w() & 255;
        this.b = rd50Var.w();
    }

    @Override // defpackage.bw30
    public int b() {
        return -1;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [int, short] */
    @Override // defpackage.yj3
    public int e() {
        lop lopVar = (lop) this.f;
        int i = this.c;
        if (i == 8) {
            return lopVar.z();
        }
        if (i == 16) {
            return lopVar.G();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? Z = lopVar.z();
        this.e = Z;
        return (Z & 240) >> 4;
    }

    @Override // defpackage.bw30
    public int g() {
        return this.b;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [int, short] */
    @Override // defpackage.bw30
    public int i() {
        rd50 rd50Var = (rd50) this.f;
        int i = this.c;
        if (i == 8) {
            return rd50Var.t();
        }
        if (i == 16) {
            return rd50Var.x();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        ?? T = rd50Var.t();
        this.e = T;
        return (T & 240) >> 4;
    }

    @Override // defpackage.yj3
    public int n() {
        return -1;
    }

    @Override // defpackage.yj3
    public int o() {
        return this.b;
    }

    public bk3(ncl nclVar) {
        lop lopVar = nclVar.d;
        this.f = lopVar;
        lopVar.M(12);
        this.c = lopVar.D() & 255;
        this.b = lopVar.D();
    }
}
