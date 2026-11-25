package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bg7 {
    public final rie a;
    public final double b;

    public bg7(rie rieVar, double d) {
        rieVar.getClass();
        this.a = rieVar;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bg7)) {
            return false;
        }
        bg7 bg7Var = (bg7) obj;
        return Intrinsics.f(this.a, bg7Var.a) && qt8.b(this.b, bg7Var.b);
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomRouteEditorMapBoundsState(visibleViewBounds=" + this.a + ", bearing=" + qt8.c(this.b) + ")";
    }
}
