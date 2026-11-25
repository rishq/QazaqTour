package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wg4 {
    public final z8v a;
    public final bpy b;
    public final tfg c;
    public final boolean d;
    public final mom e;

    public wg4(z8v z8vVar, bpy bpyVar, tfg tfgVar, boolean z, mom momVar) {
        z8vVar.getClass();
        this.a = z8vVar;
        this.b = bpyVar;
        this.c = tfgVar;
        this.d = z;
        this.e = momVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wg4)) {
            return false;
        }
        wg4 wg4Var = (wg4) obj;
        return this.a == wg4Var.a && this.b.equals(wg4Var.b) && this.c.equals(wg4Var.c) && this.d == wg4Var.d && Intrinsics.f(this.e, wg4Var.e);
    }

    public final int hashCode() {
        int iB = jg3.b(fbu.b(d6e.a(this.b.a, this.a.hashCode() * 31, 31), 31, this.c.b), 31, this.d);
        mom momVar = this.e;
        return iB + (momVar == null ? 0 : momVar.hashCode());
    }

    public final String toString() {
        return "ChangeRouteSectionViewState(type=" + this.a + ", title=" + this.b + ", rows=" + this.c + ", showsShowAll=" + this.d + ", upsell=" + this.e + ")";
    }
}
