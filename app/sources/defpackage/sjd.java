package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sjd {
    public final lcw a;
    public final Double b;
    public final Double c;
    public final Double d;

    public /* synthetic */ sjd(lcw lcwVar, Double d, Double d2, int i) {
        this((i & 1) != 0 ? lcw.Companion.getEMPTY() : lcwVar, (i & 2) != 0 ? null : d, (Double) null, (i & 8) != 0 ? null : d2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sjd)) {
            return false;
        }
        sjd sjdVar = (sjd) obj;
        return Intrinsics.f(this.a, sjdVar.a) && Intrinsics.f(this.b, sjdVar.b) && Intrinsics.f(this.c, sjdVar.c) && Intrinsics.f(this.d, sjdVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.c;
        int iHashCode3 = (iHashCode2 + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.d;
        return iHashCode3 + (d3 != null ? d3.hashCode() : 0);
    }

    public final String toString() {
        return "CameraPosition(location=" + this.a + ", bearing=" + this.b + ", pathPercentage=" + this.c + ", viewingAngle=" + this.d + ")";
    }

    public sjd(lcw lcwVar, Double d, Double d2, Double d3) {
        lcwVar.getClass();
        this.a = lcwVar;
        this.b = d;
        this.c = d2;
        this.d = d3;
    }
}
