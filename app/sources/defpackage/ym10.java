package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ym10 implements an10 {
    public final List a;
    public final rkx b;

    public ym10(List list, rkx rkxVar) {
        list.getClass();
        this.a = list;
        this.b = rkxVar;
    }

    @Override // defpackage.an10
    public final rkx a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ym10)) {
            return false;
        }
        ym10 ym10Var = (ym10) obj;
        return Intrinsics.f(this.a, ym10Var.a) && Intrinsics.f(this.b, ym10Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        rkx rkxVar = this.b;
        return iHashCode + (rkxVar == null ? 0 : rkxVar.hashCode());
    }

    public final String toString() {
        return "ManualClaim(offers=" + this.a + ", currentSub=" + this.b + ")";
    }
}
