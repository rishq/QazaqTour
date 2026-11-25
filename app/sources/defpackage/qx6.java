package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qx6 {
    public final wu9 a;
    public final n3l b;
    public final or4 c;
    public final pr4 d;
    public final int e;
    public final boolean f;
    public final float g;
    public final float h;

    public qx6(wu9 wu9Var, n3l n3lVar, or4 or4Var, pr4 pr4Var, int i, boolean z) {
        this.a = wu9Var;
        this.b = n3lVar;
        this.c = or4Var;
        this.d = pr4Var;
        this.e = i;
        this.f = z;
        this.g = a(or4Var, ((Number) pr4Var.f()).floatValue());
        this.h = a(or4Var, ((Number) pr4Var.l()).floatValue());
    }

    public static float a(or4 or4Var, float f) {
        float fFloatValue = Float.valueOf(or4Var.c).floatValue();
        float f2 = or4Var.b;
        float fFloatValue2 = fFloatValue - Float.valueOf(f2).floatValue();
        if (fFloatValue2 == 0.0f) {
            return 0.0f;
        }
        return (f - Float.valueOf(f2).floatValue()) / fFloatValue2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qx6)) {
            return false;
        }
        qx6 qx6Var = (qx6) obj;
        return Intrinsics.f(this.a, qx6Var.a) && Intrinsics.f(this.b, qx6Var.b) && this.c.equals(qx6Var.c) && this.d.equals(qx6Var.d) && this.e == qx6Var.e && this.f == qx6Var.f;
    }

    public final int hashCode() {
        wu9 wu9Var = this.a;
        int iHashCode = (wu9Var == null ? 0 : Long.hashCode(wu9Var.b)) * 31;
        n3l n3lVar = this.b;
        return Boolean.hashCode(this.f) + d6e.a(this.e, (this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (n3lVar != null ? Double.hashCode(n3lVar.a) : 0)) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "CropRecordingControlsViewState(duration=" + this.a + ", length=" + this.b + ", range=" + this.c + ", rangeCrop=" + this.d + ", steps=" + this.e + ", isMetric=" + this.f + ")";
    }
}
