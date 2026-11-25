package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uvz implements vvz {
    public final cpy a;
    public final bpy b;
    public final cpy c;
    public final tfg d;
    public final cpy e;
    public final boolean f;
    public final f5w g;
    public final c5w h;

    public uvz(cpy cpyVar, bpy bpyVar, cpy cpyVar2, tfg tfgVar, cpy cpyVar3, boolean z, f5w f5wVar, c5w c5wVar) {
        tfgVar.getClass();
        this.a = cpyVar;
        this.b = bpyVar;
        this.c = cpyVar2;
        this.d = tfgVar;
        this.e = cpyVar3;
        this.f = z;
        this.g = f5wVar;
        this.h = c5wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uvz)) {
            return false;
        }
        uvz uvzVar = (uvz) obj;
        return this.a.equals(uvzVar.a) && this.b.equals(uvzVar.b) && this.c.equals(uvzVar.c) && Intrinsics.f(this.d, uvzVar.d) && Intrinsics.f(this.e, uvzVar.e) && this.f == uvzVar.f && Intrinsics.f(this.g, uvzVar.g) && Intrinsics.f(this.h, uvzVar.h);
    }

    public final int hashCode() {
        int iB = fbu.b(rr4.b(this.c, d6e.a(this.b.a, this.a.hashCode() * 31, 31), 31), 31, this.d.b);
        cpy cpyVar = this.e;
        int iB2 = jg3.b((iB + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31, 31, this.f);
        f5w f5wVar = this.g;
        int iHashCode = (iB2 + (f5wVar == null ? 0 : f5wVar.hashCode())) * 31;
        c5w c5wVar = this.h;
        return iHashCode + (c5wVar != null ? Integer.hashCode(c5wVar.a.a) : 0);
    }

    public final String toString() {
        return "Ready(headline=" + this.a + ", subtext=" + this.b + ", ctaText=" + this.c + ", features=" + this.d + ", pricingSubtext=" + this.e + ", showCancelInSettings=" + this.f + ", timeline=" + this.g + ", limitedTimeBadge=" + this.h + ")";
    }
}
