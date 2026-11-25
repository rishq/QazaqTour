package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tr20 {
    public final long a;
    public final String b;
    public final String c;
    public final vie d;
    public final String e;
    public final int f;
    public final g50 g;
    public final Boolean h;
    public final boolean i;

    public tr20(long j, String str, String str2, vie vieVar, String str3, int i, g50 g50Var, Boolean bool, boolean z) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = vieVar;
        this.e = str3;
        this.f = i;
        this.g = g50Var;
        this.h = bool;
        this.i = z;
    }

    public static tr20 a(tr20 tr20Var, String str, String str2, vie vieVar, String str3, g50 g50Var, Boolean bool, boolean z, int i) {
        long j = tr20Var.a;
        if ((i & 2) != 0) {
            str = tr20Var.b;
        }
        String str4 = str;
        if ((i & 4) != 0) {
            str2 = tr20Var.c;
        }
        String str5 = str2;
        if ((i & 8) != 0) {
            vieVar = tr20Var.d;
        }
        vie vieVar2 = vieVar;
        if ((i & 16) != 0) {
            str3 = tr20Var.e;
        }
        String str6 = str3;
        int i2 = tr20Var.f;
        g50 g50Var2 = (i & 64) != 0 ? tr20Var.g : g50Var;
        Boolean bool2 = (i & 128) != 0 ? tr20Var.h : bool;
        boolean z2 = (i & 256) != 0 ? tr20Var.i : z;
        str4.getClass();
        return new tr20(j, str4, str5, vieVar2, str6, i2, g50Var2, bool2, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tr20)) {
            return false;
        }
        tr20 tr20Var = (tr20) obj;
        return d50.b(this.a, tr20Var.a) && Intrinsics.f(this.b, tr20Var.b) && this.c.equals(tr20Var.c) && Intrinsics.f(this.d, tr20Var.d) && this.e.equals(tr20Var.e) && this.f == tr20Var.f && this.g == tr20Var.g && Intrinsics.f(this.h, tr20Var.h) && this.i == tr20Var.i;
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        vie vieVar = this.d;
        int iA2 = d6e.a(this.f, fbu.a((iA + (vieVar == null ? 0 : vieVar.hashCode())) * 31, 31, this.e), 31);
        g50 g50Var = this.g;
        int iHashCode = (iA2 + (g50Var == null ? 0 : g50Var.hashCode())) * 31;
        Boolean bool = this.h;
        return Boolean.hashCode(this.i) + ((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("WaypointEditorUiData(id=", d50.c(this.a), ", name=", this.b, ", description=");
        sbW.append(this.c);
        sbW.append(", geoCoordinate=");
        sbW.append(this.d);
        sbW.append(", geoCoordinateText=");
        fbu.s(this.f, this.e, ", order=", ", waypointCategory=", sbW);
        sbW.append(this.g);
        sbW.append(", isPublic=");
        sbW.append(this.h);
        sbW.append(", isGlobal=");
        return u.m(")", sbW, this.i);
    }
}
