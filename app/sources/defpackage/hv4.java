package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hv4 implements lv4 {
    public final c4w a;
    public final long b;

    public hv4(c4w c4wVar, long j) {
        this.a = c4wVar;
        this.b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hv4)) {
            return false;
        }
        hv4 hv4Var = (hv4) obj;
        return this.a.equals(hv4Var.a) && l220.b(this.b, hv4Var.b);
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ShowNativeShareSheet(shareableText=" + this.a + ", analyticsSourceId=" + l220.d(this.b) + ")";
    }
}
