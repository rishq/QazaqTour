package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rpe implements spe {
    public final rje a;
    public final boolean b;

    public rpe(rje rjeVar, boolean z) {
        rjeVar.getClass();
        this.a = rjeVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rpe)) {
            return false;
        }
        rpe rpeVar = (rpe) obj;
        return Intrinsics.f(this.a, rpeVar.a) && this.b == rpeVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(geoJsonIsochrone=" + this.a + ", isCacheHit=" + this.b + ")";
    }
}
