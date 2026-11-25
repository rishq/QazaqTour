package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@lmv
public final class wp20 {
    public static final vp20 Companion = new vp20();
    public final Long a;
    public final Long b;
    public final Double c;
    public final Long d;
    public final Long e;
    public final Long f;
    public final Float g;
    public final Integer h;

    public /* synthetic */ wp20(int i, Long l, Long l2, Double d, Long l3, Long l4, Long l5, Float f, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = l;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = d;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = l3;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = l4;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = l5;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = f;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wp20)) {
            return false;
        }
        wp20 wp20Var = (wp20) obj;
        return Intrinsics.f(this.a, wp20Var.a) && Intrinsics.f(this.b, wp20Var.b) && Intrinsics.f(this.c, wp20Var.c) && Intrinsics.f(this.d, wp20Var.d) && Intrinsics.f(this.e, wp20Var.e) && Intrinsics.f(this.f, wp20Var.f) && Intrinsics.f(this.g, wp20Var.g) && Intrinsics.f(this.h, wp20Var.h);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.b;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Double d = this.c;
        int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
        Long l3 = this.d;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.e;
        int iHashCode5 = (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.f;
        int iHashCode6 = (iHashCode5 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Float f = this.g;
        int iHashCode7 = (iHashCode6 + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.h;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbD = phd.d("VitalsRemoteConfig(smoothnessIdleThresholdMs=", this.a, ", smoothnessHeldIdleThresholdMs=", this.b, ", jankHeuristicMultiplier=");
        sbD.append(this.c);
        sbD.append(", screenLoadIdleThresholdMs=");
        sbD.append(this.d);
        sbD.append(", screenLoadTimeoutMs=");
        coi.t(sbD, this.e, ", screenLoadNavTimeoutMs=", this.f, ", smoothnessFrameTracePctEnabled=");
        sbD.append(this.g);
        sbD.append(", spanLimit=");
        sbD.append(this.h);
        sbD.append(")");
        return sbD.toString();
    }
}
