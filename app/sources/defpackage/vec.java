package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vec implements aa3, w54, kjf {
    public final nnx b;
    public final bpy c;
    public final cpy d;
    public final bpy e;
    public final List f;
    public final gfc g;

    public vec(nnx nnxVar, bpy bpyVar, cpy cpyVar, bpy bpyVar2, List list, gfc gfcVar) {
        nnxVar.getClass();
        list.getClass();
        this.b = nnxVar;
        this.c = bpyVar;
        this.d = cpyVar;
        this.e = bpyVar2;
        this.f = list;
        this.g = gfcVar;
    }

    @Override // defpackage.aa3
    public final cpy a() {
        return this.e;
    }

    @Override // defpackage.kjf
    public final gfc c() {
        return this.g;
    }

    @Override // defpackage.w54
    public final cpy d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vec)) {
            return false;
        }
        vec vecVar = (vec) obj;
        return Intrinsics.f(this.b, vecVar.b) && this.c.equals(vecVar.c) && Intrinsics.f(this.d, vecVar.d) && this.e.equals(vecVar.e) && Intrinsics.f(this.f, vecVar.f) && this.g.equals(vecVar.g);
    }

    @Override // defpackage.aa3
    public final List g() {
        return this.f;
    }

    @Override // defpackage.aa3
    public final cpy getTitle() {
        return this.c;
    }

    @Override // defpackage.aa3
    public final nnx h() {
        return this.b;
    }

    public final int hashCode() {
        int iA = d6e.a(this.c.a, this.b.hashCode() * 31, 31);
        cpy cpyVar = this.d;
        return this.g.hashCode() + fbu.b(d6e.a(this.e.a, (iA + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31, 31), 31, this.f);
    }

    public final String toString() {
        return "ViewState(premiumTier=" + this.b + ", title=" + this.c + ", optionalToutText=" + this.d + ", subtitle=" + this.e + ", featureSections=" + this.f + ", stickyFooter=" + this.g + ")";
    }
}
