package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q6p {
    public final long a;

    public /* synthetic */ q6p(long j) {
        this.a = j;
    }

    public static final /* synthetic */ q6p a(long j) {
        return new q6p(j);
    }

    public static final boolean b(long j, long j2) {
        return j == j2;
    }

    public static int c(long j) {
        return Long.hashCode(j);
    }

    public static String d(long j) {
        return d6e.j(j, "ParkCanonicalId(value=", ")");
    }

    public final /* synthetic */ long e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q6p) {
            return this.a == ((q6p) obj).a;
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
