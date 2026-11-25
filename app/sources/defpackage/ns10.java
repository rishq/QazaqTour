package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class ns10 extends ss10 {
    public static final ms10 Companion = new ms10();
    public final String b;
    public final String c;

    public /* synthetic */ ns10(int i, String str, String str2) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, ls10.a.getDescriptor());
            throw null;
        }
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ns10)) {
            return false;
        }
        ns10 ns10Var = (ns10) obj;
        return Intrinsics.f(this.b, ns10Var.b) && Intrinsics.f(this.c, ns10Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return u.k("ByInviteCode(listSlug=", this.b, ", inviteCode=", this.c, ")");
    }

    public ns10(String str, String str2) {
        str.getClass();
        this.b = str;
        this.c = str2;
    }
}
