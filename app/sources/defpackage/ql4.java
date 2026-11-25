package defpackage;

import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ql4 {
    public final bx2 a;
    public final jbz b;
    public final int c;
    public final int d;
    public final long e;
    public final boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public long m;
    public long[] n;
    public int[] o;

    public ql4(int i, bx2 bx2Var, jbz jbzVar, boolean z) {
        int i2 = bx2Var.d;
        this.a = bx2Var;
        this.f = z;
        int iA = bx2Var.a();
        boolean z2 = true;
        if (iA != 1 && iA != 2) {
            z2 = false;
        }
        ln1.w(z2);
        int i3 = (((i % 10) + 48) << 8) | ((i / 10) + 48);
        this.c = (iA == 2 ? 1667497984 : 1651965952) | i3;
        long j = ((long) bx2Var.b) * 1000000;
        long j2 = bx2Var.c;
        String str = va20.a;
        this.e = va20.X(i2, j, j2, RoundingMode.DOWN);
        this.b = jbzVar;
        this.d = iA == 2 ? i3 | 1650720768 : -1;
        this.m = -1L;
        this.n = new long[512];
        this.o = new int[512];
        this.g = i2;
    }

    public final xav a(int i) {
        return new xav((this.e / ((long) this.g)) * ((long) this.o[i]), this.n[i]);
    }

    public final uav b(long j) {
        if (this.l == 0) {
            xav xavVar = new xav(0L, this.m);
            return new uav(xavVar, xavVar);
        }
        int i = (int) (j / (this.e / ((long) this.g)));
        int iE = va20.e(this.o, i, true, true);
        if (this.o[iE] == i) {
            xav xavVarA = a(iE);
            return new uav(xavVarA, xavVarA);
        }
        xav xavVarA2 = a(iE);
        int i2 = iE + 1;
        return i2 < this.n.length ? new uav(xavVarA2, a(i2)) : new uav(xavVarA2, xavVarA2);
    }
}
