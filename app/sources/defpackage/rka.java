package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class rka implements nla {
    public static final nka Companion = new nka();
    public static final xvh[] j = {null, null, null, null, null, null, null, null, myh.a(f2i.PUBLICATION, new qba(18))};
    public final String a;
    public final Long b;
    public final qla c;
    public final String d;
    public final String e;
    public final cka f;
    public final String g;
    public final String h;
    public final List i;

    public /* synthetic */ rka(int i, String str, Long l, qla qlaVar, String str2, String str3, cka ckaVar, String str4, String str5, List list) {
        if (293 != (i & 293)) {
            waj.j0(i, 293, mka.a.getDescriptor());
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
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str4;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = str5;
        }
        this.i = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rka)) {
            return false;
        }
        rka rkaVar = (rka) obj;
        return Intrinsics.f(this.a, rkaVar.a) && Intrinsics.f(this.b, rkaVar.b) && Intrinsics.f(this.c, rkaVar.c) && Intrinsics.f(this.d, rkaVar.d) && Intrinsics.f(this.e, rkaVar.e) && Intrinsics.f(this.f, rkaVar.f) && Intrinsics.f(this.g, rkaVar.g) && Intrinsics.f(this.h, rkaVar.h) && Intrinsics.f(this.i, rkaVar.i);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (l == null ? 0 : l.hashCode())) * 31)) * 31;
        String str = this.d;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode4 = (this.f.hashCode() + ((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.g;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        return this.i.hashCode() + ((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("PhotoHero(id=", this.a, ", durationMs=", this.b, ", theme=");
        sbH.append(this.c);
        sbH.append(", eyebrow=");
        sbH.append(this.d);
        sbH.append(", headline=");
        sbH.append(this.e);
        sbH.append(", photo=");
        sbH.append(this.f);
        sbH.append(", title=");
        rr4.B(sbH, this.g, ", subtitle=", this.h, ", stats=");
        return u.l(")", sbH, this.i);
    }
}
