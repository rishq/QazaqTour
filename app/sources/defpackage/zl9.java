package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zl9 {
    public final wm9 a;
    public final Double b;

    public zl9(wm9 wm9Var, Double d) {
        wm9Var.getClass();
        this.a = wm9Var;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zl9)) {
            return false;
        }
        zl9 zl9Var = (zl9) obj;
        return Intrinsics.f(this.a, zl9Var.a) && Intrinsics.f(this.b, zl9Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Double d = this.b;
        return iHashCode + (d == null ? 0 : d.hashCode());
    }

    public final String toString() {
        return "DownloadButtonState(downloadMapButtonViewState=" + this.a + ", userDistanceToTrailInMiles=" + this.b + ")";
    }
}
