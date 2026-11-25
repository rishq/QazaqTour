package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rec implements aa3, kjf {
    public final nnx b;
    public final bpy c;
    public final bpy d;
    public final List e;
    public final gfc f;

    public rec(nnx nnxVar, bpy bpyVar, bpy bpyVar2, List list, gfc gfcVar) {
        nnxVar.getClass();
        list.getClass();
        this.b = nnxVar;
        this.c = bpyVar;
        this.d = bpyVar2;
        this.e = list;
        this.f = gfcVar;
    }

    @Override // defpackage.aa3
    public final cpy a() {
        return this.d;
    }

    @Override // defpackage.kjf
    public final gfc c() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rec)) {
            return false;
        }
        rec recVar = (rec) obj;
        return Intrinsics.f(this.b, recVar.b) && this.c.equals(recVar.c) && this.d.equals(recVar.d) && Intrinsics.f(this.e, recVar.e) && this.f.equals(recVar.f);
    }

    @Override // defpackage.aa3
    public final List g() {
        return this.e;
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
        return this.f.hashCode() + fbu.b(d6e.a(this.d.a, d6e.a(this.c.a, this.b.hashCode() * 31, 31), 31), 31, this.e);
    }

    public final String toString() {
        return "ViewState(premiumTier=" + this.b + ", title=" + this.c + ", subtitle=" + this.d + ", featureSections=" + this.e + ", stickyFooter=" + this.f + ")";
    }
}
