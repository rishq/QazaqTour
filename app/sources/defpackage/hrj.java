package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hrj {
    public final vie a;
    public final double b;
    public final double c;
    public final double d;

    public hrj(vie vieVar, double d, double d2, double d3) {
        vieVar.getClass();
        this.a = vieVar;
        this.b = d;
        this.c = d2;
        this.d = d3;
    }

    public final double a() {
        return this.c;
    }

    public final vie b() {
        return this.a;
    }

    public final double c() {
        return this.d;
    }

    public final double d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hrj) {
            hrj hrjVar = (hrj) obj;
            if (Intrinsics.f(this.a, hrjVar.a) && Double.compare(this.b, hrjVar.b) == 0 && qt8.b(this.c, hrjVar.c) && qt8.b(this.d, hrjVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.d) + jg3.a(this.c, jg3.a(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        String strA = gf30.a(this.b);
        String strC = qt8.c(this.c);
        String strC2 = qt8.c(this.d);
        StringBuilder sb = new StringBuilder("MapCameraState(center=");
        sb.append(this.a);
        sb.append(", zoom=");
        sb.append(strA);
        sb.append(", bearing=");
        return rr4.r(sb, strC, ", pitch=", strC2, ")");
    }
}
