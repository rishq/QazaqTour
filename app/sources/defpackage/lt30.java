package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lt30 {
    public final kt30 a;
    public final xs30 b;
    public final int c;
    public final int d;
    public final long e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public long l;
    public long[] m;
    public int[] n;

    public lt30(int i, kt30 kt30Var, xs30 xs30Var) {
        int i2 = kt30Var.d;
        this.a = kt30Var;
        int iA = kt30Var.a();
        boolean z = true;
        if (iA != 1) {
            if (iA == 2) {
                iA = 2;
            } else {
                z = false;
            }
        }
        i150.d(z);
        int i3 = ((i / 10) + 48) | (((i % 10) + 48) << 8);
        this.c = (iA == 2 ? 1667497984 : 1651965952) | i3;
        this.e = vi50.v(i2, ((long) kt30Var.b) * 1000000, kt30Var.c, RoundingMode.DOWN);
        this.b = xs30Var;
        this.d = iA == 2 ? 1650720768 | i3 : -1;
        this.l = -1L;
        this.m = new long[512];
        this.n = new int[512];
        this.f = i2;
    }

    public final qs30 a(long j) {
        if (this.k == 0) {
            ss30 ss30Var = new ss30(0L, this.l);
            return new qs30(ss30Var, ss30Var);
        }
        int i = (int) (j / (this.e / ((long) this.f)));
        int iJ = vi50.j(this.n, i, true, true);
        if (this.n[iJ] == i) {
            ss30 ss30VarB = b(iJ);
            return new qs30(ss30VarB, ss30VarB);
        }
        ss30 ss30VarB2 = b(iJ);
        int i2 = iJ + 1;
        return i2 < this.m.length ? new qs30(ss30VarB2, b(i2)) : new qs30(ss30VarB2, ss30VarB2);
    }

    public final ss30 b(int i) {
        return new ss30((this.e / ((long) this.f)) * ((long) this.n[i]), this.m[i]);
    }
}
