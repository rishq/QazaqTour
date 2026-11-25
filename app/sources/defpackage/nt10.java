package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nt10 {
    public final boolean a;
    public final long b;

    public nt10(boolean z, long j) {
        this.a = z;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nt10)) {
            return false;
        }
        nt10 nt10Var = (nt10) obj;
        return this.a == nt10Var.a && h0t.a(this.b, nt10Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "UserDetailAnalyticsContext(ownedByUser=" + this.a + ", remoteUserId=" + String.valueOf(this.b) + ")";
    }
}
