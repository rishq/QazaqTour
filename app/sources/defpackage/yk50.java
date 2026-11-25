package defpackage;

import com.google.android.gms.internal.play_billing.zzen;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yk50 {
    public static final Logger e = Logger.getLogger(yk50.class.getName());
    public static final boolean f = tm60.n();
    public fe20 a;
    public final byte[] b;
    public final int c;
    public int d;

    public yk50(byte[] bArr, int i) {
        int length = bArr.length;
        if (((length - i) | i) < 0) {
            Locale locale = Locale.US;
            k530.l(d6e.l("Array range is invalid. Buffer.length=", length, i, ", offset=0, length="));
            throw null;
        }
        this.b = bArr;
        this.d = 0;
        this.c = i;
    }

    public static int a(String str) {
        int length;
        try {
            length = xm60.c(str);
        } catch (wm60 unused) {
            length = str.getBytes(ex50.a).length;
        }
        return b(length) + length;
    }

    public static int b(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int c(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public final void d(int i, byte[] bArr) throws zzen {
        try {
            System.arraycopy(bArr, 0, this.b, this.d, i);
            this.d += i;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzen(this.d, this.c, i, e2);
        }
    }

    public final void e(int i, li50 li50Var) throws zzen {
        o((i << 3) | 2);
        o(li50Var.k());
        d(li50Var.k(), li50Var.c);
    }

    public final void f(int i, int i2) throws zzen {
        o((i << 3) | 5);
        g(i2);
    }

    public final void g(int i) throws zzen {
        int i2 = this.d;
        try {
            byte[] bArr = this.b;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.d = i2 + 4;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzen(i2, this.c, 4, e2);
        }
    }

    public final void h(int i, long j) throws zzen {
        o((i << 3) | 1);
        i(j);
    }

    public final void i(long j) throws zzen {
        int i = this.d;
        try {
            byte[] bArr = this.b;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.d = i + 8;
        } catch (IndexOutOfBoundsException e2) {
            throw new zzen(i, this.c, 8, e2);
        }
    }

    public final void j(int i, int i2) throws zzen {
        o(i << 3);
        k(i2);
    }

    public final void k(int i) throws zzen {
        if (i >= 0) {
            o(i);
        } else {
            q(i);
        }
    }

    public final void l(int i, String str) throws zzen {
        o((i << 3) | 2);
        int i2 = this.d;
        try {
            int iB = b(str.length() * 3);
            int iB2 = b(str.length());
            int i3 = this.c;
            byte[] bArr = this.b;
            if (iB2 != iB) {
                o(xm60.c(str));
                int i4 = this.d;
                this.d = xm60.b(str, bArr, i4, i3 - i4);
            } else {
                int i5 = i2 + iB2;
                this.d = i5;
                int iB3 = xm60.b(str, bArr, i5, i3 - i5);
                this.d = i2;
                o((iB3 - i2) - iB2);
                this.d = iB3;
            }
        } catch (IndexOutOfBoundsException e2) {
            throw new zzen(e2);
        } catch (wm60 e3) {
            this.d = i2;
            e.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e3);
            byte[] bytes = str.getBytes(ex50.a);
            try {
                int length = bytes.length;
                o(length);
                d(length, bytes);
            } catch (IndexOutOfBoundsException e4) {
                throw new zzen(e4);
            }
        }
    }

    public final void m(int i, int i2) {
        o((i << 3) | i2);
    }

    public final void n(int i, int i2) {
        o(i << 3);
        o(i2);
    }

    public final void o(int i) {
        int i2;
        int i3 = this.d;
        while (true) {
            int i4 = i & (-128);
            byte[] bArr = this.b;
            if (i4 == 0) {
                i2 = i3 + 1;
                bArr[i3] = (byte) i;
                this.d = i2;
                return;
            } else {
                i2 = i3 + 1;
                try {
                    bArr[i3] = (byte) (i | 128);
                    i >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e2) {
                    throw new zzen(i2, this.c, 1, e2);
                }
            }
            throw new zzen(i2, this.c, 1, e2);
        }
    }

    public final void p(int i, long j) throws zzen {
        o(i << 3);
        q(j);
    }

    public final void q(long j) throws zzen {
        int i;
        int i2 = this.d;
        boolean z = f;
        byte[] bArr = this.b;
        int i3 = this.c;
        if (!z || i3 - i2 < 10) {
            int i4 = i2;
            long j2 = j;
            while ((j2 & (-128)) != 0) {
                int i5 = i4 + 1;
                try {
                    bArr[i4] = (byte) (((int) j2) | 128);
                    j2 >>>= 7;
                    i4 = i5;
                } catch (IndexOutOfBoundsException e2) {
                    e = e2;
                    i = i5;
                    throw new zzen(i, i3, 1, e);
                }
            }
            i = i4 + 1;
            try {
                bArr[i4] = (byte) j2;
            } catch (IndexOutOfBoundsException e3) {
                e = e3;
                throw new zzen(i, i3, 1, e);
            }
        } else {
            int i6 = i2;
            long j3 = j;
            while ((j3 & (-128)) != 0) {
                tm60.h(bArr, i6, (byte) (((int) j3) | 128));
                j3 >>>= 7;
                i6++;
            }
            i = i6 + 1;
            tm60.h(bArr, i6, (byte) j3);
        }
        this.d = i;
    }
}
