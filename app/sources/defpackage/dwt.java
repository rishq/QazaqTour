package defpackage;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dwt extends as3 {
    public static final int[] i;
    public final int c;
    public final as3 d;
    public final as3 e;
    public final int f;
    public final int g;
    public int h = 0;

    static {
        ArrayList arrayList = new ArrayList();
        int i2 = 1;
        int i3 = 1;
        while (i2 > 0) {
            arrayList.add(Integer.valueOf(i2));
            int i4 = i3 + i2;
            i3 = i2;
            i2 = i4;
        }
        arrayList.add(Integer.MAX_VALUE);
        i = new int[arrayList.size()];
        int i5 = 0;
        while (true) {
            int[] iArr = i;
            if (i5 >= iArr.length) {
                return;
            }
            iArr[i5] = ((Integer) arrayList.get(i5)).intValue();
            i5++;
        }
    }

    public dwt(as3 as3Var, as3 as3Var2) {
        this.d = as3Var;
        this.e = as3Var2;
        int size = as3Var.size();
        this.f = size;
        this.c = as3Var2.size() + size;
        this.g = Math.max(as3Var.n(), as3Var2.n()) + 1;
    }

    public final boolean equals(Object obj) {
        int iU;
        if (obj == this) {
            return true;
        }
        int i2 = 0;
        if (obj instanceof as3) {
            as3 as3Var = (as3) obj;
            int size = as3Var.size();
            int i3 = this.c;
            if (i3 == size) {
                if (i3 == 0) {
                    return true;
                }
                if (this.h == 0 || (iU = as3Var.u()) == 0 || this.h == iU) {
                    bwt bwtVar = new bwt(this, i2);
                    pqi pqiVar = (pqi) bwtVar.next();
                    bwt bwtVar2 = new bwt(as3Var, i2);
                    pqi pqiVar2 = (pqi) bwtVar2.next();
                    int i4 = 0;
                    int i5 = 0;
                    int i6 = 0;
                    while (true) {
                        int length = pqiVar.c.length - i4;
                        int length2 = pqiVar2.c.length - i5;
                        int iMin = Math.min(length, length2);
                        if (!(i4 == 0 ? pqiVar.A(pqiVar2, i5, iMin) : pqiVar2.A(pqiVar, i4, iMin))) {
                            break;
                        }
                        i6 += iMin;
                        if (i6 >= i3) {
                            if (i6 == i3) {
                                return true;
                            }
                            ea20.q();
                            return false;
                        }
                        if (iMin == length) {
                            pqiVar = (pqi) bwtVar.next();
                            i4 = 0;
                        } else {
                            i4 += iMin;
                        }
                        if (iMin == length2) {
                            pqiVar2 = (pqi) bwtVar2.next();
                            i5 = 0;
                        } else {
                            i5 += iMin;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iS = this.h;
        if (iS == 0) {
            int i2 = this.c;
            iS = s(i2, 0, i2);
            if (iS == 0) {
                iS = 1;
            }
            this.h = iS;
        }
        return iS;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new cwt(this);
    }

    @Override // defpackage.as3
    public final void l(int i2, int i3, int i4, byte[] bArr) {
        int i5 = i2 + i4;
        as3 as3Var = this.d;
        int i6 = this.f;
        if (i5 <= i6) {
            as3Var.l(i2, i3, i4, bArr);
            return;
        }
        as3 as3Var2 = this.e;
        if (i2 >= i6) {
            as3Var2.l(i2 - i6, i3, i4, bArr);
            return;
        }
        int i7 = i6 - i2;
        as3Var.l(i2, i3, i7, bArr);
        as3Var2.l(0, i3 + i7, i4 - i7, bArr);
    }

    @Override // defpackage.as3
    public final int n() {
        return this.g;
    }

    @Override // defpackage.as3
    public final boolean p() {
        return this.c >= i[this.g];
    }

    @Override // defpackage.as3
    public final boolean q() {
        int iT = this.d.t(0, 0, this.f);
        as3 as3Var = this.e;
        return as3Var.t(iT, 0, as3Var.size()) == 0;
    }

    @Override // defpackage.as3
    public final int s(int i2, int i3, int i4) {
        int i5 = i3 + i4;
        as3 as3Var = this.d;
        int i6 = this.f;
        if (i5 <= i6) {
            return as3Var.s(i2, i3, i4);
        }
        as3 as3Var2 = this.e;
        if (i3 >= i6) {
            return as3Var2.s(i2, i3 - i6, i4);
        }
        int i7 = i6 - i3;
        return as3Var2.s(as3Var.s(i2, i3, i7), 0, i4 - i7);
    }

    @Override // defpackage.as3
    public final int size() {
        return this.c;
    }

    @Override // defpackage.as3
    public final int t(int i2, int i3, int i4) {
        int i5 = i3 + i4;
        as3 as3Var = this.d;
        int i6 = this.f;
        if (i5 <= i6) {
            return as3Var.t(i2, i3, i4);
        }
        as3 as3Var2 = this.e;
        if (i3 >= i6) {
            return as3Var2.t(i2, i3 - i6, i4);
        }
        int i7 = i6 - i3;
        return as3Var2.t(as3Var.t(i2, i3, i7), 0, i4 - i7);
    }

    @Override // defpackage.as3
    public final int u() {
        return this.h;
    }

    @Override // defpackage.as3
    public final void z(int i2, OutputStream outputStream, int i3) {
        int i4 = i2 + i3;
        as3 as3Var = this.d;
        int i5 = this.f;
        if (i4 <= i5) {
            as3Var.z(i2, outputStream, i3);
            return;
        }
        as3 as3Var2 = this.e;
        if (i2 >= i5) {
            as3Var2.z(i2 - i5, outputStream, i3);
            return;
        }
        int i6 = i5 - i2;
        as3Var.z(i2, outputStream, i6);
        as3Var2.z(0, outputStream, i3 - i6);
    }
}
