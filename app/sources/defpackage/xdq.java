package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xdq {
    public final bpy a;
    public final bpy b;
    public final bpy c;
    public final bpy d;
    public final bpy e;

    public xdq(int i, int i2, Integer num, Integer num2, Integer num3) {
        bpy bpyVar = new bpy(i);
        bpy bpyVar2 = new bpy(i2);
        bpy bpyVar3 = num != null ? new bpy(num.intValue()) : null;
        bpy bpyVar4 = num2 != null ? new bpy(num2.intValue()) : null;
        bpy bpyVar5 = num3 != null ? new bpy(num3.intValue()) : null;
        this.a = bpyVar;
        this.b = bpyVar2;
        this.c = bpyVar3;
        this.d = bpyVar4;
        this.e = bpyVar5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xdq)) {
            return false;
        }
        xdq xdqVar = (xdq) obj;
        return this.a.equals(xdqVar.a) && this.b.equals(xdqVar.b) && Intrinsics.f(this.c, xdqVar.c) && Intrinsics.f(this.d, xdqVar.d) && Intrinsics.f(this.e, xdqVar.e);
    }

    public final int hashCode() {
        int iA = d6e.a(this.b.a, Integer.hashCode(this.a.a) * 31, 31);
        bpy bpyVar = this.c;
        int iHashCode = (iA + (bpyVar == null ? 0 : Integer.hashCode(bpyVar.a))) * 31;
        bpy bpyVar2 = this.d;
        int iHashCode2 = (iHashCode + (bpyVar2 == null ? 0 : Integer.hashCode(bpyVar2.a))) * 31;
        bpy bpyVar3 = this.e;
        return iHashCode2 + (bpyVar3 != null ? Integer.hashCode(bpyVar3.a) : 0);
    }

    public final String toString() {
        return "PlanCardCtas(ctaText=" + this.a + ", ctaClickLabel=" + this.b + ", secondaryCtaText=" + this.c + ", secondaryCtaClickLabel=" + this.d + ", helperText=" + this.e + ")";
    }
}
