package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aon implements sy0, xa0, kk3 {
    public final Boolean a;
    public final eo0 b;
    public final Boolean c;

    public aon(Boolean bool, eo0 eo0Var, Boolean bool2) {
        this.a = bool;
        this.b = eo0Var;
        this.c = bool2;
    }

    @Override // defpackage.kk3
    public final void a(s0f s0fVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Boolean bool = this.a;
        if (bool != null) {
            linkedHashMap.put("new_badge_on_observation", new gc0(bool.booleanValue()));
        }
        eo0 eo0Var = this.b;
        if (eo0Var != null) {
            linkedHashMap.put("observation_id_entry_point", new sz0(eo0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("online", new gc0(this.c.booleanValue()));
        ((xk3) ((wk3) s0fVar.c)).a("Observation_Id_Clicked", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Boolean bool = this.a;
        if (bool != null) {
            linkedHashMapW.put("new badge on observation", new gc0(bool.booleanValue()));
        }
        eo0 eo0Var = this.b;
        if (eo0Var != null) {
            linkedHashMapW.put("observation id entry point", new sz0(eo0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("online", new gc0(this.c.booleanValue()));
        gb0Var.b("observation id clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ObservationIDClicked : ", sjk.e(new Pair("new_badge_on_observation", this.a), new Pair("observation_id_entry_point", this.b), new Pair("online", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aon)) {
            return false;
        }
        aon aonVar = (aon) obj;
        return Intrinsics.f(this.a, aonVar.a) && this.b == aonVar.b && this.c.equals(aonVar.c);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        eo0 eo0Var = this.b;
        return this.c.hashCode() + ((iHashCode + (eo0Var != null ? eo0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ObservationIDClickedEvent(new_badge_on_observation=" + this.a + ", observation_id_entry_point=" + this.b + ", online=" + this.c + ")";
    }
}
