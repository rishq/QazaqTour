package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class rfx {
    public final Long a;
    public final Long b;

    public rfx(phm phmVar) {
        this.a = phmVar.I();
        this.b = phmVar.H();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rfx)) {
            return false;
        }
        rfx rfxVar = (rfx) obj;
        return Intrinsics.f(this.b, rfxVar.b) && Intrinsics.f(this.a, rfxVar.a);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l != null ? l.hashCode() : 0) * 31;
        Long l2 = this.b;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }
}
