package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gtq implements b80 {
    public final List a;
    public final pmq b;

    public gtq(List list, pmq pmqVar) {
        list.getClass();
        this.a = list;
        this.b = pmqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gtq)) {
            return false;
        }
        gtq gtqVar = (gtq) obj;
        return Intrinsics.f(this.a, gtqVar.a) && Intrinsics.f(this.b, gtqVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        pmq pmqVar = this.b;
        return iHashCode + (pmqVar == null ? 0 : pmqVar.hashCode());
    }

    public final String toString() {
        return "PoisTrailComponent(pois=" + this.a + ", displayHints=" + this.b + ")";
    }
}
