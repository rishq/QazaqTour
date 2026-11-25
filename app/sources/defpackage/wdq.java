package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wdq {
    public final nnx a;
    public final jeq b;
    public final i1r c;
    public final oa3 d;
    public final cpy e;
    public final boolean f;
    public final ydq g;
    public final String h;
    public final cpy i;

    public wdq(nnx nnxVar, jeq jeqVar, i1r i1rVar, oa3 oa3Var, cpy cpyVar, boolean z, ydq ydqVar, String str, cpy cpyVar2) {
        nnxVar.getClass();
        i1rVar.getClass();
        this.a = nnxVar;
        this.b = jeqVar;
        this.c = i1rVar;
        this.d = oa3Var;
        this.e = cpyVar;
        this.f = z;
        this.g = ydqVar;
        this.h = str;
        this.i = cpyVar2;
    }

    public final nnx a() {
        eeq eeqVar = eeq.a;
        jeq jeqVar = this.b;
        boolean zF = Intrinsics.f(jeqVar, eeqVar);
        nnx nnxVar = this.a;
        if (zF) {
            return nnxVar;
        }
        return Intrinsics.f(jeqVar, feq.a) ? mnx.INSTANCE : s7j.G(nnxVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wdq)) {
            return false;
        }
        wdq wdqVar = (wdq) obj;
        return Intrinsics.f(this.a, wdqVar.a) && Intrinsics.f(this.b, wdqVar.b) && this.c == wdqVar.c && Intrinsics.f(this.d, wdqVar.d) && Intrinsics.f(this.e, wdqVar.e) && this.f == wdqVar.f && Intrinsics.f(this.g, wdqVar.g) && Intrinsics.f(this.h, wdqVar.h) && Intrinsics.f(this.i, wdqVar.i);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31;
        cpy cpyVar = this.e;
        int iB = jg3.b((iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31, 31, this.f);
        ydq ydqVar = this.g;
        int iHashCode2 = (iB + (ydqVar == null ? 0 : ydqVar.hashCode())) * 31;
        String str = this.h;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        cpy cpyVar2 = this.i;
        return iHashCode3 + (cpyVar2 != null ? cpyVar2.hashCode() : 0);
    }

    public final String toString() {
        return "PlanCard(tier=" + this.a + ", status=" + this.b + ", badge=" + this.c + ", billDate=" + this.d + ", pricingText=" + this.e + ", isCurrentPlan=" + this.f + ", expandedDetails=" + this.g + ", productId=" + this.h + ", subscriptionSource=" + this.i + ")";
    }

    public /* synthetic */ wdq(nnx nnxVar, jeq jeqVar, i1r i1rVar, oa3 oa3Var, cpy cpyVar, boolean z, ydq ydqVar, bpy bpyVar, int i) {
        this(nnxVar, jeqVar, i1rVar, oa3Var, cpyVar, z, (i & 64) != 0 ? null : ydqVar, (String) null, (i & 256) != 0 ? null : bpyVar);
    }
}
