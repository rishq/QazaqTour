package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ktm extends ul2 {
    public final vie a;

    public ktm(vie vieVar) {
        vieVar.getClass();
        this.a = vieVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ktm) && Intrinsics.f(this.a, ((ktm) obj).a);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return hza.e(this.a, "SetMapTargetLocation(geoCoordinate=", ", reorientNorth=false)");
    }
}
