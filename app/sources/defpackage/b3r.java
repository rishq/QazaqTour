package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b3r implements f3r {
    public final y2r a;
    public final y2r b;

    public b3r(y2r y2rVar, y2r y2rVar2) {
        y2rVar.getClass();
        y2rVar2.getClass();
        this.a = y2rVar;
        this.b = y2rVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b3r)) {
            return false;
        }
        b3r b3rVar = (b3r) obj;
        return Intrinsics.f(this.a, b3rVar.a) && Intrinsics.f(this.b, b3rVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "IsFree(plusOffer=" + this.a + ", peakOffer=" + this.b + ")";
    }
}
