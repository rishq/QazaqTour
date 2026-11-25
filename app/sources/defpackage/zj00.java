package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zj00 {
    public final bpy a;
    public final bpy b;
    public final cpy c;

    public zj00(bpy bpyVar, bpy bpyVar2, bpy bpyVar3) {
        this.a = bpyVar;
        this.b = bpyVar2;
        this.c = bpyVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zj00)) {
            return false;
        }
        zj00 zj00Var = (zj00) obj;
        return this.a.equals(zj00Var.a) && this.b.equals(zj00Var.b) && Intrinsics.f(this.c, zj00Var.c);
    }

    public final int hashCode() {
        int iA = d6e.a(this.b.a, Integer.hashCode(this.a.a) * 31, 31);
        cpy cpyVar = this.c;
        return iA + (cpyVar == null ? 0 : cpyVar.hashCode());
    }

    public final String toString() {
        return "TrailShareHeaderViewState(title=" + this.a + ", loadingSubtitle=" + this.b + ", subtitleOverride=" + this.c + ")";
    }
}
