package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class er10 {
    public static final dr10 Companion = new dr10();
    public final long a;

    public /* synthetic */ er10(long j) {
        this.a = j;
    }

    public static String a(long j) {
        return d6e.j(j, "UserRemoteId(value=", ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof er10) {
            return this.a == ((er10) obj).a;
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
