package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class prz implements rrz {
    public final long a;
    public final lqq b;

    public prz(long j, lqq lqqVar) {
        lqqVar.getClass();
        this.a = j;
        this.b = lqqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof prz)) {
            return false;
        }
        prz przVar = (prz) obj;
        return this.a == przVar.a && this.b == przVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "PoiClick(poiId=" + this.a + ", poiType=" + this.b + ")";
    }
}
