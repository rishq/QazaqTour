package defpackage;

import java.math.BigInteger;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class e960 extends mj60 {
    public String e;
    public String f;
    public int g;
    public String h;
    public long i;
    public long j;
    public List k;
    public String l;
    public int m;
    public String n;
    public String o;
    public String p;
    public long q;
    public String r;

    @Override // defpackage.mj60
    public final boolean a2() {
        return true;
    }

    public final String b2() {
        Y1();
        cn1.x(this.e);
        return this.e;
    }

    public final String c2() {
        S1();
        Y1();
        cn1.x(this.n);
        return this.n;
    }

    public final void d2() {
        String str;
        S1();
        if (K1().e2().i(xp60.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            Q1().h3().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            j().o.b("Analytics Storage consent is not granted");
            str = null;
        }
        j().o.b("Resetting session stitching token to ".concat(str == null ? "null" : "not null"));
        this.p = str;
        ((ln60) this.c).o.getClass();
        this.q = System.currentTimeMillis();
    }
}
