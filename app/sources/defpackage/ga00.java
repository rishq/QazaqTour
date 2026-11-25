package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ga00 {
    public final String a;
    public final String b;
    public final String c;

    public ga00(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ga00)) {
            return false;
        }
        ga00 ga00Var = (ga00) obj;
        return this.a.equals(ga00Var.a) && this.b.equals(ga00Var.b) && this.c.equals(ga00Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return u.p(rr4.w("TrailInfo(name=", this.a, ", slug=", this.b, ", id="), this.c, ")");
    }
}
