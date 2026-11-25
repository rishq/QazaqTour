package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xn5 implements yn5 {
    public final lz20 a;
    public final ln5 b;

    public xn5(lz20 lz20Var, ln5 ln5Var) {
        this.a = lz20Var;
        this.b = ln5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xn5)) {
            return false;
        }
        xn5 xn5Var = (xn5) obj;
        return this.a.equals(xn5Var.a) && Intrinsics.f(this.b, xn5Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ln5 ln5Var = this.b;
        return iHashCode + (ln5Var == null ? 0 : ln5Var.hashCode());
    }

    public final String toString() {
        return "Ready(weatherSummarySectionViewState=" + this.a + ", alert=" + this.b + ")";
    }
}
