package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f27 {
    public final vie a;
    public final n3l b;
    public final n3l c;
    public final qt8 d;

    public f27(vie vieVar, n3l n3lVar, n3l n3lVar2, qt8 qt8Var) {
        this.a = vieVar;
        this.b = n3lVar;
        this.c = n3lVar2;
        this.d = qt8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f27)) {
            return false;
        }
        f27 f27Var = (f27) obj;
        return this.a.equals(f27Var.a) && Intrinsics.f(this.b, f27Var.b) && Intrinsics.f(this.c, f27Var.c) && Intrinsics.f(this.d, f27Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        n3l n3lVar = this.b;
        int iHashCode2 = (iHashCode + (n3lVar == null ? 0 : Double.hashCode(n3lVar.a))) * 31;
        n3l n3lVar2 = this.c;
        int iHashCode3 = (iHashCode2 + (n3lVar2 == null ? 0 : Double.hashCode(n3lVar2.a))) * 31;
        qt8 qt8Var = this.d;
        return iHashCode3 + (qt8Var != null ? Double.hashCode(qt8Var.a) : 0);
    }

    public final String toString() {
        return "CurrentLocation(coordinate=" + this.a + ", gpsAccuracy=" + this.b + ", altitudeAccuracy=" + this.c + ", bearingAccuracy=" + this.d + ")";
    }
}
