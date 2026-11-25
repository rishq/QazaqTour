package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xvq {
    public final vfx a;
    public final boolean b;
    public final boolean c;
    public final Integer d;
    public final Integer e;
    public final Integer f;
    public final Integer g;
    public final Integer h;
    public final xx8 i;
    public final boolean j;

    public /* synthetic */ xvq(Integer num, Integer num2, Integer num3, xx8 xx8Var, int i) {
        this(py8.d, true, false, null, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : num2, (i & 64) != 0 ? null : num3, null, (i & 256) != 0 ? null : xx8Var);
    }

    public static xvq a(xvq xvqVar, Integer num, Integer num2, Integer num3, xx8 xx8Var, int i) {
        vfx vfxVar = xvqVar.a;
        boolean z = xvqVar.b;
        boolean z2 = xvqVar.c;
        Integer num4 = xvqVar.d;
        Integer num5 = xvqVar.e;
        if ((i & 32) != 0) {
            num = xvqVar.f;
        }
        Integer num6 = num;
        if ((i & 64) != 0) {
            num2 = xvqVar.g;
        }
        Integer num7 = num2;
        if ((i & 128) != 0) {
            num3 = xvqVar.h;
        }
        Integer num8 = num3;
        if ((i & 256) != 0) {
            xx8Var = xvqVar.i;
        }
        vfxVar.getClass();
        return new xvq(vfxVar, z, z2, num4, num5, num6, num7, num8, xx8Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xvq)) {
            return false;
        }
        xvq xvqVar = (xvq) obj;
        return Intrinsics.f(this.a, xvqVar.a) && this.b == xvqVar.b && this.c == xvqVar.c && Intrinsics.f(this.d, xvqVar.d) && Intrinsics.f(this.e, xvqVar.e) && Intrinsics.f(this.f, xvqVar.f) && Intrinsics.f(this.g, xvqVar.g) && Intrinsics.f(this.h, xvqVar.h) && Intrinsics.f(this.i, xvqVar.i);
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        Integer num = this.d;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.g;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.h;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        xx8 xx8Var = this.i;
        return iHashCode5 + (xx8Var != null ? xx8Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PopoverContentUiState(backgroundColor=");
        sb.append(this.a);
        sb.append(", closeIconVisible=");
        sb.append(this.b);
        sb.append(", coachmarkVisible=");
        sb.append(this.c);
        sb.append(", headerImage=");
        sb.append(this.d);
        sb.append(", titleText=");
        sh5.x(sb, this.e, ", bodyText=", this.f, ", actionButtonText=");
        sh5.x(sb, this.g, ", actionButtonClickLabel=", this.h, ", progressState=");
        sb.append(this.i);
        sb.append(")");
        return sb.toString();
    }

    public xvq(vfx vfxVar, boolean z, boolean z2, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, xx8 xx8Var) {
        vfxVar.getClass();
        this.a = vfxVar;
        this.b = z;
        this.c = z2;
        this.d = num;
        this.e = num2;
        this.f = num3;
        this.g = num4;
        this.h = num5;
        this.i = xx8Var;
        this.j = z && num == null;
    }
}
