package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qzv extends k0w {
    public final vyv a;
    public final gb4 b;

    public qzv(vyv vyvVar, gb4 gb4Var) {
        this.a = vyvVar;
        this.b = gb4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qzv)) {
            return false;
        }
        qzv qzvVar = (qzv) obj;
        return this.a.equals(qzvVar.a) && this.b.equals(qzvVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CaptureOverlay(destination=" + this.a + ", carouselItem=" + this.b + ")";
    }
}
