package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y4t implements z4t {
    public final u3t a;
    public final v30 b;
    public final tfg c;
    public final to5 d;
    public final boolean e;
    public final boolean f;

    public y4t(u3t u3tVar, v30 v30Var, tfg tfgVar, to5 to5Var, boolean z, boolean z2) {
        this.a = u3tVar;
        this.b = v30Var;
        this.c = tfgVar;
        this.d = to5Var;
        this.e = z;
        this.f = z2;
    }

    public static y4t a(y4t y4tVar, tfg tfgVar, to5 to5Var, boolean z, boolean z2, int i) {
        u3t u3tVar = y4tVar.a;
        v30 v30Var = y4tVar.b;
        if ((i & 4) != 0) {
            tfgVar = y4tVar.c;
        }
        tfg tfgVar2 = tfgVar;
        if ((i & 8) != 0) {
            to5Var = y4tVar.d;
        }
        to5 to5Var2 = to5Var;
        if ((i & 16) != 0) {
            z = y4tVar.e;
        }
        boolean z3 = z;
        if ((i & 32) != 0) {
            z2 = y4tVar.f;
        }
        y4tVar.getClass();
        return new y4t(u3tVar, v30Var, tfgVar2, to5Var2, z3, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y4t)) {
            return false;
        }
        y4t y4tVar = (y4t) obj;
        return this.a.equals(y4tVar.a) && Intrinsics.f(this.b, y4tVar.b) && this.c.equals(y4tVar.c) && this.d == y4tVar.d && this.e == y4tVar.e && this.f == y4tVar.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        v30 v30Var = this.b;
        int iB = fbu.b((iHashCode + (v30Var == null ? 0 : Long.hashCode(v30Var.a))) * 31, 31, this.c.b);
        to5 to5Var = this.d;
        return Boolean.hashCode(this.f) + jg3.b((iB + (to5Var != null ? to5Var.hashCode() : 0)) * 31, 31, this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shown(location=");
        sb.append(this.a);
        sb.append(", trailRemoteId=");
        sb.append(this.b);
        sb.append(", options=");
        sb.append(this.c);
        sb.append(", selectedType=");
        sb.append(this.d);
        sb.append(", isSaving=");
        return rr4.m(", isErrorToastVisible=", ")", sb, this.e, this.f);
    }
}
