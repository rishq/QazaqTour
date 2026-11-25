package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class hbm implements fhm {
    public final wm9 b;
    public final Double c;

    public hbm(wm9 wm9Var, Double d) {
        wm9Var.getClass();
        this.b = wm9Var;
        this.c = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hbm)) {
            return false;
        }
        hbm hbmVar = (hbm) obj;
        return Intrinsics.f(this.b, hbmVar.b) && Intrinsics.f(this.c, hbmVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        Double d = this.c;
        return iHashCode + (d == null ? 0 : d.hashCode());
    }

    public final String toString() {
        return "StateAvailable(state=" + this.b + ", userDistanceToTrailInMiles=" + this.c + ")";
    }
}
