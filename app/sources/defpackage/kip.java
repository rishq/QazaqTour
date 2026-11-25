package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kip {
    public final Double a;
    public final Double b;
    public final tfg c;
    public final tfg d;

    public kip(Double d, Double d2, tfg tfgVar, tfg tfgVar2) {
        this.a = d;
        this.b = d2;
        this.c = tfgVar;
        this.d = tfgVar2;
    }

    public static kip a(kip kipVar, Double d, Double d2, tfg tfgVar, tfg tfgVar2, int i) {
        if ((i & 1) != 0) {
            d = kipVar.a;
        }
        if ((i & 2) != 0) {
            d2 = kipVar.b;
        }
        if ((i & 4) != 0) {
            tfgVar = kipVar.c;
        }
        if ((i & 8) != 0) {
            tfgVar2 = kipVar.d;
        }
        kipVar.getClass();
        return new kip(d, d2, tfgVar, tfgVar2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kip)) {
            return false;
        }
        kip kipVar = (kip) obj;
        return Intrinsics.f(this.a, kipVar.a) && Intrinsics.f(this.b, kipVar.b) && this.c.equals(kipVar.c) && this.d.equals(kipVar.d);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.b;
        return this.d.b.hashCode() + fbu.b((iHashCode + (d2 != null ? d2.hashCode() : 0)) * 31, 31, this.c.b);
    }

    public final String toString() {
        return "ParkPassportToolboxState(latitude=" + this.a + ", longitude=" + this.b + ", nationalParks=" + this.c + ", nationalParkStamps=" + this.d + ")";
    }
}
