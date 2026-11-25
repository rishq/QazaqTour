package defpackage;

import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ej10 {
    public final tfg a;
    public final int b;
    public final tfg c;
    public final Pair d;

    public ej10(tfg tfgVar, int i, tfg tfgVar2, Pair pair) {
        tfgVar.getClass();
        tfgVar2.getClass();
        this.a = tfgVar;
        this.b = i;
        this.c = tfgVar2;
        this.d = pair;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ej10)) {
            return false;
        }
        ej10 ej10Var = (ej10) obj;
        return Intrinsics.f(this.a, ej10Var.a) && this.b == ej10Var.b && Intrinsics.f(this.c, ej10Var.c) && Intrinsics.f(this.d, ej10Var.d);
    }

    public final int hashCode() {
        int iB = fbu.b(d6e.a(this.b, this.a.b.hashCode() * 31, 31), 31, this.c.b);
        Pair pair = this.d;
        return iB + (pair == null ? 0 : pair.hashCode());
    }

    public final String toString() {
        return "UpsellContentColumnItems(fullItemList=" + this.a + ", featureChartIndex=" + this.b + ", beforeStickyChartHeader=" + this.c + ", stickyHeaderAndAfter=" + this.d + ")";
    }
}
