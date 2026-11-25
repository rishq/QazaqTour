package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bzc implements dzc {
    public final azc a;
    public final cpy b;
    public final cpy c;
    public final boolean d;
    public final u8g e;
    public final u8g f;

    public bzc(azc azcVar, cpy cpyVar, cpy cpyVar2, boolean z, u8g u8gVar, u8g u8gVar2) {
        azcVar.getClass();
        cpyVar2.getClass();
        u8gVar.getClass();
        u8gVar2.getClass();
        this.a = azcVar;
        this.b = cpyVar;
        this.c = cpyVar2;
        this.d = z;
        this.e = u8gVar;
        this.f = u8gVar2;
    }

    @Override // defpackage.dzc
    public final cpy a() {
        return this.c;
    }

    @Override // defpackage.dzc
    public final boolean b() {
        return this.d;
    }

    @Override // defpackage.dzc
    public final u8g c() {
        return this.f;
    }

    @Override // defpackage.dzc
    public final u8g d() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bzc)) {
            return false;
        }
        bzc bzcVar = (bzc) obj;
        return this.a == bzcVar.a && Intrinsics.f(this.b, bzcVar.b) && Intrinsics.f(this.c, bzcVar.c) && this.d == bzcVar.d && Intrinsics.f(this.e, bzcVar.e) && Intrinsics.f(this.f, bzcVar.f);
    }

    @Override // defpackage.dzc
    public final cpy getLabel() {
        return this.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        cpy cpyVar = this.b;
        return this.f.hashCode() + ((this.e.hashCode() + jg3.b(rr4.b(this.c, (iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31, 31), 31, this.d)) * 31);
    }

    public final String toString() {
        return "ExploreFilter(id=" + this.a + ", label=" + this.b + ", onClickLabel=" + this.c + ", selected=" + this.d + ", startIconResource=" + this.e + ", endIconResource=" + this.f + ")";
    }

    public /* synthetic */ bzc(azc azcVar, apy apyVar, cpy cpyVar, u8g u8gVar) {
        this(azcVar, apyVar, cpyVar, false, u8gVar, t8g.a);
    }
}
