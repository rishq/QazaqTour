package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class bgy {
    public final cpy a;
    public final cpy b;

    public bgy(cpy cpyVar, cpy cpyVar2) {
        this.a = cpyVar;
        this.b = cpyVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bgy)) {
            return false;
        }
        bgy bgyVar = (bgy) obj;
        return this.a.equals(bgyVar.a) && this.b.equals(bgyVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TemperatureSubtext(high=" + this.a + ", low=" + this.b + ")";
    }
}
