package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nix {
    public final nnx a;
    public final bpy b;
    public final cpy c;
    public final cpy d;
    public final cpy e;
    public final tfg f;

    public nix(nnx nnxVar, bpy bpyVar, cpy cpyVar, cpy cpyVar2, cpy cpyVar3, tfg tfgVar) {
        nnxVar.getClass();
        this.a = nnxVar;
        this.b = bpyVar;
        this.c = cpyVar;
        this.d = cpyVar2;
        this.e = cpyVar3;
        this.f = tfgVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nix)) {
            return false;
        }
        nix nixVar = (nix) obj;
        return Intrinsics.f(this.a, nixVar.a) && this.b.equals(nixVar.b) && this.c.equals(nixVar.c) && this.d.equals(nixVar.d) && Intrinsics.f(this.e, nixVar.e) && this.f.equals(nixVar.f);
    }

    public final int hashCode() {
        int iB = rr4.b(this.d, rr4.b(this.c, d6e.a(this.b.a, this.a.hashCode() * 31, 31), 31), 31);
        cpy cpyVar = this.e;
        return this.f.b.hashCode() + ((iB + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SubscriptionBenefitsCardViewState(tier=");
        sb.append(this.a);
        sb.append(", plusBadgeText=");
        sb.append(this.b);
        sb.append(", title=");
        sh5.w(sb, this.c, ", ctaButtonCopy=", this.d, ", subCopy=");
        sb.append(this.e);
        sb.append(", features=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
