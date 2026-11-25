package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e46 extends g46 {
    public final long b;

    public e46(long j) {
        this.b = j;
    }

    @Override // defpackage.g46
    public final x16 a() {
        return x16.ThirdPartyMutualConnections;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e46) && this.b == ((e46) obj).b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b);
    }

    public final String toString() {
        return d6e.j(this.b, "MutualConnectionsListConfig(userRemoteId=", ")");
    }
}
