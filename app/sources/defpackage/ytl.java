package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class ytl extends cul {
    public static final xtl Companion = new xtl();
    public final long b;

    public /* synthetic */ ytl(int i, long j) {
        if (1 == (i & 1)) {
            this.b = j;
        } else {
            waj.j0(i, 1, wtl.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ytl) && this.b == ((ytl) obj).b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b);
    }

    public final String toString() {
        return d6e.j(this.b, "Id(trailId=", ")");
    }

    public ytl(long j) {
        this.b = j;
    }
}
