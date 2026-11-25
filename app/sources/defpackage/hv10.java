package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hv10 {
    public final b2p a;
    public final bpy b;
    public final bpy c;

    public hv10(b2p b2pVar, bpy bpyVar, bpy bpyVar2) {
        b2pVar.getClass();
        this.a = b2pVar;
        this.b = bpyVar;
        this.c = bpyVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hv10)) {
            return false;
        }
        hv10 hv10Var = (hv10) obj;
        return Intrinsics.f(this.a, hv10Var.a) && this.b.equals(hv10Var.b) && this.c.equals(hv10Var.c);
    }

    public final int hashCode() {
        return Integer.hashCode(this.c.a) + d6e.a(this.b.a, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "UserDetailsNullStateData(painterImage=" + this.a + ", title=" + this.b + ", message=" + this.c + ")";
    }
}
