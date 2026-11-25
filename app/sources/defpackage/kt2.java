package defpackage;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class kt2 implements qdi {
    public final mt2 a;
    public final pb2 b;
    public final int c;

    static {
        Comparator comparator = o42.d;
    }

    public kt2(mt2 mt2Var, pb2 pb2Var, int i) {
        if (mt2Var == null) {
            k530.j("Null spanContext");
            throw null;
        }
        this.a = mt2Var;
        this.b = pb2Var;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kt2)) {
            return false;
        }
        kt2 kt2Var = (kt2) obj;
        return this.a.equals(kt2Var.a) && this.b.equals(kt2Var.b) && this.c == kt2Var.c;
    }

    public final int hashCode() {
        return this.c ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImmutableLinkData{spanContext=");
        sb.append(this.a);
        sb.append(", attributes=");
        sb.append(this.b);
        sb.append(", totalAttributeCount=");
        return d6e.q(sb, "}", this.c);
    }
}
