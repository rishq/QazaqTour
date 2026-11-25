package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tru implements zru {
    public final long a;
    public final long b;

    public tru(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tru)) {
            return false;
        }
        tru truVar = (tru) obj;
        return b40.c.m32equalsimpl0(this.a, truVar.a) && b40.a.m25equalsimpl0(this.b, truVar.b);
    }

    public final int hashCode() {
        return b40.a.m26hashCodeimpl(this.b) + (b40.c.m33hashCodeimpl(this.a) * 31);
    }

    public final String toString() {
        return u.k("MapDownloadClicked(mapLocalId=", b40.c.m34toStringimpl(this.a), ", mapRemoteId=", b40.a.m27toStringimpl(this.b), ")");
    }
}
