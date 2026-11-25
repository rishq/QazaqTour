package defpackage;

import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class bh60 implements Iterable, Serializable {
    public static final xg60 c = new xg60(ai60.b);
    public int b = 0;

    static {
        int i = tg60.a;
    }

    public static xg60 A(byte[] bArr, int i, int i2) {
        x(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new xg60(bArr2);
    }

    public static void B(int i, int i2) {
        if (((i2 - (i + 1)) | i) < 0) {
            if (i < 0) {
                pt3.v(fbu.f(i, "Index < 0: "));
            } else {
                pt3.v(d6e.l("Index > length: ", i, i2, ", "));
            }
        }
    }

    public static bh60 l(Iterator it, int i) {
        if (i <= 0) {
            k530.l(d6e.h(i, "length (", ") must be >= 1"));
            return null;
        }
        if (i == 1) {
            return (bh60) it.next();
        }
        int i2 = i >>> 1;
        bh60 bh60VarL = l(it, i2);
        bh60 bh60VarL2 = l(it, i - i2);
        if (Integer.MAX_VALUE - bh60VarL.n() < bh60VarL2.n()) {
            k530.l(d6e.l("ByteString would be too long: ", bh60VarL.n(), bh60VarL2.n(), Marker.ANY_NON_NULL_MARKER));
            return null;
        }
        if (bh60VarL2.n() == 0) {
            return bh60VarL;
        }
        if (bh60VarL.n() == 0) {
            return bh60VarL2;
        }
        int iN = bh60VarL2.n() + bh60VarL.n();
        if (iN < 128) {
            int iN2 = bh60VarL.n();
            int iN3 = bh60VarL2.n();
            int i3 = iN2 + iN3;
            byte[] bArr = new byte[i3];
            x(0, iN2, bh60VarL.n());
            x(0, iN2, i3);
            if (iN2 > 0) {
                bh60VarL.p(0, 0, iN2, bArr);
            }
            x(0, iN3, bh60VarL2.n());
            x(iN2, i3, i3);
            if (iN3 > 0) {
                bh60VarL2.p(0, iN2, iN3, bArr);
            }
            return new xg60(bArr);
        }
        if (bh60VarL instanceof wi60) {
            wi60 wi60Var = (wi60) bh60VarL;
            bh60 bh60Var = wi60Var.e;
            bh60 bh60Var2 = wi60Var.f;
            if (bh60VarL2.n() + bh60Var2.n() < 128) {
                int iN4 = bh60Var2.n();
                int iN5 = bh60VarL2.n();
                int i4 = iN4 + iN5;
                byte[] bArr2 = new byte[i4];
                x(0, iN4, bh60Var2.n());
                x(0, iN4, i4);
                if (iN4 > 0) {
                    bh60Var2.p(0, 0, iN4, bArr2);
                }
                x(0, iN5, bh60VarL2.n());
                x(iN4, i4, i4);
                if (iN5 > 0) {
                    bh60VarL2.p(0, iN4, iN5, bArr2);
                }
                return new wi60(bh60Var, new xg60(bArr2));
            }
            if (bh60Var.q() > bh60Var2.q() && wi60Var.h > bh60VarL2.q()) {
                return new wi60(bh60Var, new wi60(bh60Var2, bh60VarL2));
            }
        }
        if (iN >= wi60.C(Math.max(bh60VarL.q(), bh60VarL2.q()) + 1)) {
            return new wi60(bh60VarL, bh60VarL2);
        }
        ug10 ug10Var = new ug10((byte) 21);
        ug10Var.p(bh60VarL);
        ug10Var.p(bh60VarL2);
        ArrayDeque arrayDeque = (ArrayDeque) ug10Var.c;
        bh60 wi60Var2 = (bh60) arrayDeque.pop();
        while (!arrayDeque.isEmpty()) {
            wi60Var2 = new wi60((bh60) arrayDeque.pop(), wi60Var2);
        }
        return wi60Var2;
    }

    public static int x(int i, int i2, int i3) {
        int i4 = i2 - i;
        if ((i | i2 | i4 | (i3 - i2)) >= 0) {
            return i4;
        }
        if (i < 0) {
            wg3.m(d6e.h(i, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i2 < i) {
            wg3.m(d6e.l("Beginning index larger than ending index: ", i, i2, ", "));
            return 0;
        }
        wg3.m(d6e.l("End index: ", i2, i3, " >= "));
        return 0;
    }

    public static bh60 z(ArrayList arrayList) {
        int size = arrayList.size();
        return size == 0 ? c : l(arrayList.iterator(), size);
    }

    public final byte[] d() {
        int iN = n();
        if (iN == 0) {
            return ai60.b;
        }
        byte[] bArr = new byte[iN];
        p(0, 0, iN, bArr);
        return bArr;
    }

    public abstract boolean equals(Object obj);

    public abstract byte f(int i);

    public final int hashCode() {
        int iS = this.b;
        if (iS == 0) {
            int iN = n();
            iS = s(iN, 0, iN);
            if (iS == 0) {
                iS = 1;
            }
            this.b = iS;
        }
        return iS;
    }

    public abstract byte k(int i);

    public abstract int n();

    public abstract void p(int i, int i2, int i3, byte[] bArr);

    public int q() {
        return 0;
    }

    public boolean r() {
        return true;
    }

    public abstract int s(int i, int i2, int i3);

    public abstract bh60 t(int i, int i2);

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return u.p(u.s(n(), "<ByteString@", hexString, " size=", " contents=\""), n() <= 50 ? qq50.b(this) : qq50.b(t(0, 47)).concat("..."), "\">");
    }

    public abstract zq3 u();

    public abstract void v(hh60 hh60Var);

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public wx30 iterator() {
        return new vg60(this);
    }
}
