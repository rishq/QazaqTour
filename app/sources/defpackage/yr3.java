package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class yr3 implements Iterable, Serializable {
    public static final yr3 d = new yr3(fwg.b);
    public static final vr3 e;
    public int b = 0;
    public final byte[] c;

    static {
        e = k21.a() ? new vlf((byte) 28) : new fb20((byte) 26);
    }

    public yr3(byte[] bArr) {
        bArr.getClass();
        this.c = bArr;
    }

    public static int f(int i, int i2, int i3) {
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

    public static yr3 k(byte[] bArr, int i, int i2) {
        f(i, i + i2, bArr.length);
        return new yr3(e.a(bArr, i, i2));
    }

    public byte d(int i) {
        return this.c[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof yr3) && size() == ((yr3) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof yr3)) {
                return obj.equals(this);
            }
            yr3 yr3Var = (yr3) obj;
            int i = this.b;
            int i2 = yr3Var.b;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > yr3Var.size()) {
                    vf30.d(size, size());
                    return false;
                }
                if (size > yr3Var.size()) {
                    k530.b(yr3Var.size(), fbu.o(size, "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = yr3Var.c;
                int iN = n() + size;
                int iN2 = n();
                int iN3 = yr3Var.n();
                while (iN2 < iN) {
                    if (this.c[iN2] == bArr[iN3]) {
                        iN2++;
                        iN3++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int size = size();
        int iN = n();
        int i2 = size;
        for (int i3 = iN; i3 < iN + size; i3++) {
            i2 = (i2 * 31) + this.c[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.b = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new pr3(this);
    }

    public void l(int i, byte[] bArr) {
        System.arraycopy(this.c, 0, bArr, 0, i);
    }

    public int n() {
        return 0;
    }

    public byte p(int i) {
        return this.c[i];
    }

    public int size() {
        return this.c.length;
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        if (size() <= 50) {
            strConcat = s7j.D(this);
        } else {
            int iF = f(0, 47, size());
            strConcat = s7j.D(iF == 0 ? d : new sr3(this.c, n(), iF)).concat("...");
        }
        return u.p(u.s(size, "<ByteString@", hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
