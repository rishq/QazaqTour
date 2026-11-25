package defpackage;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@lmv
public final class vie implements Serializable {
    public static final uie Companion = new uie();
    public final double b;
    public final double c;
    public final n3l d;

    public /* synthetic */ vie(int i, qt8 qt8Var, qt8 qt8Var2, n3l n3lVar) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, tie.a.getDescriptor());
            throw null;
        }
        this.b = qt8Var.a;
        this.c = qt8Var2.a;
        if ((i & 4) == 0) {
            this.d = null;
        } else {
            this.d = n3lVar;
        }
    }

    public static vie a(vie vieVar, double d, double d2, int i) {
        if ((i & 1) != 0) {
            d = vieVar.b;
        }
        double d3 = d;
        if ((i & 2) != 0) {
            d2 = vieVar.c;
        }
        return new vie(d3, d2, vieVar.d);
    }

    public final double b(vie vieVar) {
        vieVar.getClass();
        double d = vieVar.b;
        double d2 = vieVar.c;
        double d3 = this.b;
        double radians = Math.toRadians(d - d3);
        double radians2 = Math.toRadians(d2 - this.c);
        double dPow = (Math.pow(Math.sin(radians2 / 2.0d), 2.0d) * Math.cos(Math.toRadians(d)) * Math.cos(Math.toRadians(d3))) + Math.pow(Math.sin(radians / 2.0d), 2.0d);
        return ((Math.atan2(Math.sqrt(dPow), Math.sqrt(1.0d - dPow)) * 2.0d) * 6371009.0d) / 1000.0d;
    }

    public final vie c(double d, double d2) {
        double radians = Math.toRadians(d2);
        double d3 = (d / 6371009.0d) * 57.29577951308232d;
        double dCos = Math.cos(radians) * d3;
        double d4 = this.b;
        return a(this, dCos + d4, (Math.sin(radians) * (d3 / Math.cos(Math.toRadians(d4)))) + this.c, 4);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vie)) {
            return false;
        }
        vie vieVar = (vie) obj;
        return qt8.b(this.b, vieVar.b) && qt8.b(this.c, vieVar.c) && Intrinsics.f(this.d, vieVar.d);
    }

    public final int hashCode() {
        int iA = jg3.a(this.c, Double.hashCode(this.b) * 31, 31);
        n3l n3lVar = this.d;
        return iA + (n3lVar == null ? 0 : Double.hashCode(n3lVar.a));
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("GeoCoordinate(latitude=", qt8.c(this.b), ", longitude=", qt8.c(this.c), ", altitudeHAE=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }

    public vie(double d, double d2, n3l n3lVar) {
        this.b = d;
        this.c = d2;
        this.d = n3lVar;
    }

    public vie(double d, double d2, Double d3) {
        this(d, d2, d3 != null ? new n3l(d3.doubleValue()) : null);
    }
}
