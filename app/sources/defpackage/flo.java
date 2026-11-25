package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class flo implements mlo {
    public final t2a a;

    public flo(t2a t2aVar) {
        this.a = t2aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof flo) && Intrinsics.f(this.a, ((flo) obj).a);
    }

    public final int hashCode() {
        t2a t2aVar = this.a;
        if (t2aVar == null) {
            return 0;
        }
        return t2aVar.hashCode();
    }

    public final String toString() {
        return "OnElevationGraphPointSelect(elevationPoint=" + this.a + ")";
    }
}
