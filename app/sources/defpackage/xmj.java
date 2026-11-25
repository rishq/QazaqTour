package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xmj implements ymj {
    public final sw0 a;

    public xmj(sw0 sw0Var) {
        sw0Var.getClass();
        this.a = sw0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xmj) && this.a == ((xmj) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "StartDownload(trailDownloadLocation=" + this.a + ")";
    }
}
