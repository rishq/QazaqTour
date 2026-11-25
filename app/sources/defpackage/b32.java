package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class b32 {
    public final String a;
    public final int b;
    public final pm9 c;

    public b32(String str, int i, pm9 pm9Var) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = pm9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b32)) {
            return false;
        }
        b32 b32Var = (b32) obj;
        return Intrinsics.f(this.a, b32Var.a) && this.b == b32Var.b && this.c.equals(b32Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + d6e.a(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = u.s(this.b, "AreaTrailListHeaderViewState(name=", this.a, ", trailCount=", ", downloadIndicatorViewState=");
        sbS.append(this.c);
        sbS.append(")");
        return sbS.toString();
    }
}
