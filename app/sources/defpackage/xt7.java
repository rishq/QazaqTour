package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xt7 implements sy0, xa0 {
    public final og0 a;
    public final sr0 b;

    public xt7(og0 og0Var, sr0 sr0Var) {
        og0Var.getClass();
        this.a = og0Var;
        this.b = sr0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("error message", new sz0(this.a.getAnalyticsValue()));
        sr0 sr0Var = this.b;
        if (sr0Var != null) {
            linkedHashMapW.put("split type", new sz0(sr0Var.getAnalyticsValue()));
        }
        gb0Var.b("custom route update failed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CustomRouteUpdateFailed : ", sjk.e(new Pair("error_message", this.a), new Pair("split_type", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xt7)) {
            return false;
        }
        xt7 xt7Var = (xt7) obj;
        return this.a == xt7Var.a && this.b == xt7Var.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        sr0 sr0Var = this.b;
        return iHashCode + (sr0Var == null ? 0 : sr0Var.hashCode());
    }

    public final String toString() {
        return "CustomRouteUpdateFailedEvent(error_message=" + this.a + ", split_type=" + this.b + ")";
    }
}
