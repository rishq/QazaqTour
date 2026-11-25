package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rpm implements sy0, xa0 {
    public final in0 a;
    public final String b;
    public final ol0 c;
    public final Boolean d;

    public rpm(in0 in0Var, String str, ol0 ol0Var, Boolean bool) {
        this.a = in0Var;
        this.b = str;
        this.c = ol0Var;
        this.d = bool;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        in0 in0Var = this.a;
        if (in0Var != null) {
            linkedHashMapW.put("failure reason", new sz0(in0Var.getAnalyticsValue()));
        }
        String str = this.b;
        if (str != null) {
            u.C(str, "map id", linkedHashMapW);
        }
        ol0 ol0Var = this.c;
        if (ol0Var != null) {
            linkedHashMapW.put("map type", new sz0(ol0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("route loaded", new gc0(this.d.booleanValue()));
        gb0Var.b("navigator start failed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorStartFailed : ", sjk.e(new Pair("failure_reason", this.a), new Pair("map_id", this.b), new Pair("map_type", this.c), new Pair("route_loaded", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rpm)) {
            return false;
        }
        rpm rpmVar = (rpm) obj;
        return this.a == rpmVar.a && Intrinsics.f(this.b, rpmVar.b) && this.c == rpmVar.c && this.d.equals(rpmVar.d);
    }

    public final int hashCode() {
        in0 in0Var = this.a;
        int iHashCode = (in0Var == null ? 0 : in0Var.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ol0 ol0Var = this.c;
        return this.d.hashCode() + ((iHashCode2 + (ol0Var != null ? ol0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "NavigatorStartFailedEvent(failure_reason=" + this.a + ", map_id=" + this.b + ", map_type=" + this.c + ", route_loaded=" + this.d + ")";
    }
}
