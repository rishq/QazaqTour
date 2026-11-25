package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e92 {
    public final long a;

    public static String a(long j) {
        return d6e.j(j, "AttachMapRemoteId(value=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e92) {
            return this.a == ((e92) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return a(this.a);
    }
}
