package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ape {
    public final qt8 a;
    public final qt8 b;
    public final n3l c;
    public final Long d;
    public final vie e;

    public ape(qt8 qt8Var, qt8 qt8Var2, n3l n3lVar, Long l) {
        this.a = qt8Var;
        this.b = qt8Var2;
        this.c = n3lVar;
        this.d = l;
        this.e = (qt8Var == null || qt8Var2 == null) ? null : new vie(qt8Var.a, qt8Var2.a, n3lVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ape)) {
            return false;
        }
        ape apeVar = (ape) obj;
        return Intrinsics.f(this.a, apeVar.a) && Intrinsics.f(this.b, apeVar.b) && Intrinsics.f(this.c, apeVar.c) && Intrinsics.f(this.d, apeVar.d);
    }

    public final int hashCode() {
        qt8 qt8Var = this.a;
        int iHashCode = (qt8Var == null ? 0 : Double.hashCode(qt8Var.a)) * 31;
        qt8 qt8Var2 = this.b;
        int iHashCode2 = (iHashCode + (qt8Var2 == null ? 0 : Double.hashCode(qt8Var2.a))) * 31;
        n3l n3lVar = this.c;
        int iHashCode3 = (iHashCode2 + (n3lVar == null ? 0 : Double.hashCode(n3lVar.a))) * 31;
        Long l = this.d;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "ExifInfo(latitude=" + this.a + ", longitude=" + this.b + ", altitude=" + this.c + ", dateTimeMillis=" + this.d + ")";
    }
}
