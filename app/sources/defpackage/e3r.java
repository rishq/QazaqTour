package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class e3r implements f3r {
    public final y2r a;
    public final y2r b;

    public e3r(y2r y2rVar, y2r y2rVar2) {
        y2rVar.getClass();
        this.a = y2rVar;
        this.b = y2rVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e3r)) {
            return false;
        }
        e3r e3rVar = (e3r) obj;
        return Intrinsics.f(this.a, e3rVar.a) && Intrinsics.f(this.b, e3rVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        y2r y2rVar = this.b;
        return iHashCode + (y2rVar == null ? 0 : y2rVar.hashCode());
    }

    public final String toString() {
        return "OwnsPlus(peakOffer=" + this.a + ", plusResubscribeOffer=" + this.b + ")";
    }
}
