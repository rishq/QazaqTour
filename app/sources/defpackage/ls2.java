package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ls2 {
    public ns2 a;
    public String b;
    public String c;
    public long d;
    public byte e;

    public final ms2 a() {
        ns2 ns2Var;
        String str;
        String str2;
        if (this.e == 1 && (ns2Var = this.a) != null && (str = this.b) != null && (str2 = this.c) != null) {
            return new ms2(ns2Var, str, str2, this.d);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" rolloutVariant");
        }
        if (this.b == null) {
            sb.append(" parameterKey");
        }
        if (this.c == null) {
            sb.append(" parameterValue");
        }
        if ((this.e & 1) == 0) {
            sb.append(" templateVersion");
        }
        k530.f(rr4.o("Missing required properties:", sb));
        return null;
    }

    public final void b(String str) {
        if (str != null) {
            this.b = str;
        } else {
            k530.j("Null parameterKey");
        }
    }

    public final void c(long j) {
        this.d = j;
        this.e = (byte) (this.e | 1);
    }
}
