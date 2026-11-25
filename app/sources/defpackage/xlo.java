package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xlo implements xmo {
    public final gp5 a;

    public xlo(gp5 gp5Var) {
        this.a = gp5Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xlo) && Intrinsics.f(this.a, ((xlo) obj).a);
    }

    public final int hashCode() {
        gp5 gp5Var = this.a;
        if (gp5Var == null) {
            return 0;
        }
        return gp5Var.hashCode();
    }

    public final String toString() {
        return "PointSelection(point=" + this.a + ")";
    }
}
