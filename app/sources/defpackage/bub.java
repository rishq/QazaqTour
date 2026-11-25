package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bub implements eub {
    public final pu20 a;

    public bub(pu20 pu20Var) {
        pu20Var.getClass();
        this.a = pu20Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bub) && Intrinsics.f(this.a, ((bub) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "WaypointCategoryPicker(viewState=" + this.a + ")";
    }
}
