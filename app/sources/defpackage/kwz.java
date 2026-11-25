package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kwz implements lwz {
    public final long a;
    public final dyz b;

    public kwz(long j, dyz dyzVar) {
        dyzVar.getClass();
        this.a = j;
        this.b = dyzVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kwz)) {
            return false;
        }
        kwz kwzVar = (kwz) obj;
        return v30.b(this.a, kwzVar.a) && this.b == kwzVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Visible(trailRemoteId=" + v30.d(this.a) + ", source=" + this.b + ")";
    }
}
