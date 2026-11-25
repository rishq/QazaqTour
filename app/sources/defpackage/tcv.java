package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tcv {
    public static final tcv b = new tcv(isg.H(new ecv[0]));
    public final tfg a;

    public tcv(tfg tfgVar) {
        this.a = tfgVar;
        tfgVar.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tcv) && this.a.equals(((tcv) obj).a);
    }

    public final int hashCode() {
        return this.a.b.hashCode();
    }

    public final String toString() {
        return cy3.j(this.a, "SegmentListViewState(segments=", ")");
    }
}
