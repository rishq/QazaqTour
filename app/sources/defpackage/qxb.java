package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class qxb implements mxb {
    public static final pxb Companion = new pxb();
    public final String a;
    public final Long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final Integer h;
    public final String i;
    public final Double j;
    public final txb k;

    public /* synthetic */ qxb(int i, String str, Long l, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, Double d, txb txbVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str2;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = str4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = str5;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = str6;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = num;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = str7;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = d;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = txbVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qxb)) {
            return false;
        }
        qxb qxbVar = (qxb) obj;
        return Intrinsics.f(this.a, qxbVar.a) && Intrinsics.f(this.b, qxbVar.b) && Intrinsics.f(this.c, qxbVar.c) && Intrinsics.f(this.d, qxbVar.d) && Intrinsics.f(this.e, qxbVar.e) && Intrinsics.f(this.f, qxbVar.f) && Intrinsics.f(this.g, qxbVar.g) && Intrinsics.f(this.h, qxbVar.h) && Intrinsics.f(this.i, qxbVar.i) && Intrinsics.f(this.j, qxbVar.j) && Intrinsics.f(this.k, qxbVar.k);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.g;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.h;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        String str7 = this.i;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Double d = this.j;
        int iHashCode10 = (iHashCode9 + (d == null ? 0 : d.hashCode())) * 31;
        txb txbVar = this.k;
        return iHashCode10 + (txbVar != null ? txbVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("ExploreCollectionInfo(objectId=", this.a, ", id=", this.b, ", slug=");
        rr4.B(sbH, this.c, ", name=", this.d, ", photoUrl=");
        rr4.B(sbH, this.e, ", typeLabel=", this.f, ", locationLabel=");
        h18.u(sbH, this.g, ", trailCount=", this.h, ", topic=");
        phd.o(sbH, this.i, ", popularity=", this.j, ", geoLoc=");
        sbH.append(this.k);
        sbH.append(")");
        return sbH.toString();
    }
}
