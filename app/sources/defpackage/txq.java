package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class txq implements vxq {
    public final wm9 a;
    public final nxq b = lxq.a;

    public txq(wm9 wm9Var) {
        this.a = wm9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof txq)) {
            return false;
        }
        txq txqVar = (txq) obj;
        return this.a.equals(txqVar.a) && this.b.equals(txqVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Download(downloadButtonViewState=" + this.a + ", action=" + this.b + ")";
    }
}
