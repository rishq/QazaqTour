package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fth extends ith {
    public final o3x a;
    public final cpy b;
    public final cpy c;
    public final cpy d;
    public final uiy e;
    public final jba f;
    public final boolean g;
    public final ufx h;
    public final o7 i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final int m;
    public final ipe n;

    /* JADX WARN: Illegal instructions before constructor call */
    public fth(o3x o3xVar, cpy cpyVar, cpy cpyVar2, cpy cpyVar3, uiy uiyVar, jba jbaVar, boolean z, gth gthVar, boolean z2, boolean z3, boolean z4, int i, ipe ipeVar, int i2) {
        ufx ufxVar = gz8.d;
        if ((i2 & 128) != 0) {
            mx8 mx8Var = zfx.a;
            ufxVar = cz8.d;
        }
        this(o3xVar, cpyVar, cpyVar2, cpyVar3, uiyVar, jbaVar, z, ufxVar, (i2 & 256) != 0 ? hth.c : gthVar, z2, z3, (i2 & 2048) != 0 ? false : z4, i, (i2 & 8192) != 0 ? gpe.a : ipeVar);
    }

    @Override // defpackage.ith
    public final ipe a() {
        return this.n;
    }

    @Override // defpackage.ith
    public final ufx b() {
        return this.h;
    }

    @Override // defpackage.ith
    public final jba c() {
        return this.f;
    }

    @Override // defpackage.ith
    public final cpy d() {
        return this.b;
    }

    @Override // defpackage.ith
    public final boolean e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fth)) {
            return false;
        }
        fth fthVar = (fth) obj;
        return Intrinsics.f(this.a, fthVar.a) && Intrinsics.f(this.b, fthVar.b) && Intrinsics.f(this.c, fthVar.c) && Intrinsics.f(this.d, fthVar.d) && this.e == fthVar.e && Intrinsics.f(this.f, fthVar.f) && this.g == fthVar.g && Intrinsics.f(this.h, fthVar.h) && Intrinsics.f(this.i, fthVar.i) && this.j == fthVar.j && this.k == fthVar.k && this.l == fthVar.l && this.m == fthVar.m && Intrinsics.f(this.n, fthVar.n);
    }

    @Override // defpackage.ith
    public final boolean f() {
        return this.l;
    }

    @Override // defpackage.ith
    public final boolean g() {
        return this.j;
    }

    @Override // defpackage.ith
    public final boolean h() {
        return this.k;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        cpy cpyVar = this.b;
        int iHashCode2 = (iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31;
        cpy cpyVar2 = this.c;
        int iHashCode3 = (iHashCode2 + (cpyVar2 == null ? 0 : cpyVar2.hashCode())) * 31;
        cpy cpyVar3 = this.d;
        return this.n.hashCode() + d6e.a(this.m, jg3.b(jg3.b(jg3.b((this.i.hashCode() + h18.c(this.h, jg3.b((this.f.hashCode() + ((this.e.hashCode() + ((iHashCode3 + (cpyVar3 != null ? cpyVar3.hashCode() : 0)) * 31)) * 31)) * 31, 31, this.g), 31)) * 31, 31, this.j), 31, this.k), 31, this.l), 31);
    }

    @Override // defpackage.ith
    public final int i() {
        return this.m;
    }

    @Override // defpackage.ith
    public final o3x j() {
        return this.a;
    }

    @Override // defpackage.ith
    public final uiy k() {
        return this.e;
    }

    @Override // defpackage.ith
    public final cpy l() {
        return this.d;
    }

    @Override // defpackage.ith
    public final o7 m() {
        return this.i;
    }

    @Override // defpackage.ith
    public final cpy n() {
        return this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Selected(startContentViewState=");
        sb.append(this.a);
        sb.append(", headerText=");
        sb.append(this.b);
        sb.append(", titleText=");
        sh5.w(sb, this.c, ", subTitleText=", this.d, ", subTitleStyle=");
        sb.append(this.e);
        sb.append(", endContentViewState=");
        sb.append(this.f);
        sb.append(", showBetaBadge=");
        sb.append(this.g);
        sb.append(", borderColor=");
        sb.append(this.h);
        sb.append(", textColorState=");
        sb.append(this.i);
        sb.append(", showHeaderText=");
        sb.append(this.j);
        sb.append(", showInfoIcon=");
        cy3.r(", showDivider=", ", sortIndex=", sb, this.k, this.l);
        sb.append(this.m);
        sb.append(", badgeState=");
        sb.append(this.n);
        sb.append(")");
        return sb.toString();
    }

    public fth(o3x o3xVar, cpy cpyVar, cpy cpyVar2, cpy cpyVar3, uiy uiyVar, jba jbaVar, boolean z, ufx ufxVar, o7 o7Var, boolean z2, boolean z3, boolean z4, int i, ipe ipeVar) {
        o3xVar.getClass();
        uiyVar.getClass();
        jbaVar.getClass();
        ufxVar.getClass();
        o7Var.getClass();
        ipeVar.getClass();
        this.a = o3xVar;
        this.b = cpyVar;
        this.c = cpyVar2;
        this.d = cpyVar3;
        this.e = uiyVar;
        this.f = jbaVar;
        this.g = z;
        this.h = ufxVar;
        this.i = o7Var;
        this.j = z2;
        this.k = z3;
        this.l = z4;
        this.m = i;
        this.n = ipeVar;
    }
}
