package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ns1 implements os1 {
    public final boolean a;
    public final boolean b;
    public final tfg c;
    public final Double d;
    public final vie e;
    public final vie f;
    public final ls1 g;
    public final tfg h;
    public final boolean i;

    public ns1(boolean z, boolean z2, tfg tfgVar, Double d, vie vieVar, vie vieVar2, ls1 ls1Var, tfg tfgVar2, boolean z3) {
        ls1Var.getClass();
        this.a = z;
        this.b = z2;
        this.c = tfgVar;
        this.d = d;
        this.e = vieVar;
        this.f = vieVar2;
        this.g = ls1Var;
        this.h = tfgVar2;
        this.i = z3;
    }

    public static ns1 a(ns1 ns1Var, boolean z, boolean z2, tfg tfgVar, Double d, vie vieVar, ls1 ls1Var, tfg tfgVar2, boolean z3, int i) {
        if ((i & 1) != 0) {
            z = ns1Var.a;
        }
        boolean z4 = z;
        if ((i & 2) != 0) {
            z2 = ns1Var.b;
        }
        boolean z5 = z2;
        if ((i & 4) != 0) {
            tfgVar = ns1Var.c;
        }
        tfg tfgVar3 = tfgVar;
        if ((i & 8) != 0) {
            d = ns1Var.d;
        }
        Double d2 = d;
        if ((i & 16) != 0) {
            vieVar = ns1Var.e;
        }
        vie vieVar2 = vieVar;
        vie vieVar3 = ns1Var.f;
        ls1 ls1Var2 = (i & 64) != 0 ? ns1Var.g : ls1Var;
        tfg tfgVar4 = (i & 128) != 0 ? ns1Var.h : tfgVar2;
        boolean z6 = (i & 256) != 0 ? ns1Var.i : z3;
        ns1Var.getClass();
        ls1Var2.getClass();
        return new ns1(z4, z5, tfgVar3, d2, vieVar2, vieVar3, ls1Var2, tfgVar4, z6);
    }

    @Override // defpackage.os1
    public final ls1 b() {
        return this.g;
    }

    @Override // defpackage.os1
    public final tfg c() {
        return this.h;
    }

    @Override // defpackage.os1
    public final Double d() {
        return this.d;
    }

    @Override // defpackage.os1
    public final boolean e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ns1)) {
            return false;
        }
        ns1 ns1Var = (ns1) obj;
        return this.a == ns1Var.a && this.b == ns1Var.b && this.c.equals(ns1Var.c) && Intrinsics.f(this.d, ns1Var.d) && Intrinsics.f(this.e, ns1Var.e) && this.f.equals(ns1Var.f) && this.g == ns1Var.g && this.h.equals(ns1Var.h) && this.i == ns1Var.i;
    }

    @Override // defpackage.os1
    public final boolean f() {
        return this.i;
    }

    @Override // defpackage.os1
    public final boolean g() {
        return this.a;
    }

    @Override // defpackage.os1
    public final tfg getContent() {
        return this.c;
    }

    @Override // defpackage.os1
    public final vie h() {
        return this.f;
    }

    public final int hashCode() {
        int iB = fbu.b(jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c.b);
        Double d = this.d;
        int iHashCode = (iB + (d == null ? 0 : d.hashCode())) * 31;
        vie vieVar = this.e;
        return Boolean.hashCode(this.i) + fbu.b((this.g.hashCode() + jwo.a(this.f, (iHashCode + (vieVar != null ? vieVar.hashCode() : 0)) * 31, 31)) * 31, 31, this.h.b);
    }

    @Override // defpackage.os1
    public final vie i() {
        return this.e;
    }

    public final String toString() {
        StringBuilder sbE = phd.e("Enabled(settingsVisible=", this.a, ", infoOverlayVisible=", this.b, ", content=");
        sbE.append(this.c);
        sbE.append(", elevationOverride=");
        sbE.append(this.d);
        sbE.append(", locationOverride=");
        sbE.append(this.e);
        sbE.append(", currentLocation=");
        sbE.append(this.f);
        sbE.append(", dataSource=");
        sbE.append(this.g);
        sbE.append(", clusteringFilter=");
        sbE.append(this.h);
        sbE.append(", shouldShowDownloadListDebug=");
        return u.m(")", sbE, this.i);
    }
}
