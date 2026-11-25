package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class onw {
    public final String a;
    public final Double b;
    public final Integer c;
    public final int d;
    public final Double e;

    public onw(String str, Double d, Integer num, int i, Double d2) {
        str.getClass();
        this.a = str;
        this.b = d;
        this.c = num;
        this.d = i;
        this.e = d2;
    }

    public static onw a(onw onwVar, String str, Double d, Integer num, int i, Double d2, int i2) {
        if ((i2 & 1) != 0) {
            str = onwVar.a;
        }
        String str2 = str;
        if ((i2 & 2) != 0) {
            d = onwVar.b;
        }
        Double d3 = d;
        if ((i2 & 4) != 0) {
            num = onwVar.c;
        }
        Integer num2 = num;
        if ((i2 & 8) != 0) {
            i = onwVar.d;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            d2 = onwVar.e;
        }
        onwVar.getClass();
        str2.getClass();
        return new onw(str2, d3, num2, i3, d2);
    }

    public final Double b() {
        return this.b;
    }

    public final Integer c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof onw)) {
            return false;
        }
        onw onwVar = (onw) obj;
        return Intrinsics.f(this.a, onwVar.a) && Intrinsics.f(this.b, onwVar.b) && Intrinsics.f(this.c, onwVar.c) && this.d == onwVar.d && Intrinsics.f(this.e, onwVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Integer num = this.c;
        int iA = d6e.a(this.d, (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31, 31);
        Double d2 = this.e;
        return iA + (d2 != null ? d2.hashCode() : 0);
    }

    public final String toString() {
        return "SmootherAnalyticData(smootherVersion=" + this.a + ", distanceFromTrailSum=" + this.b + ", trailSessionPointsRecorded=" + this.c + ", offTrackCount=" + this.d + ", residualsAvg=" + this.e + ")";
    }

    public /* synthetic */ onw(String str) {
        this(str, null, null, 0, Double.valueOf(0.0d));
    }
}
