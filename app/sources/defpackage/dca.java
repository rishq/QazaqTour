package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class dca {
    public static final cca Companion = new cca();
    public final String a;
    public final String b;
    public final y27 c;

    public /* synthetic */ dca(int i, String str, String str2, y27 y27Var) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, bca.a.getDescriptor());
            throw null;
        }
        this.a = str;
        this.b = str2;
        this.c = y27Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dca)) {
            return false;
        }
        dca dcaVar = (dca) obj;
        return Intrinsics.f(this.a, dcaVar.a) && Intrinsics.f(this.b, dcaVar.b) && Intrinsics.f(this.c, dcaVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Response(operation=", this.a, ", message=", this.b, ", currentSubscription=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
