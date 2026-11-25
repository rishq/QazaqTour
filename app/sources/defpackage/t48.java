package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t48 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final yl3 e;
    public final Float f;

    public t48(float f, float f2, float f3, float f4, yl3 yl3Var, Float f5) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = yl3Var;
        this.f = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t48)) {
            return false;
        }
        t48 t48Var = (t48) obj;
        return Float.compare(this.a, t48Var.a) == 0 && Float.compare(this.b, t48Var.b) == 0 && Float.compare(this.c, t48Var.c) == 0 && Float.compare(this.d, t48Var.d) == 0 && this.e.equals(t48Var.e) && Intrinsics.f(this.f, t48Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.e.hashCode() + h18.b(h18.b(h18.b(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31)) * 31;
        Float f = this.f;
        return iHashCode + (f == null ? 0 : f.hashCode());
    }

    public final String toString() {
        StringBuilder sbU = rr4.u("TemperatureGradientViewState(minLow=", this.a, ", maxHigh=", this.b, ", dailyLow=");
        sbU.append(this.c);
        sbU.append(", dailyHigh=");
        sbU.append(this.d);
        sbU.append(", brush=");
        sbU.append(this.e);
        sbU.append(", current=");
        sbU.append(this.f);
        sbU.append(")");
        return sbU.toString();
    }
}
