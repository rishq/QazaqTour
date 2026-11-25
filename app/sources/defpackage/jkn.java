package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class jkn {
    public static final ikn Companion = new ikn();
    public final Double a;
    public final Double b;
    public final Double c;
    public final Long d;
    public final Long e;
    public final Integer f;

    public /* synthetic */ jkn(int i, Double d, Double d2, Double d3, Long l, Long l2, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = d;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = d2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = d3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = l;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = l2;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jkn)) {
            return false;
        }
        jkn jknVar = (jkn) obj;
        return Intrinsics.f(this.a, jknVar.a) && Intrinsics.f(this.b, jknVar.b) && Intrinsics.f(this.c, jknVar.c) && Intrinsics.f(this.d, jknVar.d) && Intrinsics.f(this.e, jknVar.e) && Intrinsics.f(this.f, jknVar.f);
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d2 = this.b;
        int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
        Double d3 = this.c;
        int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
        Long l = this.d;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.e;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.f;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "ObservationApiRequest(latitude=" + this.a + ", longitude=" + this.b + ", elevation=" + this.c + ", datetimeSecs=" + this.d + ", trailId=" + this.e + ", maxFree=" + this.f + ")";
    }

    public jkn(Double d, Double d2, Double d3, Long l, Long l2, Integer num) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = l;
        this.e = l2;
        this.f = num;
    }
}
