package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bot {
    public final long a;

    public static boolean a(long j, Object obj) {
        return (obj instanceof bot) && j == ((bot) obj).a;
    }

    public static String b(long j) {
        return d6e.j(j, "ReviewRemoteId(value=", ")");
    }

    public final boolean equals(Object obj) {
        return a(this.a, obj);
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return b(this.a);
    }
}
