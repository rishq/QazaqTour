package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class vm00 {
    public static final um00 Companion = new um00();
    public final String a;
    public final String b;
    public final String c;

    public /* synthetic */ vm00(String str, int i, String str2, String str3) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, tm00.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vm00)) {
            return false;
        }
        vm00 vm00Var = (vm00) obj;
        return Intrinsics.f(this.a, vm00Var.a) && Intrinsics.f(this.b, vm00Var.b) && Intrinsics.f(this.c, vm00Var.c);
    }

    public final int hashCode() {
        int iA = fbu.a(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return u.p(rr4.w("Condition(title=", this.a, ", description=", this.b, ", conditionKey="), this.c, ")");
    }
}
