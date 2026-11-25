package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class gka implements nla {
    public static final fka Companion = new fka();
    public final String a;
    public final Long b;
    public final qla c;
    public final String d;
    public final String e;
    public final cka f;

    public /* synthetic */ gka(int i, String str, Long l, qla qlaVar, String str2, String str3, cka ckaVar) {
        if (37 != (i & 37)) {
            waj.j0(i, 37, eka.a.getDescriptor());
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
        this.f = ckaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gka)) {
            return false;
        }
        gka gkaVar = (gka) obj;
        return Intrinsics.f(this.a, gkaVar.a) && Intrinsics.f(this.b, gkaVar.b) && Intrinsics.f(this.c, gkaVar.c) && Intrinsics.f(this.d, gkaVar.d) && Intrinsics.f(this.e, gkaVar.e) && Intrinsics.f(this.f, gkaVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (l == null ? 0 : l.hashCode())) * 31)) * 31;
        String str = this.d;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        return this.f.hashCode() + ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("Cover(id=", this.a, ", durationMs=", this.b, ", theme=");
        sbH.append(this.c);
        sbH.append(", eyebrow=");
        sbH.append(this.d);
        sbH.append(", title=");
        sbH.append(this.e);
        sbH.append(", artwork=");
        sbH.append(this.f);
        sbH.append(")");
        return sbH.toString();
    }
}
