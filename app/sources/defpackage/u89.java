package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u89 implements v89 {
    public final apy a;
    public final cpy b;
    public final cpy c;

    public u89(apy apyVar, cpy cpyVar, bpy bpyVar) {
        this.a = apyVar;
        this.b = cpyVar;
        this.c = bpyVar;
    }

    @Override // defpackage.v89
    public final cpy a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u89)) {
            return false;
        }
        u89 u89Var = (u89) obj;
        return Intrinsics.f(this.a, u89Var.a) && Intrinsics.f(this.b, u89Var.b) && Intrinsics.f(this.c, u89Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.a.hashCode() * 31;
        cpy cpyVar = this.b;
        int iHashCode2 = (iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31;
        cpy cpyVar2 = this.c;
        return iHashCode2 + (cpyVar2 != null ? cpyVar2.hashCode() : 0);
    }

    public final String toString() {
        return "Label(text=" + this.a + ", visibleValueLabel=" + this.b + ", accessibleLabel=" + this.c + ")";
    }

    public /* synthetic */ u89(apy apyVar, apy apyVar2, int i) {
        this(apyVar, (i & 2) != 0 ? null : apyVar2, (bpy) null);
    }
}
