package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class rkm implements fhm {
    public final a4u b;

    public rkm(a4u a4uVar) {
        a4uVar.getClass();
        this.b = a4uVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rkm) && Intrinsics.f(this.b, ((rkm) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "RoutePreviewAvailable(routePreviewState=" + this.b + ")";
    }
}
