package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xru implements zru {
    public final long a;
    public final long b;
    public final long c;

    public xru(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xru)) {
            return false;
        }
        xru xruVar = (xru) obj;
        return v30.b(this.a, xruVar.a) && b40.c.m32equalsimpl0(this.b, xruVar.b) && b40.a.m25equalsimpl0(this.c, xruVar.c);
    }

    public final int hashCode() {
        return b40.a.m26hashCodeimpl(this.c) + ((b40.c.m33hashCodeimpl(this.b) + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        String strD = v30.d(this.a);
        String strM34toStringimpl = b40.c.m34toStringimpl(this.b);
        return u.p(rr4.w("TrailDownloadClicked(trailId=", strD, ", mapLocalId=", strM34toStringimpl, ", mapRemoteId="), b40.a.m27toStringimpl(this.c), ")");
    }
}
