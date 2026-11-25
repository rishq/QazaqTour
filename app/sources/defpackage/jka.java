package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class jka implements nla {
    public static final ika Companion = new ika();
    public final String a;
    public final Long b;
    public final qla c;
    public final cka d;
    public final String e;
    public final String f;
    public final String g;

    public /* synthetic */ jka(int i, String str, Long l, qla qlaVar, cka ckaVar, String str2, String str3, String str4) {
        if (13 != (i & 13)) {
            waj.j0(i, 13, hka.a.getDescriptor());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l;
        }
        this.c = qlaVar;
        this.d = ckaVar;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str3;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str4;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jka)) {
            return false;
        }
        jka jkaVar = (jka) obj;
        return Intrinsics.f(this.a, jkaVar.a) && Intrinsics.f(this.b, jkaVar.b) && Intrinsics.f(this.c, jkaVar.c) && Intrinsics.f(this.d, jkaVar.d) && Intrinsics.f(this.e, jkaVar.e) && Intrinsics.f(this.f, jkaVar.f) && Intrinsics.f(this.g, jkaVar.g);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iHashCode2 = (this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (l == null ? 0 : l.hashCode())) * 31)) * 31)) * 31;
        String str = this.e;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.g;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("Illustrated(id=", this.a, ", durationMs=", this.b, ", theme=");
        sbH.append(this.c);
        sbH.append(", illustration=");
        sbH.append(this.d);
        sbH.append(", eyebrow=");
        rr4.B(sbH, this.e, ", headline=", this.f, ", body=");
        return u.p(sbH, this.g, ")");
    }
}
