package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class um10 implements vm10 {
    public final cpy a;
    public final pm10 b;
    public final tm10 c;
    public final sl10 d;
    public final kl10 e;

    public um10(cpy cpyVar, pm10 pm10Var, tm10 tm10Var, sl10 sl10Var, kl10 kl10Var) {
        cpyVar.getClass();
        sl10Var.getClass();
        kl10Var.getClass();
        this.a = cpyVar;
        this.b = pm10Var;
        this.c = tm10Var;
        this.d = sl10Var;
        this.e = kl10Var;
    }

    public static um10 d(um10 um10Var, cpy cpyVar, tm10 tm10Var, int i) {
        if ((i & 1) != 0) {
            cpyVar = um10Var.a;
        }
        cpy cpyVar2 = cpyVar;
        pm10 pm10Var = um10Var.b;
        sl10 sl10Var = um10Var.d;
        kl10 kl10Var = um10Var.e;
        cpyVar2.getClass();
        sl10Var.getClass();
        kl10Var.getClass();
        return new um10(cpyVar2, pm10Var, tm10Var, sl10Var, kl10Var);
    }

    @Override // defpackage.vm10
    public final tm10 a() {
        return this.c;
    }

    @Override // defpackage.vm10
    public final cpy b() {
        return this.a;
    }

    @Override // defpackage.xm10
    public final boolean c() {
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof um10)) {
            return false;
        }
        um10 um10Var = (um10) obj;
        return Intrinsics.f(this.a, um10Var.a) && Intrinsics.f(this.b, um10Var.b) && Intrinsics.f(this.c, um10Var.c) && this.d == um10Var.d && Intrinsics.f(this.e, um10Var.e);
    }

    @Override // defpackage.vm10
    public final pm10 f() {
        return this.b;
    }

    @Override // defpackage.vm10
    public final sl10 h() {
        return this.d;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        pm10 pm10Var = this.b;
        int iHashCode2 = (iHashCode + (pm10Var == null ? 0 : pm10Var.hashCode())) * 31;
        tm10 tm10Var = this.c;
        return Boolean.hashCode(false) + d6e.a(this.e.a.a, (this.d.hashCode() + ((iHashCode2 + (tm10Var == null ? 0 : tm10Var.hashCode())) * 31)) * 31, 31);
    }

    public final String toString() {
        return "WithMediaBackground(titleText=" + this.a + ", eyebrow=" + this.b + ", subtitle=" + this.c + ", alignment=" + this.d + ", media=" + this.e + ", useDefaultHorizontalPadding=false)";
    }

    public /* synthetic */ um10(cpy cpyVar, pm10 pm10Var, rm10 rm10Var, kl10 kl10Var, int i) {
        this(cpyVar, (i & 2) != 0 ? null : pm10Var, rm10Var, sl10.Center, kl10Var);
    }
}
