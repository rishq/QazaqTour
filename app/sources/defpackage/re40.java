package defpackage;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class re40 implements Iterable, Serializable {
    public static final rc40 c = new rc40(ly40.b);
    public int b;

    static {
        int i = e340.a;
    }

    public static int l(int i, int i2) {
        if (((i2 - i) | i) >= 0) {
            return i;
        }
        if (i < 0) {
            wg3.m(fbu.f(i, "Beginning index larger than ending index: 0, "));
            return 0;
        }
        wg3.m(d6e.l("End index: ", i, i2, " >= "));
        return 0;
    }

    public abstract byte d(int i);

    public abstract byte f(int i);

    public final int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int iK = k();
        rc40 rc40Var = (rc40) this;
        Charset charset = ly40.a;
        int i2 = iK;
        for (int i3 = 0; i3 < iK; i3++) {
            i2 = (i2 * 31) + rc40Var.d[i3];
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

    public abstract int k();

    public final String toString() {
        String strConcat;
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int iK = k();
        if (k() <= 50) {
            strConcat = jl50.a(this);
        } else {
            rc40 rc40Var = (rc40) this;
            l(47, rc40Var.k());
            strConcat = jl50.a(new sa40(rc40Var.d, 47)).concat("...");
        }
        return u.p(u.s(iK, "<ByteString@", hexString, " size=", " contents=\""), strConcat, "\">");
    }
}
