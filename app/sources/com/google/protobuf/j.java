package com.google.protobuf;

import defpackage.bwm;
import defpackage.d6e;
import defpackage.i1f;
import defpackage.lr6;
import defpackage.os4;
import defpackage.s0f;
import defpackage.xr3;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class j {
    public static final j f = new j(0, new int[0], new Object[0], false);
    public int a;
    public int[] b;
    public Object[] c;
    public int d = -1;
    public boolean e;

    public j(int i, int[] iArr, Object[] objArr, boolean z) {
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static j c() {
        return new j(0, new int[8], new Object[8], true);
    }

    public final void a(int i) {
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

    public final int b() {
        int iC;
        int iE;
        int iC2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        xr3 xr3Var = (xr3) this.c[i2];
                        int iC3 = os4.c(i4);
                        int size = xr3Var.size();
                        iA = d6e.A(size, size, iC3, iA);
                    } else if (i5 == 3) {
                        iC = os4.c(i4) * 2;
                        iE = ((j) this.c[i2]).b();
                    } else {
                        if (i5 != 5) {
                            bwm.r(InvalidProtocolBufferException.c());
                            return 0;
                        }
                        ((Integer) this.c[i2]).getClass();
                        iC2 = os4.c(i4) + 4;
                    }
                } else {
                    ((Long) this.c[i2]).getClass();
                    iC2 = os4.c(i4) + 8;
                }
                iA = iC2 + iA;
            } else {
                long jLongValue = ((Long) this.c[i2]).longValue();
                iC = os4.c(i4);
                iE = os4.e(jLongValue);
            }
            iA = iE + iC + iA;
        }
        this.d = iA;
        return iA;
    }

    public final void d(int i, Object obj) {
        if (!this.e) {
            lr6.p();
            return;
        }
        a(this.a + 1);
        int[] iArr = this.b;
        int i2 = this.a;
        iArr[i2] = i;
        this.c[i2] = obj;
        this.a = i2 + 1;
    }

    public final void e(s0f s0fVar) {
        if (this.a == 0) {
            return;
        }
        s0fVar.getClass();
        for (int i = 0; i < this.a; i++) {
            int i2 = this.b[i];
            Object obj = this.c[i];
            int i3 = i2 >>> 3;
            int i4 = i2 & 7;
            if (i4 == 0) {
                ((os4) s0fVar.c).z(i3, ((Long) obj).longValue());
            } else if (i4 == 1) {
                ((os4) s0fVar.c).n(i3, ((Long) obj).longValue());
            } else if (i4 == 2) {
                s0fVar.D(i3, (xr3) obj);
            } else if (i4 == 3) {
                os4 os4Var = (os4) s0fVar.c;
                os4Var.w(i3, 3);
                ((j) obj).e(s0fVar);
                os4Var.w(i3, 4);
            } else {
                if (i4 != 5) {
                    i1f.q(InvalidProtocolBufferException.c());
                    return;
                }
                ((os4) s0fVar.c).l(i3, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        int i = this.a;
        if (i == jVar.a) {
            int[] iArr = this.b;
            int[] iArr2 = jVar.b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.c;
            Object[] objArr2 = jVar.c;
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
        int i2 = (527 + i) * 31;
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
