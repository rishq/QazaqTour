package defpackage;

import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class as3 implements Iterable {
    public static final pqi b = new pqi(new byte[0]);

    public static as3 d(Iterator it, int i) {
        if (i == 1) {
            return (as3) it.next();
        }
        int i2 = i >>> 1;
        return d(it, i2).f(d(it, i - i2));
    }

    public static zr3 r() {
        return new zr3();
    }

    public final as3 f(as3 as3Var) {
        int size = size();
        int size2 = as3Var.size();
        if (((long) size) + ((long) size2) >= 2147483647L) {
            StringBuilder sb = new StringBuilder(53);
            sb.append("ByteString would be too long: ");
            sb.append(size);
            sb.append(Marker.ANY_NON_NULL_MARKER);
            sb.append(size2);
            throw new IllegalArgumentException(sb.toString());
        }
        int[] iArr = dwt.i;
        dwt dwtVar = this instanceof dwt ? (dwt) this : null;
        if (as3Var.size() == 0) {
            return this;
        }
        if (size() == 0) {
            return as3Var;
        }
        int size3 = as3Var.size() + size();
        if (size3 < 128) {
            int size4 = size();
            int size5 = as3Var.size();
            byte[] bArr = new byte[size4 + size5];
            k(0, 0, size4, bArr);
            as3Var.k(0, size4, size5, bArr);
            return new pqi(bArr);
        }
        if (dwtVar != null) {
            as3 as3Var2 = dwtVar.e;
            if (as3Var.size() + as3Var2.size() < 128) {
                int size6 = as3Var2.size();
                int size7 = as3Var.size();
                byte[] bArr2 = new byte[size6 + size7];
                as3Var2.k(0, 0, size6, bArr2);
                as3Var.k(0, size6, size7, bArr2);
                return new dwt(dwtVar.d, new pqi(bArr2));
            }
        }
        if (dwtVar != null) {
            as3 as3Var3 = dwtVar.e;
            as3 as3Var4 = dwtVar.d;
            if (as3Var4.n() > as3Var3.n() && dwtVar.g > as3Var.n()) {
                return new dwt(as3Var4, new dwt(as3Var3, as3Var));
            }
        }
        return size3 >= dwt.i[Math.max(n(), as3Var.n()) + 1] ? new dwt(this, as3Var) : kvf.k(new kvf((byte) 22), this, as3Var);
    }

    public final void k(int i, int i2, int i3, byte[] bArr) {
        if (i < 0) {
            wg3.h(30, i, "Source offset < 0: ");
            return;
        }
        if (i2 < 0) {
            wg3.h(30, i2, "Target offset < 0: ");
            return;
        }
        if (i3 < 0) {
            wg3.h(23, i3, "Length < 0: ");
            return;
        }
        int i4 = i + i3;
        if (i4 > size()) {
            wg3.h(34, i4, "Source end offset < 0: ");
            return;
        }
        int i5 = i2 + i3;
        if (i5 > bArr.length) {
            wg3.h(34, i5, "Target end offset < 0: ");
        } else if (i3 > 0) {
            l(i, i2, i3, bArr);
        }
    }

    public abstract void l(int i, int i2, int i3, byte[] bArr);

    public int n() {
        return 0;
    }

    public boolean p() {
        return true;
    }

    public abstract boolean q();

    public abstract int s(int i, int i2, int i3);

    public abstract int size();

    public abstract int t(int i, int i2, int i3);

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    public abstract int u();

    public final byte[] v() {
        int size = size();
        if (size == 0) {
            return ewg.a;
        }
        byte[] bArr = new byte[size];
        l(0, 0, size, bArr);
        return bArr;
    }

    public String x() {
        return new String(v(), "UTF-8");
    }

    public final String y() {
        try {
            return x();
        } catch (UnsupportedEncodingException e) {
            rbc.i("UTF-8 not supported?", e);
            return null;
        }
    }

    public abstract void z(int i, OutputStream outputStream, int i2);
}
