package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l220 {
    public final long a;

    public /* synthetic */ l220(long j) {
        this.a = j;
    }

    public static final /* synthetic */ l220 a(long j) {
        return new l220(j);
    }

    public static final boolean b(long j, long j2) {
        return j == j2;
    }

    public static final boolean c(long j) {
        return j == 1000;
    }

    public static String d(long j) {
        return d6e.j(j, "UserListRemoteId(value=", ")");
    }

    public final /* synthetic */ long e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l220) {
            return this.a == ((l220) obj).a;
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
