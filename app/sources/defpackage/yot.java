package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yot {
    public final bpy a;
    public final bpy b;
    public final bpy c;
    public final x8g d;
    public final cpy e;
    public final cpy f;

    public yot(bpy bpyVar, bpy bpyVar2, bpy bpyVar3, x8g x8gVar, bpy bpyVar4, bpy bpyVar5) {
        this.a = bpyVar;
        this.b = bpyVar2;
        this.c = bpyVar3;
        this.d = x8gVar;
        this.e = bpyVar4;
        this.f = bpyVar5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yot)) {
            return false;
        }
        yot yotVar = (yot) obj;
        return this.a.equals(yotVar.a) && this.b.equals(yotVar.b) && this.c.equals(yotVar.c) && this.d.equals(yotVar.d) && Intrinsics.f(this.e, yotVar.e) && Intrinsics.f(this.f, yotVar.f);
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + d6e.a(this.c.a, d6e.a(this.b.a, Integer.hashCode(this.a.a) * 31, 31), 31)) * 31;
        cpy cpyVar = this.e;
        int iHashCode2 = (iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31;
        cpy cpyVar2 = this.f;
        return iHashCode2 + (cpyVar2 != null ? cpyVar2.hashCode() : 0);
    }

    public final String toString() {
        return "ReviewSearchResultsNullStateViewState(title=" + this.a + ", description=" + this.b + ", primaryButtonText=" + this.c + ", illustration=" + this.d + ", secondaryButtonText=" + this.e + ", disclaimer=" + this.f + ")";
    }
}
