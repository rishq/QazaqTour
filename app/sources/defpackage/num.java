package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class num {
    public final long a;
    public final apy b;
    public final tmq c;
    public final cpy d;

    public num(long j, apy apyVar, tmq tmqVar, uoy uoyVar) {
        this.a = j;
        this.b = apyVar;
        this.c = tmqVar;
        this.d = uoyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof num)) {
            return false;
        }
        num numVar = (num) obj;
        return gz1.a(this.a, numVar.a) && this.b.equals(numVar.b) && this.c.equals(numVar.c) && Intrinsics.f(this.d, numVar.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + cy3.b(Long.hashCode(this.a) * 31, 31, this.b.a)) * 31;
        cpy cpyVar = this.d;
        return iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode());
    }

    public final String toString() {
        return "NearbyPoiItem(id=" + gz1.b(this.a) + ", poiName=" + this.b + ", poiImage=" + this.c + ", description=" + this.d + ")";
    }
}
