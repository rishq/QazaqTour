package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y1a {
    public final List a;
    public final qq4 b;

    public y1a(List list, qq4 qq4Var) {
        list.getClass();
        this.a = list;
        this.b = qq4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y1a)) {
            return false;
        }
        y1a y1aVar = (y1a) obj;
        return Intrinsics.f(this.a, y1aVar.a) && Intrinsics.f(this.b, y1aVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        qq4 qq4Var = this.b;
        return iHashCode + (qq4Var == null ? 0 : qq4Var.hashCode());
    }

    public final String toString() {
        return "ElevationModeResult(climbs=" + this.a + ", pill=" + this.b + ")";
    }
}
