package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yru implements zru {
    public final long a;
    public final long b;

    public yru(long j, long j2) {
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yru)) {
            return false;
        }
        yru yruVar = (yru) obj;
        return b40.c.m32equalsimpl0(this.a, yruVar.a) && b40.a.m25equalsimpl0(this.b, yruVar.b);
    }

    public final int hashCode() {
        return b40.a.m26hashCodeimpl(this.b) + (b40.c.m33hashCodeimpl(this.a) * 31);
    }

    public final String toString() {
        return u.k("UserMapClicked(mapLocalId=", b40.c.m34toStringimpl(this.a), ", mapRemoteId=", b40.a.m27toStringimpl(this.b), ")");
    }
}
