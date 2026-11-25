package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cs1 extends es1 {
    public final dr9 a;

    public cs1(dr9 dr9Var) {
        dr9Var.getClass();
        this.a = dr9Var;
    }

    @Override // defpackage.es1
    public final sy0 a(fs1 fs1Var) {
        fs1Var.getClass();
        dr9 dr9Var = this.a;
        double d = dr9Var.a;
        Double d2 = fs1Var.e;
        Double d3 = fs1Var.c;
        double d4 = fs1Var.a;
        double d5 = fs1Var.b;
        Integer num = fs1Var.f;
        return new v(d, d2, d3, d4, d5, num != null ? Long.valueOf(num.intValue()) : null, fs1Var.d, dr9Var.b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cs1) && Intrinsics.f(this.a, ((cs1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ARAccurateTapped(dragOffset=" + this.a + ")";
    }
}
