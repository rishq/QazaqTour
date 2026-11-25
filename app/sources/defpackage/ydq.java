package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ydq {
    public final xdq a;
    public final vgc b;

    public ydq(xdq xdqVar, vgc vgcVar) {
        vgcVar.getClass();
        this.a = xdqVar;
        this.b = vgcVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ydq)) {
            return false;
        }
        ydq ydqVar = (ydq) obj;
        return this.a.equals(ydqVar.a) && Intrinsics.f(this.b, ydqVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PlanCardExpandedDetails(ctas=" + this.a + ", featureList=" + this.b + ")";
    }
}
