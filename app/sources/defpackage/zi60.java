package defpackage;

import com.google.android.gms.internal.ads.zzgwy;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zi60 {
    public static final zi60 f = new zi60(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public zi60(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static zi60 b() {
        return new zi60(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iB;
        int iC;
        int iB2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iR = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        int i6 = i4 << 3;
                        bh60 bh60Var = (bh60) this.c[i2];
                        int iB3 = hh60.b(i6);
                        int iN = bh60Var.n();
                        iR = n830.r(iN, iN, iB3, iR);
                    } else if (i5 == 3) {
                        int iB4 = hh60.b(i4 << 3);
                        iB = iB4 + iB4;
                        iC = ((zi60) this.c[i2]).a();
                    } else {
                        if (i5 != 5) {
                            bwm.r(new zzgwy());
                            return 0;
                        }
                        ((Integer) this.c[i2]).getClass();
                        iB2 = hh60.b(i4 << 3) + 4;
                    }
                } else {
                    ((Long) this.c[i2]).getClass();
                    iB2 = hh60.b(i4 << 3) + 8;
                }
                iR = iB2 + iR;
            } else {
                int i7 = i4 << 3;
                long jLongValue = ((Long) this.c[i2]).longValue();
                iB = hh60.b(i7);
                iC = hh60.c(jLongValue);
            }
            iR = iC + iB + iR;
        }
        this.d = iR;
        return iR;
    }

    public final void c(int i, Object obj) {
        if (!this.e) {
            lr6.p();
            return;
        }
        e(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void d(w030 w030Var) {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    ((hh60) w030Var.c).t(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    ((hh60) w030Var.c).k(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    ((hh60) w030Var.c).g(i4, (bh60) obj);
                } else if (i3 == 3) {
                    ((hh60) w030Var.c).q(i4, 3);
                    ((zi60) obj).d(w030Var);
                    ((hh60) w030Var.c).q(i4, 4);
                } else {
                    if (i3 != 5) {
                        i1f.q(new zzgwy());
                        return;
                    }
                    ((hh60) w030Var.c).i(i4, ((Integer) obj).intValue());
                }
            }
        }
    }

    public final void e(int i) {
        int[] iArr = this.b;
        if (i > iArr.length) {
            int i2 = this.a;
            int i3 = (i2 / 2) + i2;
            if (i3 >= i) {
                i = i3;
            }
            if (i < 8) {
                i = 8;
            }
            this.b = Arrays.copyOf(iArr, i);
            this.c = Arrays.copyOf(this.c, i);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zi60)) {
            return false;
        }
        zi60 zi60Var = (zi60) obj;
        int i = this.a;
        if (i == zi60Var.a) {
            int[] iArr = this.b;
            int[] iArr2 = zi60Var.b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.c;
            Object[] objArr2 = zi60Var.c;
            int i3 = this.a;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = i + 527;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = ((i2 * 31) + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
