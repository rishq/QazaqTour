package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ndi implements pdi {
    public final eny a;

    public /* synthetic */ ndi(eny enyVar) {
        this.a = enyVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ndi) {
            return this.a.equals(((ndi) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Resolved(layoutResult=" + this.a + ")";
    }
}
