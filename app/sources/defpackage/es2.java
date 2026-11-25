package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class es2 {
    public long a;
    public String b;
    public String c;
    public long d;
    public int e;
    public byte f;

    public final fs2 a() {
        String str;
        if (this.f == 7 && (str = this.b) != null) {
            return new fs2(str, this.a, this.d, this.c, this.e);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.f & 1) == 0) {
            sb.append(" pc");
        }
        if (this.b == null) {
            sb.append(" symbol");
        }
        if ((this.f & 2) == 0) {
            sb.append(" offset");
        }
        if ((this.f & 4) == 0) {
            sb.append(" importance");
        }
        k530.f(rr4.o("Missing required properties:", sb));
        return null;
    }
}
