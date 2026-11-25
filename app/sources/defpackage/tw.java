package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tw {
    public final String a;
    public final Integer b;
    public final Integer c;
    public final sw d;
    public final xty e;

    public tw(String str, Integer num, Integer num2, sw swVar, xty xtyVar) {
        this.a = str;
        this.b = num;
        this.c = num2;
        this.d = swVar;
        this.e = xtyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tw)) {
            return false;
        }
        tw twVar = (tw) obj;
        return Intrinsics.f(this.a, twVar.a) && Intrinsics.f(this.b, twVar.b) && Intrinsics.f(this.c, twVar.c) && this.d == twVar.d && Intrinsics.f(this.e, twVar.e);
    }

    public final int hashCode() {
        int iHashCode = 0;
        String str = this.a;
        int iHashCode2 = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        sw swVar = this.d;
        int iHashCode5 = (iHashCode4 + (swVar == null ? 0 : swVar.hashCode())) * 31;
        xty xtyVar = this.e;
        if (xtyVar != null) {
            long j = xtyVar.a;
            vu9 vu9Var = wu9.c;
            iHashCode = Long.hashCode(j);
        }
        return iHashCode5 + iHashCode;
    }

    public final String toString() {
        return "AgeRestrictionInfo(installId=" + this.a + ", ageLower=" + this.b + ", ageUpper=" + this.c + ", userStatus=" + this.d + ", mostRecentApproval=" + this.e + ")";
    }
}
