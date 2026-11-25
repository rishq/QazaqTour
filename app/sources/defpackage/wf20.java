package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wf20 {
    public final u94 a;
    public final vfx b;
    public final gh5 c;
    public final gh5 d;

    public wf20(u94 u94Var, vfx vfxVar, gh5 gh5Var, gh5 gh5Var2) {
        u94Var.getClass();
        vfxVar.getClass();
        this.a = u94Var;
        this.b = vfxVar;
        this.c = gh5Var;
        this.d = gh5Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wf20) {
            wf20 wf20Var = (wf20) obj;
            return this.a == wf20Var.a && Intrinsics.f(this.b, wf20Var.b) && this.c == wf20Var.c && this.d == wf20Var.d;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Props(cornerType=" + this.a + ", backgroundColor=" + this.b + ", imageZone=" + this.c + ", detailZone=" + this.d + ")";
    }
}
