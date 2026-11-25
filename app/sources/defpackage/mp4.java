package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mp4 implements np4 {
    public final nnx a;
    public final String b;

    public mp4(nnx nnxVar, String str) {
        this.a = nnxVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mp4)) {
            return false;
        }
        mp4 mp4Var = (mp4) obj;
        return this.a.equals(mp4Var.a) && this.b.equals(mp4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ShowMiniUpsell(tier=" + this.a + ", upsellTriggerAnalyticsValue=" + this.b + ")";
    }
}
