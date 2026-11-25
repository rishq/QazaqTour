package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rnb implements tob {
    public final boolean b;

    public /* synthetic */ rnb(boolean z) {
        this.b = z;
    }

    public static final /* synthetic */ rnb a(boolean z) {
        return new rnb(z);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rnb) {
            return this.b == ((rnb) obj).b;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b);
    }

    public final String toString() {
        return rr4.n("Closed(value=", ")", this.b);
    }
}
