package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class duh {
    public final gf30 a;

    public duh(gf30 gf30Var, int i) {
        this.a = (i & 2) != 0 ? null : gf30Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof duh) && Intrinsics.f(this.a, ((duh) obj).a);
    }

    public final int hashCode() {
        gf30 gf30Var = this.a;
        if (gf30Var == null) {
            return 0;
        }
        return Double.hashCode(gf30Var.a);
    }

    public final String toString() {
        return "LayerZoomVisibilityConfig(maxZoom=null, minZoom=" + this.a + ")";
    }
}
