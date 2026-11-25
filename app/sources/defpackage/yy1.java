package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yy1 implements az1 {
    public final float a;
    public final tfg b;
    public final ax1 c;
    public final boolean d;
    public final boolean e;
    public final wy1 f;
    public final rs1 g;
    public final n3l h;
    public final rio i;
    public final cw8 j;
    public final bw8 k;
    public final jph l;
    public final ycd m;

    public yy1(float f, tfg tfgVar, ax1 ax1Var, boolean z, boolean z2, wy1 wy1Var, rs1 rs1Var, n3l n3lVar, rio rioVar, cw8 cw8Var, bw8 bw8Var, jph jphVar, ycd ycdVar) {
        ycdVar.getClass();
        this.a = f;
        this.b = tfgVar;
        this.c = ax1Var;
        this.d = z;
        this.e = z2;
        this.f = wy1Var;
        this.g = rs1Var;
        this.h = n3lVar;
        this.i = rioVar;
        this.j = cw8Var;
        this.k = bw8Var;
        this.l = jphVar;
        this.m = ycdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yy1)) {
            return false;
        }
        yy1 yy1Var = (yy1) obj;
        return Float.compare(this.a, yy1Var.a) == 0 && this.b.equals(yy1Var.b) && this.c.equals(yy1Var.c) && this.d == yy1Var.d && this.e == yy1Var.e && Intrinsics.f(this.f, yy1Var.f) && this.g == yy1Var.g && Intrinsics.f(this.h, yy1Var.h) && this.i.equals(yy1Var.i) && Intrinsics.f(this.j, yy1Var.j) && Intrinsics.f(this.k, yy1Var.k) && Intrinsics.f(this.l, yy1Var.l) && Intrinsics.f(this.m, yy1Var.m);
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b((this.c.hashCode() + fbu.b(Float.hashCode(this.a) * 31, 31, this.b.b)) * 31, 31, this.d), 31, this.e);
        wy1 wy1Var = this.f;
        int iHashCode = (iB + (wy1Var == null ? 0 : wy1Var.hashCode())) * 31;
        rs1 rs1Var = this.g;
        int iHashCode2 = (iHashCode + (rs1Var == null ? 0 : rs1Var.hashCode())) * 31;
        n3l n3lVar = this.h;
        int iB2 = h18.b((iHashCode2 + (n3lVar == null ? 0 : Double.hashCode(n3lVar.a))) * 31, this.i.a, 31);
        cw8 cw8Var = this.j;
        int iHashCode3 = (iB2 + (cw8Var == null ? 0 : cw8Var.hashCode())) * 31;
        bw8 bw8Var = this.k;
        int iHashCode4 = (iHashCode3 + (bw8Var == null ? 0 : bw8Var.hashCode())) * 31;
        jph jphVar = this.l;
        return this.m.hashCode() + ((iHashCode4 + (jphVar != null ? jphVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Ready(compassRotationDegrees=" + this.a + ", flags=" + this.b + ", scene=" + this.c + ", showDemTerrain=" + this.d + ", showUnlockAccessButton=" + this.e + ", detailsViewState=" + this.f + ", errorSnackBar=" + this.g + ", userElevation=" + this.h + ", overlayOrientation=" + this.i + ", demTerrainModel=" + this.j + ", demPosition=" + this.k + ", onboardingViewState=" + this.l + ", screenshotEvent=" + this.m + ")";
    }
}
