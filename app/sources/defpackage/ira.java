package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ira {
    public final long a;
    public final long b;
    public final wpa c;
    public final int d;
    public final upa e;
    public final long f;

    public ira(long j, long j2, wpa wpaVar, int i, upa upaVar, long j3) {
        wpaVar.getClass();
        this.a = j;
        this.b = j2;
        this.c = wpaVar;
        this.d = i;
        this.e = upaVar;
        this.f = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ira)) {
            return false;
        }
        ira iraVar = (ira) obj;
        return this.a == iraVar.a && this.b == iraVar.b && this.c == iraVar.c && this.d == iraVar.d && this.e.equals(iraVar.e) && this.f == iraVar.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + ((this.e.hashCode() + d6e.a(this.d, (this.c.hashCode() + u.b(Long.hashCode(this.a) * 31, 31, this.b)) * 31, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "EntityRouteDirections(_rowId=", ", canonicalMapId=");
        sbP.append(this.b);
        sbP.append(", direction=");
        sbP.append(this.c);
        sbP.append(", index=");
        sbP.append(this.d);
        sbP.append(", cue=");
        sbP.append(this.e);
        return hza.c(this.f, ", lastFetchedTimeSeconds=", ")", sbP);
    }
}
