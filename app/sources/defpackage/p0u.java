package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class p0u {
    public final azt a;
    public final List b;

    public p0u(azt aztVar, List list) {
        aztVar.getClass();
        list.getClass();
        this.a = aztVar;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0u)) {
            return false;
        }
        p0u p0uVar = (p0u) obj;
        return Intrinsics.f(this.a, p0uVar.a) && Intrinsics.f(this.b, p0uVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RouteDirectionsWithMetadata(routeDirections=" + this.a + ", pois=" + this.b + ")";
    }
}
