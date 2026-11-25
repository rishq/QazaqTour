package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d3r implements f3r {
    public final x2r a;
    public final y2r b;

    public d3r(x2r x2rVar, y2r y2rVar) {
        this.a = x2rVar;
        this.b = y2rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d3r)) {
            return false;
        }
        d3r d3rVar = (d3r) obj;
        return this.a.equals(d3rVar.a) && Intrinsics.f(this.b, d3rVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.a.hashCode() * 31;
        y2r y2rVar = this.b;
        return iHashCode + (y2rVar == null ? 0 : y2rVar.hashCode());
    }

    public final String toString() {
        return "OwnsPeak(plusDowngradeOffer=" + this.a + ", peakResubscribeOffer=" + this.b + ")";
    }
}
