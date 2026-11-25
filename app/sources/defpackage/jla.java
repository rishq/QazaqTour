package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class jla implements nla {
    public static final ila Companion = new ila();
    public final String a;
    public final Long b;
    public final qla c;
    public final String d;
    public final String e;
    public final String f;

    public /* synthetic */ jla(int i, String str, Long l, qla qlaVar, String str2, String str3, String str4) {
        if (5 != (i & 5)) {
            waj.j0(i, 5, hla.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l;
        }
        this.c = qlaVar;
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jla)) {
            return false;
        }
        jla jlaVar = (jla) obj;
        return Intrinsics.f(this.a, jlaVar.a) && Intrinsics.f(this.b, jlaVar.b) && Intrinsics.f(this.c, jlaVar.c) && Intrinsics.f(this.d, jlaVar.d) && Intrinsics.f(this.e, jlaVar.e) && Intrinsics.f(this.f, jlaVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (l == null ? 0 : l.hashCode())) * 31)) * 31;
        String str = this.d;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("Statement(id=", this.a, ", durationMs=", this.b, ", theme=");
        sbH.append(this.c);
        sbH.append(", eyebrow=");
        sbH.append(this.d);
        sbH.append(", headline=");
        return rr4.r(sbH, this.e, ", body=", this.f, ")");
    }
}
