package defpackage;

import com.google.android.gms.internal.ads.zzgvm;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class hh60 {
    public static final Logger b = Logger.getLogger(hh60.class.getName());
    public static final boolean c = cj60.e;
    public w030 a;

    public static int a(String str) {
        int length;
        try {
            length = ej60.c(str);
        } catch (dj60 unused) {
            length = str.getBytes(ai60.a).length;
        }
        return b(length) + length;
    }

    public static int b(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int c(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    public final void d(String str, dj60 dj60Var) throws zzgvm {
        b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dj60Var);
        byte[] bytes = str.getBytes(ai60.a);
        try {
            int length = bytes.length;
            s(length);
            h(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new zzgvm(e);
        }
    }

    public abstract void e(byte b2);

    public abstract void f(int i, boolean z);

    public abstract void g(int i, bh60 bh60Var);

    public abstract void h(byte[] bArr, int i, int i2);

    public abstract void i(int i, int i2);

    public abstract void j(int i);

    public abstract void k(int i, long j);

    public abstract void l(long j);

    public abstract void m(int i, int i2);

    public abstract void n(int i);

    public abstract void o(int i, rg60 rg60Var, xi60 xi60Var);

    public abstract void p(int i, String str);

    public abstract void q(int i, int i2);

    public abstract void r(int i, int i2);

    public abstract void s(int i);

    public abstract void t(int i, long j);

    public abstract void u(long j);
}
