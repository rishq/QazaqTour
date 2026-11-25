package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class kdv extends cs3 {
    public final transient byte[][] f;
    public final transient int[] g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kdv(byte[][] bArr, int[] iArr) {
        super(cs3.e.b);
        bArr.getClass();
        this.f = bArr;
        this.g = iArr;
    }

    private final Object writeReplace() {
        return t();
    }

    @Override // defpackage.cs3
    public final String a() {
        throw null;
    }

    @Override // defpackage.cs3
    public final cs3 c(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str);
        byte[][] bArr = this.f;
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.g;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            messageDigest.update(bArr[i], i3, i4 - i2);
            i++;
            i2 = i4;
        }
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return new cs3(bArrDigest);
    }

    @Override // defpackage.cs3
    public final int d() {
        return this.g[this.f.length - 1];
    }

    @Override // defpackage.cs3
    public final String e() {
        return t().e();
    }

    @Override // defpackage.cs3
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof cs3) {
            cs3 cs3Var = (cs3) obj;
            if (cs3Var.d() == d() && m(0, cs3Var, d())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.cs3
    public final int f(int i, byte[] bArr) {
        bArr.getClass();
        return t().f(i, bArr);
    }

    @Override // defpackage.cs3
    public final byte[] h() {
        return q();
    }

    @Override // defpackage.cs3
    public final int hashCode() {
        int i = this.c;
        if (i != 0) {
            return i;
        }
        byte[][] bArr = this.f;
        int length = bArr.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            int[] iArr = this.g;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            byte[] bArr2 = bArr[i2];
            int i7 = (i6 - i4) + i5;
            while (i5 < i7) {
                i3 = (i3 * 31) + bArr2[i5];
                i5++;
            }
            i2++;
            i4 = i6;
        }
        this.c = i3;
        return i3;
    }

    @Override // defpackage.cs3
    public final byte i(int i) {
        byte[][] bArr = this.f;
        int length = bArr.length - 1;
        int[] iArr = this.g;
        o41.h(iArr[length], i, 1L);
        int iE = oie.E(this, i);
        return bArr[iE][(i - (iE == 0 ? 0 : iArr[iE - 1])) + iArr[bArr.length + iE]];
    }

    @Override // defpackage.cs3
    public final int j(byte[] bArr) {
        bArr.getClass();
        return t().j(bArr);
    }

    @Override // defpackage.cs3
    public final boolean l(int i, int i2, int i3, byte[] bArr) {
        bArr.getClass();
        if (i >= 0 && i <= d() - i3 && i2 >= 0 && i2 <= bArr.length - i3) {
            int i4 = i3 + i;
            int iE = oie.E(this, i);
            while (i < i4) {
                int[] iArr = this.g;
                int i5 = iE == 0 ? 0 : iArr[iE - 1];
                int i6 = iArr[iE] - i5;
                byte[][] bArr2 = this.f;
                int i7 = iArr[bArr2.length + iE];
                int iMin = Math.min(i4, i6 + i5) - i;
                if (o41.e(bArr2[iE], (i - i5) + i7, i2, iMin, bArr)) {
                    i2 += iMin;
                    i += iMin;
                    iE++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.cs3
    public final boolean m(int i, cs3 cs3Var, int i2) {
        cs3Var.getClass();
        if (i >= 0 && i <= d() - i2) {
            int i3 = i2 + i;
            int iE = oie.E(this, i);
            int i4 = 0;
            while (i < i3) {
                int[] iArr = this.g;
                int i5 = iE == 0 ? 0 : iArr[iE - 1];
                int i6 = iArr[iE] - i5;
                byte[][] bArr = this.f;
                int i7 = iArr[bArr.length + iE];
                int iMin = Math.min(i3, i6 + i5) - i;
                if (cs3Var.l(i4, (i - i5) + i7, iMin, bArr[iE])) {
                    i4 += iMin;
                    i += iMin;
                    iE++;
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.cs3
    public final cs3 n(int i, int i2) {
        if (i2 == -1234567890) {
            i2 = d();
        }
        if (i < 0) {
            wg3.l(d6e.h(i, "beginIndex=", " < 0"));
            return null;
        }
        if (i2 > d()) {
            StringBuilder sbO = fbu.o(i2, "endIndex=", " > length(");
            sbO.append(d());
            sbO.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
            throw new IllegalArgumentException(sbO.toString().toString());
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            wg3.l(d6e.l("endIndex=", i2, i, " < beginIndex="));
            return null;
        }
        if (i == 0 && i2 == d()) {
            return this;
        }
        if (i == i2) {
            return cs3.e;
        }
        int iE = oie.E(this, i);
        int iE2 = oie.E(this, i2 - 1);
        byte[][] bArr = this.f;
        byte[][] bArr2 = (byte[][]) t52.k(iE, iE2 + 1, bArr);
        int[] iArr = new int[bArr2.length * 2];
        int[] iArr2 = this.g;
        if (iE <= iE2) {
            int i4 = iE;
            int i5 = 0;
            while (true) {
                iArr[i5] = Math.min(iArr2[i4] - i, i3);
                int i6 = i5 + 1;
                iArr[i5 + bArr2.length] = iArr2[bArr.length + i4];
                if (i4 == iE2) {
                    break;
                }
                i4++;
                i5 = i6;
            }
        }
        int i7 = iE != 0 ? iArr2[iE - 1] : 0;
        int length = bArr2.length;
        iArr[length] = (i - i7) + iArr[length];
        return new kdv(bArr2, iArr);
    }

    @Override // defpackage.cs3
    public final cs3 p() {
        return t().p();
    }

    @Override // defpackage.cs3
    public final byte[] q() {
        byte[] bArr = new byte[d()];
        byte[][] bArr2 = this.f;
        int length = bArr2.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i < length) {
            int[] iArr = this.g;
            int i4 = iArr[length + i];
            int i5 = iArr[i];
            int i6 = i5 - i2;
            t52.e(bArr2[i], i3, i4, i4 + i6, bArr);
            i3 += i6;
            i++;
            i2 = i5;
        }
        return bArr;
    }

    @Override // defpackage.cs3
    public final void s(fm3 fm3Var, int i) {
        int iE = oie.E(this, 0);
        int i2 = 0;
        while (i2 < i) {
            int[] iArr = this.g;
            int i3 = iE == 0 ? 0 : iArr[iE - 1];
            int i4 = iArr[iE] - i3;
            byte[][] bArr = this.f;
            int i5 = iArr[bArr.length + iE];
            int iMin = Math.min(i, i4 + i3) - i2;
            int i6 = (i2 - i3) + i5;
            pbv pbvVar = new pbv(bArr[iE], i6, i6 + iMin, true, false);
            pbv pbvVar2 = fm3Var.b;
            if (pbvVar2 == null) {
                pbvVar.g = pbvVar;
                pbvVar.f = pbvVar;
                fm3Var.b = pbvVar;
            } else {
                pbv pbvVar3 = pbvVar2.g;
                pbvVar3.getClass();
                pbvVar3.b(pbvVar);
            }
            i2 += iMin;
            iE++;
        }
        fm3Var.c += (long) i;
    }

    public final cs3 t() {
        return new cs3(q());
    }

    @Override // defpackage.cs3
    public final String toString() {
        return t().toString();
    }
}
