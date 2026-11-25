package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class olo {
    public final long a;
    public final boolean b;
    public final String c;

    public olo(long j, String str, boolean z) {
        this.a = j;
        this.b = z;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof olo)) {
            return false;
        }
        olo oloVar = (olo) obj;
        long j = oloVar.a;
        int i = xty.b;
        return wu9.d(this.a, j) && this.b == oloVar.b && this.c.equals(oloVar.c);
    }

    public final int hashCode() {
        int i = xty.b;
        vu9 vu9Var = wu9.c;
        return this.c.hashCode() + jg3.b(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return u.p(sh5.r(this.b, "OverlayTimeScrubSelection(time=", xty.b(this.a), ", isInPlaybackMode=", ", periodId="), this.c, ")");
    }
}
