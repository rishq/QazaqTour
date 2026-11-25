package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k4l {
    public final long a;
    public final apy b;
    public final cpy c;
    public final cpy d;
    public final uoy e;
    public final tmq f;

    public k4l(long j, apy apyVar, apy apyVar2, apy apyVar3, uoy uoyVar, tmq tmqVar) {
        this.a = j;
        this.b = apyVar;
        this.c = apyVar2;
        this.d = apyVar3;
        this.e = uoyVar;
        this.f = tmqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k4l)) {
            return false;
        }
        k4l k4lVar = (k4l) obj;
        return gz1.a(this.a, k4lVar.a) && this.b.equals(k4lVar.b) && Intrinsics.f(this.c, k4lVar.c) && Intrinsics.f(this.d, k4lVar.d) && this.e.equals(k4lVar.e) && this.f.equals(k4lVar.f);
    }

    public final int hashCode() {
        int iB = cy3.b(Long.hashCode(this.a) * 31, 31, this.b.a);
        cpy cpyVar = this.c;
        int iHashCode = (iB + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31;
        cpy cpyVar2 = this.d;
        return this.f.hashCode() + ((this.e.hashCode() + ((iHashCode + (cpyVar2 != null ? cpyVar2.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        String strB = gz1.b(this.a);
        StringBuilder sb = new StringBuilder("MiniCardPoiItem(id=");
        sb.append(strB);
        sb.append(", poiName=");
        sb.append(this.b);
        sb.append(", poiTypeLabel=");
        sh5.w(sb, this.c, ", poiLocation=", this.d, ", elevationAndDistance=");
        sb.append(this.e);
        sb.append(", poiImage=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
