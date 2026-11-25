package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ai00 extends gi00 {
    public final String d;
    public final oxe e;
    public final kpc f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ai00(String str, oxe oxeVar, kpc kpcVar) {
        super(3);
        str.getClass();
        oxeVar.getClass();
        kpcVar.getClass();
        this.d = str;
        this.e = oxeVar;
        this.f = kpcVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ai00)) {
            return false;
        }
        ai00 ai00Var = (ai00) obj;
        return Intrinsics.f(this.d, ai00Var.d) && this.e == ai00Var.e && Intrinsics.f(this.f, ai00Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + (this.d.hashCode() * 31)) * 31);
    }

    @Override // defpackage.x0
    public final String toString() {
        return "BySlug(slug=" + eg4.V(this.d) + ", trailCaller=" + this.e + ", detailLevel=" + this.f + ")";
    }
}
