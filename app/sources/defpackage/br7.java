package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class br7 {
    public static final br7 f = new br7(-1, isg.H(new b1u[0]));
    public final tfg a;
    public final int b;
    public final vie c;
    public final boolean d;
    public final boolean e;

    public br7(tfg tfgVar, int i, vie vieVar, boolean z, boolean z2) {
        this.a = tfgVar;
        this.b = i;
        this.c = vieVar;
        this.d = z;
        this.e = z2;
    }

    public static br7 a(br7 br7Var, tfg tfgVar, int i, vie vieVar, boolean z, boolean z2, int i2) {
        if ((i2 & 1) != 0) {
            tfgVar = br7Var.a;
        }
        tfg tfgVar2 = tfgVar;
        if ((i2 & 2) != 0) {
            i = br7Var.b;
        }
        int i3 = i;
        if ((i2 & 4) != 0) {
            vieVar = br7Var.c;
        }
        vie vieVar2 = vieVar;
        if ((i2 & 8) != 0) {
            z = br7Var.d;
        }
        boolean z3 = z;
        if ((i2 & 16) != 0) {
            z2 = br7Var.e;
        }
        br7Var.getClass();
        tfgVar2.getClass();
        return new br7(tfgVar2, i3, vieVar2, z3, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof br7)) {
            return false;
        }
        br7 br7Var = (br7) obj;
        return Intrinsics.f(this.a, br7Var.a) && this.b == br7Var.b && Intrinsics.f(this.c, br7Var.c) && this.d == br7Var.d && this.e == br7Var.e;
    }

    public final int hashCode() {
        int iA = d6e.a(this.b, this.a.b.hashCode() * 31, 31);
        vie vieVar = this.c;
        return Boolean.hashCode(this.e) + jg3.b((iA + (vieVar == null ? 0 : vieVar.hashCode())) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CustomRouteEditorViewState(routeHandles=");
        sb.append(this.a);
        sb.append(", ringAnimationAtHandleIndex=");
        sb.append(this.b);
        sb.append(", routeElevationTrackCoordinate=");
        sb.append(this.c);
        sb.append(", isDragHandleEnabled=");
        sb.append(this.d);
        sb.append(", fullscreenLoadingOverlayVisible=");
        return u.m(")", sb, this.e);
    }

    public /* synthetic */ br7(int i, tfg tfgVar) {
        this(tfgVar, i, null, false, false);
    }
}
