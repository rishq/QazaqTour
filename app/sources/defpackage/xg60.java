package defpackage;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class xg60 extends bh60 {
    public final byte[] d;

    public xg60(byte[] bArr) {
        bArr.getClass();
        this.d = bArr;
    }

    public int C() {
        return 0;
    }

    public final boolean D(xg60 xg60Var, int i, int i2) {
        if (i2 > xg60Var.n()) {
            vf30.d(i2, n());
            return false;
        }
        if (i + i2 > xg60Var.n()) {
            k530.b(xg60Var.n(), d6e.s(i, i2, "Ran off end of other: ", ", ", ", "));
            return false;
        }
        byte[] bArr = xg60Var.d;
        int iC = C() + i2;
        int iC2 = C();
        int iC3 = xg60Var.C() + i;
        while (iC2 < iC) {
            if (this.d[iC2] != bArr[iC3]) {
                return false;
            }
            iC2++;
            iC3++;
        }
        return true;
    }

    @Override // defpackage.bh60
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof bh60) && n() == ((bh60) obj).n()) {
            if (n() == 0) {
                return true;
            }
            if (!(obj instanceof xg60)) {
                return obj.equals(this);
            }
            xg60 xg60Var = (xg60) obj;
            int i = this.b;
            int i2 = xg60Var.b;
            if (i == 0 || i2 == 0 || i == i2) {
                return D(xg60Var, 0, n());
            }
        }
        return false;
    }

    @Override // defpackage.bh60
    public byte f(int i) {
        return this.d[i];
    }

    @Override // defpackage.bh60
    public byte k(int i) {
        return this.d[i];
    }

    @Override // defpackage.bh60
    public int n() {
        return this.d.length;
    }

    @Override // defpackage.bh60
    public void p(int i, int i2, int i3, byte[] bArr) {
        System.arraycopy(this.d, i, bArr, i2, i3);
    }

    @Override // defpackage.bh60
    public final int s(int i, int i2, int i3) {
        int iC = C() + i2;
        Charset charset = ai60.a;
        for (int i4 = iC; i4 < iC + i3; i4++) {
            i = (i * 31) + this.d[i4];
        }
        return i;
    }

    @Override // defpackage.bh60
    public final bh60 t(int i, int i2) {
        int iX = bh60.x(i, i2, n());
        if (iX == 0) {
            return bh60.c;
        }
        return new wg60(this.d, C() + i, iX);
    }

    @Override // defpackage.bh60
    public final zq3 u() {
        return zq3.g(this.d, C(), n());
    }

    @Override // defpackage.bh60
    public final void v(hh60 hh60Var) {
        hh60Var.h(this.d, C(), n());
    }
}
