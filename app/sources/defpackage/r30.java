package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r30 {
    public final long a;

    public /* synthetic */ r30(long j) {
        this.a = j;
    }

    public static final /* synthetic */ r30 a(long j) {
        return new r30(j);
    }

    public static final boolean b(long j, long j2) {
        return j == j2;
    }

    public static String c(long j) {
        return d6e.j(j, "CanonicalId(id=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r30) {
            return this.a == ((r30) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return c(this.a);
    }
}
