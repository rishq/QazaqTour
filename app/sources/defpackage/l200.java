package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class l200 {
    public static final l200 c = new l200(f99.a, false);
    public final h99 a;
    public final boolean b;

    public l200(h99 h99Var, boolean z) {
        h99Var.getClass();
        this.a = h99Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l200)) {
            return false;
        }
        l200 l200Var = (l200) obj;
        return Intrinsics.f(this.a, l200Var.a) && this.b == l200Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TrailDetailsStaticMapViewState(detailsStaticMapViewState=" + this.a + ", showOnTrailDirectionsCta=" + this.b + ")";
    }
}
