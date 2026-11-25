package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ibs implements jbs {
    public final boolean a;
    public final i1r b;

    public ibs(i1r i1rVar, boolean z) {
        this.a = z;
        this.b = i1rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ibs)) {
            return false;
        }
        ibs ibsVar = (ibs) obj;
        return this.a == ibsVar.a && this.b == ibsVar.b;
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        i1r i1rVar = this.b;
        return iHashCode + (i1rVar == null ? 0 : i1rVar.hashCode());
    }

    public final String toString() {
        return "OfflineToast(isVisible=" + this.a + ", userTierBadge=" + this.b + ")";
    }
}
