package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aei {
    public final List a;
    public final zdi b;

    public aei(List list, zdi zdiVar) {
        list.getClass();
        zdiVar.getClass();
        this.a = list;
        this.b = zdiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aei)) {
            return false;
        }
        aei aeiVar = (aei) obj;
        return Intrinsics.f(this.a, aeiVar.a) && Intrinsics.f(this.b, aeiVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LinkedNeighborUpdate(routeUpdates=" + this.a + ", data=" + this.b + ")";
    }
}
