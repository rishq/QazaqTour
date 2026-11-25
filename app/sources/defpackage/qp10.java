package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qp10 implements sp10 {
    public final tfg b;
    public final cm10 c;
    public final np10 d;

    public /* synthetic */ qp10(tfg tfgVar, cm10 cm10Var) {
        this(tfgVar, cm10Var, new np10(0.0f, 63, false));
    }

    public static qp10 c(qp10 qp10Var, tfg tfgVar, cm10 cm10Var, np10 np10Var, int i) {
        if ((i & 1) != 0) {
            tfgVar = qp10Var.b;
        }
        if ((i & 2) != 0) {
            cm10Var = qp10Var.c;
        }
        if ((i & 4) != 0) {
            np10Var = qp10Var.d;
        }
        qp10Var.getClass();
        tfgVar.getClass();
        cm10Var.getClass();
        np10Var.getClass();
        return new qp10(tfgVar, cm10Var, np10Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qp10)) {
            return false;
        }
        qp10 qp10Var = (qp10) obj;
        return Intrinsics.f(this.b, qp10Var.b) && Intrinsics.f(this.c, qp10Var.c) && Intrinsics.f(this.d, qp10Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (this.b.b.hashCode() * 31)) * 31);
    }

    @Override // defpackage.sp10
    public final tfg i() {
        return this.b;
    }

    @Override // defpackage.sp10
    public final np10 l() {
        return this.d;
    }

    public final String toString() {
        return "FullScreenColumn(inlineComponents=" + this.b + ", footer=" + this.c + ", displayOptions=" + this.d + ")";
    }

    public qp10(tfg tfgVar, cm10 cm10Var, np10 np10Var) {
        this.b = tfgVar;
        this.c = cm10Var;
        this.d = np10Var;
    }
}
