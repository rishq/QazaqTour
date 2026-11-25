package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o48 {
    public final cpy a;
    public final float b;

    public o48(float f, cpy cpyVar) {
        this.a = cpyVar;
        this.b = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o48)) {
            return false;
        }
        o48 o48Var = (o48) obj;
        return this.a.equals(o48Var.a) && Float.compare(this.b, o48Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DailyOverlayAqiViewState(airQualityStatus=" + this.a + ", currentAqi=" + this.b + ")";
    }
}
