package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ts30 implements cs30 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public es30 f;
    public xs30 g;

    public ts30(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // defpackage.cs30
    public final List k() {
        m160 m160Var = o160.c;
        return g260.f;
    }

    @Override // defpackage.cs30
    public final int l(ds30 ds30Var, s5d s5dVar) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            ea20.q();
            return 0;
        }
        xs30 xs30Var = this.g;
        xs30Var.getClass();
        int iD = xs30Var.d(ds30Var, 1024, true);
        if (iD != -1) {
            this.d += iD;
            return 0;
        }
        this.e = (byte) 2;
        this.g.c(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // defpackage.cs30
    public final void m(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = (byte) 1;
            this.d = 0;
        }
    }

    @Override // defpackage.cs30
    public final boolean n(ds30 ds30Var) {
        int i = this.b;
        int i2 = this.a;
        i150.f((i2 == -1 || i == -1) ? false : true);
        rd50 rd50Var = new rd50(i);
        ((tr30) ds30Var).B(rd50Var.a, 0, i, false);
        return rd50Var.x() == i2;
    }

    @Override // defpackage.cs30
    public final void o(es30 es30Var) {
        this.f = es30Var;
        xs30 xs30VarV = es30Var.v(1024, 4);
        this.g = xs30VarV;
        r570 r570Var = new r570();
        String str = this.c;
        r570Var.a(str);
        r570Var.c(str);
        xs30VarV.f(new r670(r570Var));
        this.f.u();
        this.f.w(new us30());
        this.e = (byte) 1;
    }
}
