package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o57 implements sy0, xa0 {
    public final mg0 a;
    public final Boolean b;

    public o57(mg0 mg0Var, Boolean bool) {
        this.a = mg0Var;
        this.b = bool;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        mg0 mg0Var = this.a;
        if (mg0Var != null) {
            linkedHashMapW.put("entry point", new sz0(mg0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("trail loaded", new gc0(this.b.booleanValue()));
        gb0Var.b("custom route builder entered", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CustomRouteBuilderEntered : ", sjk.e(new Pair("entry_point", this.a), new Pair("map_location", null), new Pair("trail_loaded", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o57)) {
            return false;
        }
        o57 o57Var = (o57) obj;
        return this.a == o57Var.a && this.b.equals(o57Var.b);
    }

    public final int hashCode() {
        mg0 mg0Var = this.a;
        return this.b.hashCode() + ((mg0Var == null ? 0 : mg0Var.hashCode()) * 961);
    }

    public final String toString() {
        return "CustomRouteBuilderEnteredEvent(entry_point=" + this.a + ", map_location=null, trail_loaded=" + this.b + ")";
    }
}
