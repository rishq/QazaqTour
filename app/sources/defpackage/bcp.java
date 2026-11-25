package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bcp implements dcp {
    public final ntk a;

    public bcp(ntk ntkVar) {
        this.a = ntkVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bcp) && this.a.equals(((bcp) obj).a);
    }

    public final int hashCode() {
        return Double.hashCode(this.a.a);
    }

    public final String toString() {
        return "ShouldShowRemoveDialog(downloadSize=" + this.a + ")";
    }
}
