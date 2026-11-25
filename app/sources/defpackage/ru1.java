package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class ru1 {
    public static final qu1 Companion = new qu1();
    public final Long a;
    public final String b;
    public final String c;

    public /* synthetic */ ru1(int i, Long l, String str, String str2) {
        if (7 != (i & 7)) {
            waj.j0(i, 7, pu1.a.getDescriptor());
            throw null;
        }
        this.a = l;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ru1)) {
            return false;
        }
        ru1 ru1Var = (ru1) obj;
        return Intrinsics.f(this.a, ru1Var.a) && Intrinsics.f(this.b, ru1Var.b) && Intrinsics.f(this.c, ru1Var.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return u.p(hza.g("Parent(id=", this.a, ", name=", this.b, ", type="), this.c, ")");
    }
}
