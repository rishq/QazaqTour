package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class fhy implements jhy {
    public final qgy a;
    public final ehy b;

    public fhy(qgy qgyVar, ehy ehyVar) {
        qgyVar.getClass();
        this.a = qgyVar;
        this.b = ehyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fhy)) {
            return false;
        }
        fhy fhyVar = (fhy) obj;
        return Intrinsics.f(this.a, fhyVar.a) && this.b == fhyVar.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ehy ehyVar = this.b;
        return iHashCode + (ehyVar == null ? 0 : ehyVar.hashCode());
    }

    public final String toString() {
        return "Error(terrainHeaderViewState=" + this.a + ", errorType=" + this.b + ")";
    }
}
