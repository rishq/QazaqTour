package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pkt implements rkt {
    public final gng a;

    public pkt(gng gngVar) {
        this.a = gngVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pkt) && Intrinsics.f(this.a, ((pkt) obj).a);
    }

    public final int hashCode() {
        gng gngVar = this.a;
        if (gngVar == null) {
            return 0;
        }
        return gngVar.hashCode();
    }

    public final String toString() {
        return "UpdateSelectedParkingLotSize(selectedParkingLotSize=" + this.a + ")";
    }
}
