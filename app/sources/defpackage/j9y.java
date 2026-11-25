package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j9y implements sy0, xa0 {
    public final wu0 a;
    public final kl0 b;

    public j9y(wu0 wu0Var, kl0 kl0Var) {
        wu0Var.getClass();
        this.a = wu0Var;
        this.b = kl0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("action taken", new sz0(this.a.getAnalyticsValue()));
        kl0 kl0Var = this.b;
        if (kl0Var != null) {
            linkedHashMapW.put("map location", new sz0(kl0Var.getAnalyticsValue()));
        }
        gb0Var.b("take me there distance threshold exceeded action taken", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TakeMeThereDistanceThresholdExceededActionTaken : ", sjk.e(new Pair("action_taken", this.a), new Pair("map_location", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j9y)) {
            return false;
        }
        j9y j9yVar = (j9y) obj;
        return this.a == j9yVar.a && this.b == j9yVar.b;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        kl0 kl0Var = this.b;
        return iHashCode + (kl0Var == null ? 0 : kl0Var.hashCode());
    }

    public final String toString() {
        return "TakeMeThereDistanceThresholdExceededActionTakenEvent(action_taken=" + this.a + ", map_location=" + this.b + ")";
    }
}
