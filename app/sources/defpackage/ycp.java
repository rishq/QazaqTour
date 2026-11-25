package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ycp {
    public final pm9 a;
    public final boolean b;

    public ycp(pm9 pm9Var, boolean z) {
        this.a = pm9Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ycp)) {
            return false;
        }
        ycp ycpVar = (ycp) obj;
        return this.a.equals(ycpVar.a) && this.b == ycpVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ParkDownloadUiAlertViewState(downloadIndicatorState=" + this.a + ", showDownloadIndicator=" + this.b + ")";
    }
}
