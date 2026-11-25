package defpackage;

import io.opentelemetry.api.trace.StatusCode;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nt2 implements e9x {
    public static final nt2 c = new nt2(StatusCode.OK, "");
    public static final nt2 d = new nt2(StatusCode.UNSET, "");
    public static final nt2 e = new nt2(StatusCode.ERROR, "");
    public final StatusCode a;
    public final String b;

    public nt2(StatusCode statusCode, String str) {
        if (statusCode == null) {
            k530.j("Null statusCode");
            throw null;
        }
        this.a = statusCode;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nt2)) {
            return false;
        }
        nt2 nt2Var = (nt2) obj;
        return this.a.equals(nt2Var.a) && this.b.equals(nt2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImmutableStatusData{statusCode=");
        sb.append(this.a);
        sb.append(", description=");
        return u.p(sb, this.b, "}");
    }
}
