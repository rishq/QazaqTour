package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class ex00 {
    public static final dx00 Companion = new dx00();
    public final xx00 a;
    public final boolean b;
    public final String c;
    public final String d;

    public /* synthetic */ ex00(int i, xx00 xx00Var, boolean z, String str, String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = xx00Var;
        }
        if ((i & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ex00)) {
            return false;
        }
        ex00 ex00Var = (ex00) obj;
        return Intrinsics.f(this.a, ex00Var.a) && this.b == ex00Var.b && Intrinsics.f(this.c, ex00Var.c) && Intrinsics.f(this.d, ex00Var.d);
    }

    public final int hashCode() {
        xx00 xx00Var = this.a;
        int iB = jg3.b((xx00Var == null ? 0 : xx00Var.hashCode()) * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TripPlannerCreateRequest(promptParams=");
        sb.append(this.a);
        sb.append(", thinking=");
        sb.append(this.b);
        sb.append(", model=");
        return rr4.r(sb, this.c, ", plannerInstructions=", this.d, ")");
    }

    public ex00(xx00 xx00Var) {
        this.a = xx00Var;
        this.b = false;
        this.c = null;
        this.d = null;
    }
}
