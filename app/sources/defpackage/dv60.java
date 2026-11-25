package defpackage;

import com.google.android.gms.internal.measurement.zzjc$zzb;
import com.google.android.gms.internal.measurement.zzke;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dv60 {
    public static final dv60 f = new dv60(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public dv60(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static dv60 e() {
        return new dv60(0, new int[8], new Object[8], true);
    }

    public final int a() {
        int iT;
        int iR;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iT2 = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 == 1) {
                    ((Long) this.c[i2]).getClass();
                    iT2 = n830.t(i4 << 3, 8, iT2);
                } else if (i5 == 2) {
                    iT2 = rp60.m(i4, (yo60) this.c[i2]) + iT2;
                } else if (i5 == 3) {
                    iT = rp60.s(i4) << 1;
                    iR = ((dv60) this.c[i2]).a();
                } else {
                    if (i5 != 5) {
                        bwm.r(new zzke("Protocol message tag had invalid wire type."));
                        return 0;
                    }
                    ((Integer) this.c[i2]).getClass();
                    iT2 = n830.t(i4 << 3, 4, iT2);
                }
            } else {
                long jLongValue = ((Long) this.c[i2]).longValue();
                iT = rp60.t(i4 << 3);
                iR = rp60.r(jLongValue);
            }
            iT2 = iR + iT + iT2;
        }
        this.d = iT2;
        return iT2;
    }

    public final void b(int i) {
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

    public final void c(int i, Object obj) {
        if (!this.e) {
            lr6.p();
            return;
        }
        b(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void d(w030 w030Var) throws zzjc$zzb {
        if (this.a == 0) {
            return;
        }
        w030Var.getClass();
        rp60 rp60Var = (rp60) w030Var.c;
        for (int i = 0; i < this.a; i++) {
            int i2 = this.b[i];
            Object obj = this.c[i];
            int i3 = i2 >>> 3;
            int i4 = i2 & 7;
            if (i4 == 0) {
                rp60Var.k(i3, ((Long) obj).longValue());
            } else if (i4 == 1) {
                rp60Var.d(i3, ((Long) obj).longValue());
            } else if (i4 == 2) {
                yo60 yo60Var = (yo60) obj;
                rp60Var.o(i3, 2);
                rp60Var.n(yo60Var.n());
                rp60Var.p(yo60Var.c, yo60Var.p(), yo60Var.n());
            } else if (i4 == 3) {
                rp60Var.o(i3, 3);
                ((dv60) obj).d(w030Var);
                rp60Var.o(i3, 4);
            } else {
                if (i4 != 5) {
                    i1f.q(new zzke("Protocol message tag had invalid wire type."));
                    return;
                }
                rp60Var.c(i3, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof dv60)) {
            return false;
        }
        dv60 dv60Var = (dv60) obj;
        int i = this.a;
        if (i == dv60Var.a) {
            int[] iArr = this.b;
            int[] iArr2 = dv60Var.b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.c;
            Object[] objArr2 = dv60Var.c;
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
        int i2 = (i + 527) * 31;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }
}
