package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ekd {
    public final hjd a;
    public final f04 b;
    public final String c;
    public final String d;

    public ekd(hjd hjdVar, f04 f04Var, String str, String str2) {
        this.a = hjdVar;
        this.b = f04Var;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ekd)) {
            return false;
        }
        ekd ekdVar = (ekd) obj;
        return Intrinsics.f(this.a, ekdVar.a) && Intrinsics.f(this.b, ekdVar.b) && this.c.equals(ekdVar.c) && this.d.equals(ekdVar.d);
    }

    public final int hashCode() {
        hjd hjdVar = this.a;
        int iHashCode = (hjdVar == null ? 0 : hjdVar.hashCode()) * 31;
        f04 f04Var = this.b;
        return this.d.hashCode() + fbu.a((iHashCode + (f04Var != null ? f04Var.hashCode() : 0)) * 31, 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FlyoverFragmentUiModel(flyoverAnimationUiModel=");
        sb.append(this.a);
        sb.append(", playPauseUiModel=");
        sb.append(this.b);
        sb.append(", trailLength=");
        return rr4.r(sb, this.c, ", trailElevationGain=", this.d, ")");
    }
}
