package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class i0g {
    public final u94 a;
    public final vfx b;
    public final gh5 c;

    public i0g(u94 u94Var, vfx vfxVar, gh5 gh5Var) {
        u94Var.getClass();
        vfxVar.getClass();
        this.a = u94Var;
        this.b = vfxVar;
        this.c = gh5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i0g) {
            i0g i0gVar = (i0g) obj;
            return this.a == i0gVar.a && Intrinsics.f(this.b, i0gVar.b) && this.c == i0gVar.c;
        }
        return false;
    }

    public final int hashCode() {
        return o2o.m.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Props(cornerType=" + this.a + ", backgroundColor=" + this.b + ", imageZone=" + this.c + ", detailZone=" + o2o.m + ")";
    }
}
