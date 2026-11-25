package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class p6u {
    public static final o6u Companion = new o6u();
    public static final xvh[] i = {null, null, null, null, null, null, null, myh.a(f2i.PUBLICATION, new o4u(5))};
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final Integer e;
    public final Double f;
    public final Double g;
    public final List h;

    public p6u(int i2, String str, String str2, String str3, Integer num, Integer num2, Double d, Double d2, List list) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = num;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = num2;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = d;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = d2;
        }
        if ((i2 & 128) == 0) {
            this.h = y9a.b;
        } else {
            this.h = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p6u)) {
            return false;
        }
        p6u p6uVar = (p6u) obj;
        return Intrinsics.f(this.a, p6uVar.a) && Intrinsics.f(this.b, p6uVar.b) && Intrinsics.f(this.c, p6uVar.c) && Intrinsics.f(this.d, p6uVar.d) && Intrinsics.f(this.e, p6uVar.e) && Intrinsics.f(this.f, p6uVar.f) && Intrinsics.f(this.g, p6uVar.g) && Intrinsics.f(this.h, p6uVar.h);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.d;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.e;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Double d = this.f;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.g;
        return this.h.hashCode() + ((iHashCode6 + (d2 != null ? d2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ItemApiModel(summary=", this.a, ", concerns=", this.b, ", stoppingPoint=");
        h18.u(sbW, this.c, ", dayNumber=", this.d, ", nodeIndex=");
        sbW.append(this.e);
        sbW.append(", distanceMiles=");
        sbW.append(this.f);
        sbW.append(", elevationGainFt=");
        sbW.append(this.g);
        sbW.append(", alerts=");
        sbW.append(this.h);
        sbW.append(")");
        return sbW.toString();
    }
}
