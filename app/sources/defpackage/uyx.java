package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class uyx {
    public final long a;
    public final long b;
    public final boolean c;

    public uyx(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uyx)) {
            return false;
        }
        uyx uyxVar = (uyx) obj;
        return this.a == uyxVar.a && this.b == uyxVar.b && this.c == uyxVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + u.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "SyncResult(lastSuccessfulSyncTimestamp=", ", lastSyncEndedTimestamp=");
        sbP.append(this.b);
        sbP.append(", lastSyncSuccessful=");
        sbP.append(this.c);
        sbP.append(")");
        return sbP.toString();
    }
}
