package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class jt8 {
    public final rhw a;
    public final xtu b;
    public final dp00 c;
    public final cyq d;
    public final Boolean e;
    public final eu3 f;
    public final eu3 g;

    public jt8(rhw rhwVar, xtu xtuVar, dp00 dp00Var, cyq cyqVar, Boolean bool, eu3 eu3Var, eu3 eu3Var2) {
        this.a = rhwVar;
        this.b = xtuVar;
        this.c = dp00Var;
        this.d = cyqVar;
        this.e = bool;
        this.f = eu3Var;
        this.g = eu3Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jt8)) {
            return false;
        }
        jt8 jt8Var = (jt8) obj;
        return Intrinsics.f(this.a, jt8Var.a) && this.b == jt8Var.b && Intrinsics.f(this.c, jt8Var.c) && this.d == jt8Var.d && Intrinsics.f(this.e, jt8Var.e) && this.f == jt8Var.f && this.g == jt8Var.g;
    }

    public final int hashCode() {
        rhw rhwVar = this.a;
        int iHashCode = (rhwVar != null ? rhwVar.hashCode() : 0) * 31;
        xtu xtuVar = this.b;
        int iHashCode2 = (iHashCode + (xtuVar != null ? xtuVar.hashCode() : 0)) * 28629151;
        dp00 dp00Var = this.c;
        int iHashCode3 = (iHashCode2 + (dp00Var != null ? dp00Var.hashCode() : 0)) * 31;
        cyq cyqVar = this.d;
        int iHashCode4 = (iHashCode3 + (cyqVar != null ? cyqVar.hashCode() : 0)) * 961;
        Boolean bool = this.e;
        int iHashCode5 = (iHashCode4 + (bool != null ? bool.hashCode() : 0)) * 961;
        eu3 eu3Var = this.f;
        int iHashCode6 = (iHashCode5 + (eu3Var != null ? eu3Var.hashCode() : 0)) * 31;
        eu3 eu3Var2 = this.g;
        return (iHashCode6 + (eu3Var2 != null ? eu3Var2.hashCode() : 0)) * 31;
    }
}
