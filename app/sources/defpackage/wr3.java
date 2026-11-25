package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class wr3 implements Iterable, Serializable {
    public static final wr3 d = new wr3(cwg.b);
    public static final tr3 e;
    public int b = 0;
    public final byte[] c;

    static {
        e = i21.a() ? new gjk((byte) 27) : new elv();
    }

    public wr3(byte[] bArr) {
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

    public static wr3 k(byte[] bArr, int i, int i2) {
        f(i, i + i2, bArr.length);
        return new wr3(e.a(bArr, i, i2));
    }

    public byte d(int i) {
        return this.c[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof wr3) && size() == ((wr3) obj).size()) {
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof wr3)) {
                return obj.equals(this);
            }
            wr3 wr3Var = (wr3) obj;
            int i = this.b;
            int i2 = wr3Var.b;
            if (i == 0 || i2 == 0 || i == i2) {
                int size = size();
                if (size > wr3Var.size()) {
                    vf30.d(size, size());
                    return false;
                }
                if (size > wr3Var.size()) {
                    k530.b(wr3Var.size(), fbu.o(size, "Ran off end of other: 0, ", ", "));
                    return false;
                }
                byte[] bArr = wr3Var.c;
                int iL = l() + size;
                int iL2 = l();
                int iL3 = wr3Var.l();
                while (iL2 < iL) {
                    if (this.c[iL2] == bArr[iL3]) {
                        iL2++;
                        iL3++;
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
        int iL = l();
        int i2 = size;
        for (int i3 = iL; i3 < iL + size; i3++) {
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

    public int l() {
        return 0;
    }

    public byte n(int i) {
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
            strConcat = vzd.o(this);
        } else {
            int iF = f(0, 47, size());
            strConcat = vzd.o(iF == 0 ? d : new qr3(this.c, l(), iF)).concat("...");
        }
        return u.p(u.s(size, "<ByteString@", hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
