package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iob implements tob {
    public final boolean b;

    public /* synthetic */ iob(boolean z) {
        this.b = z;
    }

    public static final /* synthetic */ iob a(boolean z) {
        return new iob(z);
    }

    public final /* synthetic */ boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof iob) {
            return this.b == ((iob) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b);
    }

    public final String toString() {
        return rr4.n("OnlyPoisWithTrails(value=", ")", this.b);
    }
}
