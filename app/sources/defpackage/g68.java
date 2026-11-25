package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g68 implements fhm, sc0, b2a {
    public final quq b;
    public final quq c;
    public final jdv d;

    public g68(quq quqVar, quq quqVar2, jdv jdvVar) {
        quqVar.getClass();
        quqVar2.getClass();
        this.b = quqVar;
        this.c = quqVar2;
        this.d = jdvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g68)) {
            return false;
        }
        g68 g68Var = (g68) obj;
        return Intrinsics.f(this.b, g68Var.b) && Intrinsics.f(this.c, g68Var.c) && Intrinsics.f(this.d, g68Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + (this.b.hashCode() * 31)) * 31;
        jdv jdvVar = this.d;
        return iHashCode + (jdvVar == null ? 0 : jdvVar.hashCode());
    }

    public final String toString() {
        return "Polyline(data=" + this.b + ", route=" + this.c + ", focusedSegmentWindow=" + this.d + ")";
    }
}
