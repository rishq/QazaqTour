package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ses {
    public final b40 a;
    public final t60 b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public final boolean g;

    public ses(b40 b40Var, t60 t60Var, boolean z, boolean z2, boolean z3, String str, boolean z4) {
        b40Var.getClass();
        str.getClass();
        this.a = b40Var;
        this.b = t60Var;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = str;
        this.g = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ses)) {
            return false;
        }
        ses sesVar = (ses) obj;
        return Intrinsics.f(this.a, sesVar.a) && Intrinsics.f(this.b, sesVar.b) && this.c == sesVar.c && this.d == sesVar.d && this.e == sesVar.e && Intrinsics.f(this.f, sesVar.f) && this.g == sesVar.g;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        t60 t60Var = this.b;
        return Boolean.hashCode(this.g) + fbu.a(jg3.b(jg3.b(jg3.b((iHashCode + (t60Var == null ? 0 : t60Var.hashCode())) * 31, 31, this.c), 31, this.d), 31, this.e), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RecordingDetailViewStateInputs(map=");
        sb.append(this.a);
        sb.append(", trail=");
        sb.append(this.b);
        sb.append(", isOwnedByCurrentUser=");
        cy3.r(", isMetric=", ", displaySpeed=", sb, this.c, this.d);
        jg3.n(", editingTemporaryTitle=", this.f, ", isConnected=", sb, this.e);
        return u.m(")", sb, this.g);
    }
}
