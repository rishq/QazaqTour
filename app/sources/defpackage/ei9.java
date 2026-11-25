package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ei9 {
    public final boolean a;
    public final boolean b;
    public final n03 c;
    public final n3l d;
    public final k03 e;

    public ei9(boolean z, boolean z2, n03 n03Var, n3l n3lVar) {
        this.a = z;
        this.b = z2;
        this.c = n03Var;
        this.d = n3lVar;
        this.e = n03Var instanceof k03 ? (k03) n03Var : null;
    }

    public static ei9 a(ei9 ei9Var, boolean z, n03 n03Var, n3l n3lVar, int i) {
        boolean z2 = (i & 1) != 0 ? ei9Var.a : false;
        if ((i & 2) != 0) {
            z = ei9Var.b;
        }
        if ((i & 4) != 0) {
            n03Var = ei9Var.c;
        }
        if ((i & 8) != 0) {
            n3lVar = ei9Var.d;
        }
        ei9Var.getClass();
        return new ei9(z2, z, n03Var, n3lVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ei9)) {
            return false;
        }
        ei9 ei9Var = (ei9) obj;
        return this.a == ei9Var.a && this.b == ei9Var.b && Intrinsics.f(this.c, ei9Var.c) && Intrinsics.f(this.d, ei9Var.d);
    }

    public final int hashCode() {
        int iB = jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b);
        n03 n03Var = this.c;
        int iHashCode = (iB + (n03Var == null ? 0 : n03Var.hashCode())) * 31;
        n3l n3lVar = this.d;
        return iHashCode + (n3lVar != null ? Double.hashCode(n3lVar.a) : 0);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("DismissedState(showStart=", this.a, ", showCompleted=", this.b, ", dismissedKey=");
        sbE.append(this.c);
        sbE.append(", dismissedAtDirectionDistance=");
        sbE.append(this.d);
        sbE.append(")");
        return sbE.toString();
    }

    public /* synthetic */ ei9() {
        this(true, true, null, null);
    }
}
