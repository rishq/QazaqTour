package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ivk {
    public final nnx a;
    public final hvk b;
    public final hvk c;
    public final hvk d;

    public ivk(nnx nnxVar, hvk hvkVar, hvk hvkVar2, hvk hvkVar3) {
        this.a = nnxVar;
        this.b = hvkVar;
        this.c = hvkVar2;
        this.d = hvkVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ivk)) {
            return false;
        }
        ivk ivkVar = (ivk) obj;
        return this.a.equals(ivkVar.a) && this.b.equals(ivkVar.b) && this.c.equals(ivkVar.c) && this.d.equals(ivkVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Payload(tier=" + this.a + ", fullPrice=" + this.b + ", trialEligible=" + this.c + ", promo=" + this.d + ")";
    }
}
