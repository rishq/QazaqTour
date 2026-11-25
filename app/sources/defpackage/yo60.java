package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class yo60 implements Serializable, Iterable {
    public static final yo60 d = new yo60(hr60.b);
    public static final fz50 e = new fz50((byte) 8);
    public int b = 0;
    public final byte[] c;

    public yo60(byte[] bArr) {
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

    public static yo60 k(byte[] bArr, int i, int i2) {
        f(i, i + i2, bArr.length);
        e.getClass();
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new yo60(bArr2);
    }

    public byte d(int i) {
        return this.c[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof yo60) && n() == ((yo60) obj).n()) {
            if (n() == 0) {
                return true;
            }
            if (!(obj instanceof yo60)) {
                return obj.equals(this);
            }
            yo60 yo60Var = (yo60) obj;
            int i = this.b;
            int i2 = yo60Var.b;
            if (i == 0 || i2 == 0 || i == i2) {
                int iN = n();
                if (iN > yo60Var.n()) {
                    vf30.d(iN, n());
                    return false;
                }
                if (iN > yo60Var.n()) {
                    k530.l(d6e.l("Ran off end of other: 0, ", iN, yo60Var.n(), ", "));
                    return false;
                }
                byte[] bArr = yo60Var.c;
                int iP = p() + iN;
                int iP2 = p();
                int iP3 = yo60Var.p();
                while (iP2 < iP) {
                    if (this.c[iP2] == bArr[iP3]) {
                        iP2++;
                        iP3++;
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
        int iN = n();
        int iP = p();
        int i2 = iN;
        for (int i3 = iP; i3 < iP + iN; i3++) {
            i2 = (i2 * 31) + this.c[i3];
        }
        if (i2 == 0) {
            i2 = 1;
        }
        this.b = i2;
        return i2;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new pr3(this);
    }

    public byte l(int i) {
        return this.c[i];
    }

    public int n() {
        return this.c.length;
    }

    public int p() {
        return 0;
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iN = n();
        if (n() <= 50) {
            strConcat = dh40.b(this);
        } else {
            int iF = f(0, 47, n());
            strConcat = dh40.b(iF == 0 ? d : new to60(this.c, p(), iF)).concat("...");
        }
        return u.p(u.s(iN, "<ByteString@", hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
