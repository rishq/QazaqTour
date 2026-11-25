package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j220 {
    public final long a;

    public /* synthetic */ j220(long j) {
        this.a = j;
    }

    public static final /* synthetic */ j220 a(long j) {
        return new j220(j);
    }

    public static final boolean b(long j, long j2) {
        return j == j2;
    }

    public static String c(long j) {
        return d6e.j(j, "UserListLocalId(value=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof j220) {
            return this.a == ((j220) obj).a;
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
