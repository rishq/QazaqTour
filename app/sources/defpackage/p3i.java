package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p3i implements s3i {
    public final q3i a;
    public final q3i b;
    public final q3i c;
    public final q3i d;

    public p3i(q3i q3iVar, q3i q3iVar2, q3i q3iVar3, q3i q3iVar4) {
        this.a = q3iVar;
        this.b = q3iVar2;
        this.c = q3iVar3;
        this.d = q3iVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p3i)) {
            return false;
        }
        p3i p3iVar = (p3i) obj;
        return this.a.equals(p3iVar.a) && this.b.equals(p3iVar.b) && this.c.equals(p3iVar.c) && this.d.equals(p3iVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ClientUpsell(standard=" + this.a + ", trialEligible=" + this.b + ", promo=" + this.c + ", promoFallback=" + this.d + ")";
    }
}
