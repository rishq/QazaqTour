package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b8e extends doj {
    public final long l;

    public b8e(long j) {
        this.l = j;
    }

    @Override // defpackage.doj
    public final long G() {
        return this.l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b8e) && this.l == ((b8e) obj).l;
    }

    public final int hashCode() {
        return Long.hashCode(this.l);
    }

    public final String toString() {
        return d6e.j(this.l, "CustomRouteEditor(remoteId=", ")");
    }
}
