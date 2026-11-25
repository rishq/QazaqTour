package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ess {
    public final long a;

    public /* synthetic */ ess(long j) {
        this.a = j;
    }

    public static final /* synthetic */ ess a(long j) {
        return new ess(j);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ess) {
            return this.a == ((ess) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return d6e.j(this.a, "ReiMemberId(value=", ")");
    }
}
