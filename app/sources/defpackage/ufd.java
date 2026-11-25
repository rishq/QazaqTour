package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ufd {
    public final rfd a;
    public znk b;
    public jdq c;
    public znk d;
    public jdq e;
    public gug f;
    public gug g;

    public ufd(rfd rfdVar) {
        this.a = rfdVar;
    }

    public final gug a(int i, int i2, boolean z) {
        int i3 = tfd.a[this.a.ordinal()];
        if (i3 == 1 || i3 == 2) {
            return null;
        }
        if (i3 == 3) {
            if (z) {
                return this.f;
            }
            return null;
        }
        if (i3 != 4) {
            k530.a();
            return null;
        }
        if (z) {
            return this.f;
        }
        if (i + 1 < 0 || i2 < 0) {
            return null;
        }
        return this.g;
    }

    public final void b(znk znkVar, znk znkVar2, long j) {
        long jW = uq50.w(j, rvh.Horizontal);
        if (znkVar != null) {
            int iG = znkVar.G(b96.g(jW));
            this.f = new gug(gug.a(iG, znkVar.B(iG)));
            this.b = znkVar instanceof znk ? znkVar : null;
            this.c = null;
        }
        if (znkVar2 != null) {
            int iG2 = znkVar2.G(b96.g(jW));
            this.g = new gug(gug.a(iG2, znkVar2.B(iG2)));
            this.d = znkVar2 instanceof znk ? znkVar2 : null;
            this.e = null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ufd) && this.a == ((ufd) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(0) + d6e.a(0, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "FlowLayoutOverflowState(type=" + this.a + ", minLinesToShowCollapse=0, minCrossAxisSizeToShowCollapse=0)";
    }
}
