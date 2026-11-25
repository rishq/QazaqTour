package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class pu2 {
    public String a;
    public String b;
    public String c;
    public String d;
    public long e;
    public byte f;

    public final qu2 a() {
        if (this.f == 1 && this.a != null && this.b != null && this.c != null && this.d != null) {
            return new qu2(this.a, this.b, this.c, this.d, this.e);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" rolloutId");
        }
        if (this.b == null) {
            sb.append(" variantId");
        }
        if (this.c == null) {
            sb.append(" parameterKey");
        }
        if (this.d == null) {
            sb.append(" parameterValue");
        }
        if ((this.f & 1) == 0) {
            sb.append(" templateVersion");
        }
        k530.f(rr4.o("Missing required properties:", sb));
        return null;
    }

    public final void b(String str) {
        if (str != null) {
            this.c = str;
        } else {
            k530.j("Null parameterKey");
        }
    }

    public final void c(String str) {
        this.d = str;
    }

    public final void d(String str) {
        if (str != null) {
            this.a = str;
        } else {
            k530.j("Null rolloutId");
        }
    }

    public final void e(long j) {
        this.e = j;
        this.f = (byte) (this.f | 1);
    }

    public final void f(String str) {
        if (str != null) {
            this.b = str;
        } else {
            k530.j("Null variantId");
        }
    }
}
