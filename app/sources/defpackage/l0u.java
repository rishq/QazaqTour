package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class l0u implements b80 {
    public final azt a;

    public l0u(azt aztVar) {
        this.a = aztVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l0u) && Intrinsics.f(this.a, ((l0u) obj).a);
    }

    public final int hashCode() {
        azt aztVar = this.a;
        if (aztVar == null) {
            return 0;
        }
        return aztVar.hashCode();
    }

    public final String toString() {
        return "RouteDirectionsTrailComponent(directions=" + this.a + ")";
    }
}
