package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iab implements kab {
    public final String a;
    public final cpy b;
    public final cpy c;
    public final cpy d;
    public final float e;
    public final pr4 f;
    public final int g;
    public final i1r h;
    public final boolean i;
    public final int j;

    public /* synthetic */ iab(String str, bpy bpyVar, bpy bpyVar2, cpy cpyVar, float f, or4 or4Var, int i, int i2, int i3) {
        this(str, bpyVar, (i3 & 4) != 0 ? null : bpyVar2, cpyVar, f, or4Var, i, null, (i3 & 256) == 0, i2);
    }

    @Override // defpackage.kab
    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iab)) {
            return false;
        }
        iab iabVar = (iab) obj;
        return Intrinsics.f(this.a, iabVar.a) && Intrinsics.f(this.b, iabVar.b) && Intrinsics.f(this.c, iabVar.c) && Intrinsics.f(this.d, iabVar.d) && Float.compare(this.e, iabVar.e) == 0 && Intrinsics.f(this.f, iabVar.f) && this.g == iabVar.g && this.h == iabVar.h && this.i == iabVar.i && this.j == iabVar.j;
    }

    @Override // defpackage.kab
    public final cpy getTitle() {
        return this.b;
    }

    public final int hashCode() {
        int iB = rr4.b(this.b, this.a.hashCode() * 31, 31);
        cpy cpyVar = this.c;
        int iA = d6e.a(this.g, (this.f.hashCode() + h18.b(rr4.b(this.d, (iB + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31, 31), this.e, 31)) * 31, 31);
        i1r i1rVar = this.h;
        return Integer.hashCode(this.j) + jg3.b((iA + (i1rVar != null ? i1rVar.hashCode() : 0)) * 31, 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SingleSlider(sectionId=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", subtitle=");
        sh5.w(sb, this.c, ", valueLabel=", this.d, ", currentValue=");
        sb.append(this.e);
        sb.append(", valueRange=");
        sb.append(this.f);
        sb.append(", steps=");
        sb.append(this.g);
        sb.append(", premiumBadge=");
        sb.append(this.h);
        sb.append(", hasStarIcon=");
        sb.append(this.i);
        sb.append(", sliderViewKey=");
        sb.append(this.j);
        sb.append(")");
        return sb.toString();
    }

    public iab(String str, cpy cpyVar, cpy cpyVar2, cpy cpyVar3, float f, pr4 pr4Var, int i, i1r i1rVar, boolean z, int i2) {
        str.getClass();
        cpyVar.getClass();
        pr4Var.getClass();
        this.a = str;
        this.b = cpyVar;
        this.c = cpyVar2;
        this.d = cpyVar3;
        this.e = f;
        this.f = pr4Var;
        this.g = i;
        this.h = i1rVar;
        this.i = z;
        this.j = i2;
    }
}
