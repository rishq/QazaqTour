package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b9p implements h9p {
    public final long a;
    public final vn9 b;
    public final boolean c;
    public final Integer d;
    public final Double e;
    public final i1r f;

    public b9p(long j, vn9 vn9Var, boolean z, Integer num, Double d, i1r i1rVar) {
        vn9Var.getClass();
        i1rVar.getClass();
        this.a = j;
        this.b = vn9Var;
        this.c = z;
        this.d = num;
        this.e = d;
        this.f = i1rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b9p)) {
            return false;
        }
        b9p b9pVar = (b9p) obj;
        return q6p.b(this.a, b9pVar.a) && Intrinsics.f(this.b, b9pVar.b) && this.c == b9pVar.c && Intrinsics.f(this.d, b9pVar.d) && Intrinsics.f(this.e, b9pVar.e) && this.f == b9pVar.f;
    }

    public final int hashCode() {
        int iB = jg3.b((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31, 31, this.c);
        Integer num = this.d;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Double d = this.e;
        return this.f.hashCode() + ((iHashCode + (d != null ? d.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "LowCellService(parkId=" + q6p.d(this.a) + ", downloadState=" + this.b + ", isDownloadEnabled=" + this.c + ", trailCount=" + this.d + ", downloadSizeMb=" + this.e + ", premiumBadge=" + this.f + ")";
    }
}
