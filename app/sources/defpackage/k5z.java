package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class k5z {
    public final guh a;
    public final g4z b;

    public k5z(guh guhVar, g4z g4zVar) {
        this.a = guhVar;
        this.b = g4zVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k5z)) {
            return false;
        }
        k5z k5zVar = (k5z) obj;
        return this.a.equals(k5zVar.a) && Intrinsics.f(this.b, k5zVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        g4z g4zVar = this.b;
        return iHashCode + (g4zVar == null ? 0 : g4zVar.hashCode());
    }

    public final String toString() {
        return "TargetConfig(layoutCoordinates=" + this.a + ", anchoringOverride=" + this.b + ")";
    }
}
