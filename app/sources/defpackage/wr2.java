package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wr2 {
    public long a;
    public String b;
    public tq6 c;
    public uq6 d;
    public vq6 e;
    public yq6 f;
    public byte g;

    public final xr2 a() {
        String str;
        tq6 tq6Var;
        uq6 uq6Var;
        if (this.g == 1 && (str = this.b) != null && (tq6Var = this.c) != null && (uq6Var = this.d) != null) {
            return new xr2(this.a, str, tq6Var, uq6Var, this.e, this.f);
        }
        StringBuilder sb = new StringBuilder();
        if ((1 & this.g) == 0) {
            sb.append(" timestamp");
        }
        if (this.b == null) {
            sb.append(" type");
        }
        if (this.c == null) {
            sb.append(" app");
        }
        if (this.d == null) {
            sb.append(" device");
        }
        k530.f(rr4.o("Missing required properties:", sb));
        return null;
    }
}
