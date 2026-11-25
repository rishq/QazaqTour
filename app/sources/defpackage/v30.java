package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class v30 {
    public static final u30 Companion = new u30();
    public final long a;

    public /* synthetic */ v30(long j) {
        this.a = j;
    }

    public static final /* synthetic */ v30 a(long j) {
        return new v30(j);
    }

    public static final boolean b(long j, long j2) {
        return j == j2;
    }

    public static int c(long j) {
        return Long.hashCode(j);
    }

    public static String d(long j) {
        return d6e.j(j, "CanonicalId(id=", ")");
    }

    public final /* synthetic */ long e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v30) {
            return this.a == ((v30) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d(this.a);
    }
}
