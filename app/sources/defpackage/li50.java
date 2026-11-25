package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class li50 implements Iterable, Serializable {
    public static final li50 d = new li50(ex50.b);
    public int b = 0;
    public final byte[] c;

    static {
        int i = xc50.a;
    }

    public li50(byte[] bArr) {
        bArr.getClass();
        this.c = bArr;
    }

    public static int l(int i, int i2, int i3) {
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

    public static li50 n(byte[] bArr, int i, int i2) {
        l(i, i + i2, bArr.length);
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new li50(bArr2);
    }

    public byte d(int i) {
        return this.c[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof li50) && k() == ((li50) obj).k()) {
            if (k() == 0) {
                return true;
            }
            if (!(obj instanceof li50)) {
                return obj.equals(this);
            }
            li50 li50Var = (li50) obj;
            int i = this.b;
            int i2 = li50Var.b;
            if (i == 0 || i2 == 0 || i == i2) {
                int iK = k();
                if (iK > li50Var.k()) {
                    vf30.d(iK, k());
                    return false;
                }
                if (iK > li50Var.k()) {
                    k530.l(d6e.l("Ran off end of other: 0, ", iK, li50Var.k(), ", "));
                    return false;
                }
                byte[] bArr = li50Var.c;
                int i3 = 0;
                int i4 = 0;
                while (i3 < iK) {
                    if (this.c[i3] == bArr[i4]) {
                        i3++;
                        i4++;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public byte f(int i) {
        return this.c[i];
    }

    public final int hashCode() {
        int iA = this.b;
        if (iA == 0) {
            int iK = k();
            iA = ex50.a(this.c, iK, iK);
            if (iA == 0) {
                iA = 1;
            }
            this.b = iA;
        }
        return iA;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new pr3(this);
    }

    public int k() {
        return this.c.length;
    }

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iK = k();
        if (k() <= 50) {
            strConcat = nv50.a(this);
        } else {
            int iL = l(0, 47, k());
            strConcat = nv50.a(iL == 0 ? d : new ah50(this.c, iL)).concat("...");
        }
        return u.p(u.s(iK, "<ByteString@", hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
