package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i84 implements k84 {
    public final vyv a;
    public final gb4 b;

    public i84(vyv vyvVar, gb4 gb4Var) {
        this.a = vyvVar;
        this.b = gb4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i84)) {
            return false;
        }
        i84 i84Var = (i84) obj;
        return this.a.equals(i84Var.a) && this.b.equals(i84Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Capture(destination=" + this.a + ", carouselItem=" + this.b + ")";
    }
}
