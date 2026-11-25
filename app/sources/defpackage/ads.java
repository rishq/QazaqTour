package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ads extends hds {
    public final long a;
    public final mjt b;
    public final qr0 c;

    public ads(long j, mjt mjtVar, qr0 qr0Var) {
        mjtVar.getClass();
        this.a = j;
        this.b = mjtVar;
        this.c = qr0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ads)) {
            return false;
        }
        ads adsVar = (ads) obj;
        return this.a == adsVar.a && this.b == adsVar.b && this.c == adsVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "OnEditReviewBottomSheetEvent(trailId=" + this.a + ", reviewFlowType=" + this.b + ", reviewSource=" + this.c + ")";
    }
}
