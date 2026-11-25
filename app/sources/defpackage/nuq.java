package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nuq {
    public final long a;
    public final cuq b;

    public nuq(long j, cuq cuqVar) {
        this.a = j;
        this.b = cuqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nuq)) {
            return false;
        }
        nuq nuqVar = (nuq) obj;
        return v30.b(this.a, nuqVar.a) && this.b.equals(nuqVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "PolylineModel(associatedTrailId=" + v30.d(this.a) + ", line=" + this.b + ")";
    }
}
