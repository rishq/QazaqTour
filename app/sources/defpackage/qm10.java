package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qm10 implements vm10 {
    public final cpy a;
    public final pm10 b;
    public final tm10 c;
    public final sl10 d;

    public qm10(cpy cpyVar, pm10 pm10Var, tm10 tm10Var, sl10 sl10Var) {
        cpyVar.getClass();
        sl10Var.getClass();
        this.a = cpyVar;
        this.b = pm10Var;
        this.c = tm10Var;
        this.d = sl10Var;
    }

    public static qm10 d(qm10 qm10Var, cpy cpyVar, tm10 tm10Var, int i) {
        if ((i & 1) != 0) {
            cpyVar = qm10Var.a;
        }
        pm10 pm10Var = qm10Var.b;
        sl10 sl10Var = qm10Var.d;
        cpyVar.getClass();
        sl10Var.getClass();
        return new qm10(cpyVar, pm10Var, tm10Var, sl10Var);
    }

    @Override // defpackage.vm10
    public final tm10 a() {
        return this.c;
    }

    @Override // defpackage.vm10
    public final cpy b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qm10)) {
            return false;
        }
        qm10 qm10Var = (qm10) obj;
        return Intrinsics.f(this.a, qm10Var.a) && Intrinsics.f(this.b, qm10Var.b) && Intrinsics.f(this.c, qm10Var.c) && this.d == qm10Var.d;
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
        return this.d.hashCode() + ((iHashCode2 + (tm10Var != null ? tm10Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Standard(titleText=" + this.a + ", eyebrow=" + this.b + ", subtitle=" + this.c + ", alignment=" + this.d + ")";
    }

    public /* synthetic */ qm10(cpy cpyVar, nm10 nm10Var, tm10 tm10Var, int i) {
        this(cpyVar, (i & 2) != 0 ? null : nm10Var, (i & 4) != 0 ? null : tm10Var, sl10.Start);
    }
}
