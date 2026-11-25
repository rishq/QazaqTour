package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q3i {
    public final String a;
    public final String b;
    public final dn10 c;

    public q3i(String str, String str2, dn10 dn10Var) {
        this.a = str;
        this.b = str2;
        this.c = dn10Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q3i)) {
            return false;
        }
        q3i q3iVar = (q3i) obj;
        return this.a.equals(q3iVar.a) && Intrinsics.f(this.b, q3iVar.b) && this.c.equals(q3iVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Content(tout=", this.a, ", message=", this.b, ", payload=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
