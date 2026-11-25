package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class iwg {
    public final ra2 a;
    public final String b;
    public final int c;

    public iwg(ra2 ra2Var, String str) {
        if (ra2Var == null) {
            k530.j("Null type");
            throw null;
        }
        this.a = ra2Var;
        this.b = str;
        this.c = ((ra2Var.hashCode() ^ 1000003) * 1000003) ^ str.hashCode();
    }

    public static iwg a(ra2 ra2Var, String str) {
        if (str == null) {
            str = "";
        }
        return new iwg(ra2Var, str);
    }

    public static void b(String str) {
        a(ra2.STRING, str);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof iwg)) {
            return false;
        }
        iwg iwgVar = (iwg) obj;
        return this.a.equals(iwgVar.a) && this.b.equals(iwgVar.b);
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        return this.b;
    }
}
