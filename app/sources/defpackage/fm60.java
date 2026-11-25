package defpackage;

import com.google.android.gms.internal.play_billing.zzfp;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fm60 {
    public static final fm60 f = new fm60(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public fm60(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static fm60 b() {
        return new fm60(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iB;
        int iC;
        int iB2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iB3 = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        int i6 = i4 << 3;
                        li50 li50Var = (li50) this.c[i2];
                        int iB4 = yk50.b(i6);
                        int iK = li50Var.k();
                        iB3 = n830.b(iK, iK, iB4, iB3);
                    } else if (i5 == 3) {
                        int iB5 = yk50.b(i4 << 3);
                        iB = iB5 + iB5;
                        iC = ((fm60) this.c[i2]).a();
                    } else {
                        if (i5 != 5) {
                            bwm.r(new zzfp());
                            return 0;
                        }
                        ((Integer) this.c[i2]).getClass();
                        iB2 = yk50.b(i4 << 3) + 4;
                    }
                } else {
                    ((Long) this.c[i2]).getClass();
                    iB2 = yk50.b(i4 << 3) + 8;
                }
                iB3 = iB2 + iB3;
            } else {
                int i7 = i4 << 3;
                long jLongValue = ((Long) this.c[i2]).longValue();
                iB = yk50.b(i7);
                iC = yk50.c(jLongValue);
            }
            iB3 = iC + iB + iB3;
        }
        this.d = iB3;
        return iB3;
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

    public final void d(fe20 fe20Var) {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 & 7;
                int i4 = i2 >>> 3;
                if (i3 == 0) {
                    ((yk50) fe20Var.c).p(i4, ((Long) obj).longValue());
                } else if (i3 == 1) {
                    ((yk50) fe20Var.c).h(i4, ((Long) obj).longValue());
                } else if (i3 == 2) {
                    ((yk50) fe20Var.c).e(i4, (li50) obj);
                } else if (i3 == 3) {
                    ((yk50) fe20Var.c).m(i4, 3);
                    ((fm60) obj).d(fe20Var);
                    ((yk50) fe20Var.c).m(i4, 4);
                } else {
                    if (i3 != 5) {
                        i1f.q(new zzfp());
                        return;
                    }
                    ((yk50) fe20Var.c).f(i4, ((Integer) obj).intValue());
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
        if (obj != null && (obj instanceof fm60)) {
            fm60 fm60Var = (fm60) obj;
            int i = this.a;
            if (i == fm60Var.a) {
                int[] iArr = this.b;
                int[] iArr2 = fm60Var.b;
                for (int i2 = 0; i2 < i; i2++) {
                    if (iArr[i2] == iArr2[i2]) {
                    }
                }
                Object[] objArr = this.c;
                Object[] objArr2 = fm60Var.c;
                int i3 = this.a;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (objArr[i4].equals(objArr2[i4])) {
                    }
                }
                return true;
            }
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
