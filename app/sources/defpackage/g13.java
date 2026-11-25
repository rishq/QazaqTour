package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g13 {
    public static final g13 e;
    public static final g13 f;
    public final k13 a;
    public final tnh b;
    public final ufx c;
    public final float d;

    static {
        k13.a.getClass();
        j13 j13Var = i13.b;
        tnh tnhVar = tnh.d;
        mx8 mx8Var = zfx.a;
        e = new g13(j13Var, tnhVar, n09.d, 5.0f);
        f = new g13(i13.c, tnh.e, hz8.d, 1.0f);
    }

    public g13(k13 k13Var, tnh tnhVar, ufx ufxVar, float f2) {
        k13Var.getClass();
        tnhVar.getClass();
        this.a = k13Var;
        this.b = tnhVar;
        this.c = ufxVar;
        this.d = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g13)) {
            return false;
        }
        g13 g13Var = (g13) obj;
        return Intrinsics.f(this.a, g13Var.a) && Intrinsics.f(this.b, g13Var.b) && this.c.equals(g13Var.c) && fp9.b(this.d, g13Var.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + h18.c(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "BarGraphStyle(bar=" + this.a + ", label=" + this.b + ", yAxisColor=" + this.c + ", yAxisDashInterval=" + fp9.c(this.d) + ")";
    }
}
