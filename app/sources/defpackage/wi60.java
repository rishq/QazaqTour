package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class wi60 extends bh60 {
    public static final int[] i = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, SyslogConstants.LOG_LOCAL2, 233, 377, 610, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    public final int d;
    public final bh60 e;
    public final bh60 f;
    public final int g;
    public final int h;

    public wi60(bh60 bh60Var, bh60 bh60Var2) {
        this.e = bh60Var;
        this.f = bh60Var2;
        int iN = bh60Var.n();
        this.g = iN;
        this.d = bh60Var2.n() + iN;
        this.h = Math.max(bh60Var.q(), bh60Var2.q()) + 1;
    }

    public static int C(int i2) {
        if (i2 >= 47) {
            return Integer.MAX_VALUE;
        }
        return i[i2];
    }

    @Override // defpackage.bh60
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bh60) {
            bh60 bh60Var = (bh60) obj;
            int iN = bh60Var.n();
            int i2 = this.d;
            if (i2 == iN) {
                if (i2 == 0) {
                    return true;
                }
                int i3 = this.b;
                int i4 = bh60Var.b;
                if (i3 == 0 || i4 == 0 || i3 == i4) {
                    bwt bwtVar = new bwt(this);
                    xg60 xg60VarB = bwtVar.b();
                    bwt bwtVar2 = new bwt(bh60Var);
                    xg60 xg60VarB2 = bwtVar2.b();
                    int i5 = 0;
                    int i6 = 0;
                    int i7 = 0;
                    while (true) {
                        int iN2 = xg60VarB.n() - i5;
                        int iN3 = xg60VarB2.n() - i6;
                        int iMin = Math.min(iN2, iN3);
                        if (!(i5 == 0 ? xg60VarB.D(xg60VarB2, i6, iMin) : xg60VarB2.D(xg60VarB, i5, iMin))) {
                            break;
                        }
                        i7 += iMin;
                        if (i7 >= i2) {
                            if (i7 == i2) {
                                return true;
                            }
                            ea20.q();
                            return false;
                        }
                        if (iMin == iN2) {
                            xg60VarB = bwtVar.b();
                            i5 = 0;
                        } else {
                            i5 += iMin;
                        }
                        if (iMin == iN3) {
                            xg60VarB2 = bwtVar2.b();
                            i6 = 0;
                        } else {
                            i6 += iMin;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.bh60
    public final byte f(int i2) {
        bh60.B(i2, this.d);
        return k(i2);
    }

    @Override // defpackage.bh60, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new vi60(this);
    }

    @Override // defpackage.bh60
    public final byte k(int i2) {
        int i3 = this.g;
        return i2 < i3 ? this.e.k(i2) : this.f.k(i2 - i3);
    }

    @Override // defpackage.bh60
    public final int n() {
        return this.d;
    }

    @Override // defpackage.bh60
    public final void p(int i2, int i3, int i4, byte[] bArr) {
        int i5 = i2 + i4;
        bh60 bh60Var = this.e;
        int i6 = this.g;
        if (i5 <= i6) {
            bh60Var.p(i2, i3, i4, bArr);
            return;
        }
        bh60 bh60Var2 = this.f;
        if (i2 >= i6) {
            bh60Var2.p(i2 - i6, i3, i4, bArr);
            return;
        }
        int i7 = i6 - i2;
        bh60Var.p(i2, i3, i7, bArr);
        bh60Var2.p(0, i3 + i7, i4 - i7, bArr);
    }

    @Override // defpackage.bh60
    public final int q() {
        return this.h;
    }

    @Override // defpackage.bh60
    public final boolean r() {
        return this.d >= C(this.h);
    }

    @Override // defpackage.bh60
    public final int s(int i2, int i3, int i4) {
        int i5 = i3 + i4;
        bh60 bh60Var = this.e;
        int i6 = this.g;
        if (i5 <= i6) {
            return bh60Var.s(i2, i3, i4);
        }
        bh60 bh60Var2 = this.f;
        if (i3 >= i6) {
            return bh60Var2.s(i2, i3 - i6, i4);
        }
        int i7 = i6 - i3;
        return bh60Var2.s(bh60Var.s(i2, i3, i7), 0, i4 - i7);
    }

    @Override // defpackage.bh60
    public final bh60 t(int i2, int i3) {
        int i4 = this.d;
        int iX = bh60.x(i2, i3, i4);
        if (iX == 0) {
            return bh60.c;
        }
        if (iX == i4) {
            return this;
        }
        bh60 bh60Var = this.e;
        int i5 = this.g;
        if (i3 <= i5) {
            return bh60Var.t(i2, i3);
        }
        bh60 bh60Var2 = this.f;
        if (i2 < i5) {
            return new wi60(bh60Var.t(i2, bh60Var.n()), bh60Var2.t(0, i3 - i5));
        }
        return bh60Var2.t(i2 - i5, i3 - i5);
    }

    @Override // defpackage.bh60
    public final zq3 u() {
        ArrayList<ByteBuffer> arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque(this.h);
        arrayDeque.push(this);
        bh60 bh60Var = this.e;
        while (bh60Var instanceof wi60) {
            wi60 wi60Var = (wi60) bh60Var;
            arrayDeque.push(wi60Var);
            bh60Var = wi60Var.e;
        }
        xg60 xg60Var = (xg60) bh60Var;
        while (true) {
            if (!(xg60Var != null)) {
                int i2 = 0;
                int iRemaining = 0;
                for (ByteBuffer byteBuffer : arrayList) {
                    iRemaining += byteBuffer.remaining();
                    i2 = byteBuffer.hasArray() ? i2 | 1 : byteBuffer.isDirect() ? i2 | 2 : i2 | 4;
                }
                if (i2 == 2) {
                    return new dh60(iRemaining, arrayList);
                }
                ci60 ci60Var = new ci60();
                ci60Var.b = arrayList.iterator();
                ci60Var.d = 0;
                for (ByteBuffer byteBuffer2 : arrayList) {
                    ci60Var.d++;
                }
                ci60Var.e = -1;
                if (!ci60Var.b()) {
                    ci60Var.c = ai60.c;
                    ci60Var.e = 0;
                    ci60Var.f = 0;
                    ci60Var.j = 0L;
                }
                return new eh60(ci60Var);
            }
            xg60 xg60Var2 = null;
            if (xg60Var == null) {
                ea20.f();
                return null;
            }
            while (!arrayDeque.isEmpty()) {
                bh60 bh60Var2 = ((wi60) arrayDeque.pop()).f;
                while (bh60Var2 instanceof wi60) {
                    wi60 wi60Var2 = (wi60) bh60Var2;
                    arrayDeque.push(wi60Var2);
                    bh60Var2 = wi60Var2.e;
                }
                xg60 xg60Var3 = (xg60) bh60Var2;
                if (xg60Var3.n() != 0) {
                    xg60Var2 = xg60Var3;
                    break;
                }
            }
            arrayList.add(ByteBuffer.wrap(xg60Var.d, xg60Var.C(), xg60Var.n()).asReadOnlyBuffer());
            xg60Var = xg60Var2;
        }
    }

    @Override // defpackage.bh60
    public final void v(hh60 hh60Var) {
        this.e.v(hh60Var);
        this.f.v(hh60Var);
    }

    @Override // defpackage.bh60
    /* JADX INFO: renamed from: y */
    public final wx30 iterator() {
        return new vi60(this);
    }
}
