package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z5u {
    public final String a;
    public final String b;
    public final String c;
    public final Integer d;
    public final Integer e;
    public final Double f;
    public final Double g;
    public final ArrayList h;

    public z5u(String str, String str2, String str3, Integer num, Integer num2, Double d, Double d2, ArrayList arrayList) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = num;
        this.e = num2;
        this.f = d;
        this.g = d2;
        this.h = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z5u)) {
            return false;
        }
        z5u z5uVar = (z5u) obj;
        return Intrinsics.f(this.a, z5uVar.a) && Intrinsics.f(this.b, z5uVar.b) && Intrinsics.f(this.c, z5uVar.c) && Intrinsics.f(this.d, z5uVar.d) && Intrinsics.f(this.e, z5uVar.e) && Intrinsics.f(this.f, z5uVar.f) && Intrinsics.f(this.g, z5uVar.g) && this.h.equals(z5uVar.h);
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
        StringBuilder sbW = rr4.w("Item(summary=", this.a, ", concerns=", this.b, ", stoppingPoint=");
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
