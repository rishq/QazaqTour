package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kit {
    public final boolean a;
    public final boolean b;
    public final uw2 c;

    public kit(boolean z, boolean z2, uw2 uw2Var) {
        this.a = z;
        this.b = z2;
        this.c = uw2Var;
    }

    public static kit a(kit kitVar, boolean z, boolean z2, uw2 uw2Var, int i) {
        if ((i & 1) != 0) {
            z = kitVar.a;
        }
        if ((i & 2) != 0) {
            z2 = kitVar.b;
        }
        if ((i & 4) != 0) {
            uw2Var = kitVar.c;
        }
        kitVar.getClass();
        return new kit(z, z2, uw2Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kit)) {
            return false;
        }
        kit kitVar = (kit) obj;
        return this.a == kitVar.a && this.b == kitVar.b && Intrinsics.f(this.c, kitVar.c);
    }

    public final int hashCode() {
        int iB = jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b);
        uw2 uw2Var = this.c;
        return iB + (uw2Var == null ? 0 : uw2Var.hashCode());
    }

    public final String toString() {
        StringBuilder sbE = phd.e("ReviewFlowBottomSheetState(isShowingSheet=", this.a, ", isShowingThanksDialog=", this.b, ", avatar=");
        sbE.append(this.c);
        sbE.append(")");
        return sbE.toString();
    }
}
