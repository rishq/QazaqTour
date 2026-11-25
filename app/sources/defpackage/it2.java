package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class it2 {
    public final String a;
    public final pb2 b;
    public final long c;
    public final int d;

    public it2(int i, long j, pb2 pb2Var, String str) {
        if (str == null) {
            k530.j("Null name");
            throw null;
        }
        this.a = str;
        this.b = pb2Var;
        this.c = j;
        this.d = i;
    }

    public static it2 a(int i, long j, pb2 pb2Var, String str) {
        return new it2(i, j, pb2Var, str);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof it2)) {
            return false;
        }
        it2 it2Var = (it2) obj;
        return this.a.equals(it2Var.a) && this.b.equals(it2Var.b) && this.c == it2Var.c && this.d == it2Var.d;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        long j = this.c;
        return this.d ^ ((iHashCode ^ ((int) ((j >>> 32) ^ j))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImmutableEventData{name=");
        sb.append(this.a);
        sb.append(", attributes=");
        sb.append(this.b);
        sb.append(", epochNanos=");
        sb.append(this.c);
        sb.append(", totalAttributeCount=");
        return d6e.q(sb, "}", this.d);
    }
}
