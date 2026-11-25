package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ju6 {
    public final boolean a;
    public final s0k b;

    public ju6(boolean z, s0k s0kVar) {
        this.a = z;
        this.b = s0kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ju6)) {
            return false;
        }
        ju6 ju6Var = (ju6) obj;
        return this.a == ju6Var.a && this.b.equals(ju6Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "MapLayerDownloadStatus(alreadyExisted=" + this.a + ", mapLayerDownload=" + this.b + ")";
    }
}
