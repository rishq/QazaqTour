package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p01 {
    public static final p01 c = new p01(isg.H(new o01[0]), false);
    public final tfg a;
    public final boolean b;

    public p01(tfg tfgVar, boolean z) {
        tfgVar.getClass();
        this.a = tfgVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p01)) {
            return false;
        }
        p01 p01Var = (p01) obj;
        return Intrinsics.f(this.a, p01Var.a) && this.b == p01Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.b.hashCode() * 31);
    }

    public final String toString() {
        return "AnalyticsToolboxViewState(events=" + this.a + ", isOverlayVisible=" + this.b + ")";
    }
}
