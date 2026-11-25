package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yh00 extends gi00 {
    public final long d;
    public final oxe e;
    public final kpc f;
    public final uhj g;
    public final thj h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh00(long j, oxe oxeVar, kpc kpcVar, thj thjVar, int i) {
        super(3);
        oxeVar = (i & 2) != 0 ? oxe.UnknownCaller : oxeVar;
        kpcVar = (i & 4) != 0 ? ji00.b : kpcVar;
        uhj uhjVar = (i & 8) != 0 ? ei00.e : fi00.e;
        thjVar = (i & 16) != 0 ? ci00.c : thjVar;
        oxeVar.getClass();
        kpcVar.getClass();
        thjVar.getClass();
        this.d = j;
        this.e = oxeVar;
        this.f = kpcVar;
        this.g = uhjVar;
        this.h = thjVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yh00)) {
            return false;
        }
        yh00 yh00Var = (yh00) obj;
        return v30.b(this.d, yh00Var.d) && this.e == yh00Var.e && this.f.equals(yh00Var.f) && this.g.equals(yh00Var.g) && this.h.equals(yh00Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + (Long.hashCode(this.d) * 31)) * 31)) * 31)) * 31);
    }

    @Override // defpackage.x0
    public final String toString() {
        return "ByCanonicalId(id=" + v30.d(this.d) + ", trailCaller=" + this.e + ", detailLevel=" + this.f + ", useLocalFallBack=" + this.g + ", cacheComparison=" + this.h + ")";
    }
}
