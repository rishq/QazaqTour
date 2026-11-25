package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@lmv
public final class v88 {
    public static final u88 Companion = new u88();
    public final Float a;
    public final Long b;
    public final Integer c;
    public final Integer d;
    public final Integer e;
    public final Integer f;
    public final Long g;

    public /* synthetic */ v88(int i, Float f, Long l, Integer num, Integer num2, Integer num3, Integer num4, Long l2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = f;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = num2;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = num3;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = num4;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = l2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v88)) {
            return false;
        }
        v88 v88Var = (v88) obj;
        return Intrinsics.f(this.a, v88Var.a) && Intrinsics.f(this.b, v88Var.b) && Intrinsics.f(this.c, v88Var.c) && Intrinsics.f(this.d, v88Var.d) && Intrinsics.f(this.e, v88Var.e) && Intrinsics.f(this.f, v88Var.f) && Intrinsics.f(this.g, v88Var.g);
    }

    public final int hashCode() {
        Float f = this.a;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.c;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.d;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.e;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.f;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Long l2 = this.g;
        return iHashCode6 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DataRemoteConfig(pctThermalStatusEnabled=");
        sb.append(this.a);
        sb.append(", networkRequestSpanTimeoutMs=");
        sb.append(this.b);
        sb.append(", maxCustomSpansPerSession=");
        sh5.x(sb, this.c, ", maxInternalSpansPerSession=", this.d, ", maxNetworkSpansPerSession=");
        sh5.x(sb, this.e, ", maxSpanEventsPerSessionPart=", this.f, ", periodicCacheIntervalMs=");
        return h18.m(sb, this.g, ")");
    }
}
