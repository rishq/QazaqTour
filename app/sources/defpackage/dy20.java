package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dy20 {
    public final String a;
    public final String b;
    public final cy20 c;

    public dy20(String str, String str2, cy20 cy20Var) {
        str.getClass();
        str2.getClass();
        cy20Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = cy20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dy20)) {
            return false;
        }
        dy20 dy20Var = (dy20) obj;
        return Intrinsics.f(this.a, dy20Var.a) && Intrinsics.f(this.b, dy20Var.b) && this.c == dy20Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Condition(title=", this.a, ", description=", this.b, ", iconKey=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
