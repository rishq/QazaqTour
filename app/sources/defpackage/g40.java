package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g40 {
    public final long a;

    public /* synthetic */ g40(long j) {
        this.a = j;
    }

    public static final /* synthetic */ g40 a(long j) {
        return new g40(j);
    }

    public final /* synthetic */ long b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g40) {
            return this.a == ((g40) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.j(this.a, "TrailRemoteId(id=", ")");
    }
}
