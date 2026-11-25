package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hon implements sy0, xa0, bzw {
    public final eo0 a;
    public final Long b;
    public final String c;

    public hon(eo0 eo0Var, Long l, String str) {
        str.getClass();
        this.a = eo0Var;
        this.b = l;
        this.c = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        eo0 eo0Var = this.a;
        if (eo0Var != null) {
            linkedHashMapW.put("observation id entry point", new sz0(eo0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("probability", new jz0(this.b.longValue()));
        linkedHashMapW.put("specimen common name", new sz0(this.c));
        gb0Var.b("observation id results page viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ObservationIDResultsPageViewed : ", sjk.e(new Pair("observation_id_entry_point", this.a), new Pair("probability", this.b), new Pair("specimen_common_name", this.c)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        eo0 eo0Var = this.a;
        if (eo0Var != null) {
            linkedHashMap.put("observation_id_entry_point", new sz0(eo0Var.getAnalyticsValue()));
        }
        linkedHashMap.put("probability", new jz0(this.b.longValue()));
        linkedHashMap.put("specimen_common_name", new sz0(this.c));
        c6jVar.x("Observation_Id_Results_Page_Viewed", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hon)) {
            return false;
        }
        hon honVar = (hon) obj;
        return this.a == honVar.a && this.b.equals(honVar.b) && Intrinsics.f(this.c, honVar.c);
    }

    public final int hashCode() {
        eo0 eo0Var = this.a;
        return this.c.hashCode() + coi.e(this.b, (eo0Var == null ? 0 : eo0Var.hashCode()) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ObservationIDResultsPageViewedEvent(observation_id_entry_point=");
        sb.append(this.a);
        sb.append(", probability=");
        sb.append(this.b);
        sb.append(", specimen_common_name=");
        return u.p(sb, this.c, ")");
    }
}
