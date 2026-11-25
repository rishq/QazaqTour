package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class beq implements ceq {
    public final wdq a;
    public final wdq b;
    public final boolean c;
    public final String d;
    public final smx e;
    public final x0 f;

    public /* synthetic */ beq(wdq wdqVar, wdq wdqVar2, boolean z, String str, smx smxVar, x0 x0Var, int i) {
        this(wdqVar, (i & 2) != 0 ? null : wdqVar2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : str, (i & 16) != 0 ? smx.Android : smxVar, (i & 32) != 0 ? null : x0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof beq)) {
            return false;
        }
        beq beqVar = (beq) obj;
        return Intrinsics.f(this.a, beqVar.a) && Intrinsics.f(this.b, beqVar.b) && this.c == beqVar.c && Intrinsics.f(this.d, beqVar.d) && this.e == beqVar.e && Intrinsics.f(this.f, beqVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        wdq wdqVar = this.b;
        int iB = jg3.b((iHashCode + (wdqVar == null ? 0 : wdqVar.hashCode())) * 31, 31, this.c);
        String str = this.d;
        int iHashCode2 = (this.e.hashCode() + ((iB + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        x0 x0Var = this.f;
        return iHashCode2 + (x0Var != null ? x0Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ready(currentPlanCard=");
        sb.append(this.a);
        sb.append(", pendingPlanCard=");
        sb.append(this.b);
        sb.append(", showCancel=");
        jg3.n(", cancellableProductId=", this.d, ", subscriptionPlatform=", sb, this.c);
        sb.append(this.e);
        sb.append(", alertBanner=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }

    public beq(wdq wdqVar, wdq wdqVar2, boolean z, String str, smx smxVar, x0 x0Var) {
        smxVar.getClass();
        this.a = wdqVar;
        this.b = wdqVar2;
        this.c = z;
        this.d = str;
        this.e = smxVar;
        this.f = x0Var;
    }
}
