package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eon implements sy0, xa0, bzw {
    public final Long a;
    public final Long b;
    public final eo0 c;
    public final Boolean d;

    public eon(Long l, Long l2, eo0 eo0Var, Boolean bool) {
        eo0Var.getClass();
        this.a = l;
        this.b = l2;
        this.c = eo0Var;
        this.d = bool;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("existing identified entries", new jz0(l.longValue()));
        }
        Long l2 = this.b;
        if (l2 != null) {
            linkedHashMapW.put("existing offline entries", new jz0(l2.longValue()));
        }
        linkedHashMapW.put("observation id entry point", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("online", new gc0(this.d.booleanValue()));
        gb0Var.b("observation id logbook viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ObservationIDLogbookViewed : ", sjk.e(new Pair("existing_identified_entries", this.a), new Pair("existing_offline_entries", this.b), new Pair("observation_id_entry_point", this.c), new Pair("online", this.d)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Long l = this.a;
        if (l != null) {
            linkedHashMap.put("existing_identified_entries", new jz0(l.longValue()));
        }
        Long l2 = this.b;
        if (l2 != null) {
            linkedHashMap.put("existing_offline_entries", new jz0(l2.longValue()));
        }
        linkedHashMap.put("observation_id_entry_point", new sz0(this.c.getAnalyticsValue()));
        linkedHashMap.put("online", new gc0(this.d.booleanValue()));
        c6jVar.x("Observation_Id_Logbook_Viewed", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eon)) {
            return false;
        }
        eon eonVar = (eon) obj;
        return Intrinsics.f(this.a, eonVar.a) && Intrinsics.f(this.b, eonVar.b) && this.c == eonVar.c && this.d.equals(eonVar.d);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.b;
        return this.d.hashCode() + ((this.c.hashCode() + ((iHashCode + (l2 != null ? l2.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sbD = phd.d("ObservationIDLogbookViewedEvent(existing_identified_entries=", this.a, ", existing_offline_entries=", this.b, ", observation_id_entry_point=");
        sbD.append(this.c);
        sbD.append(", online=");
        sbD.append(this.d);
        sbD.append(")");
        return sbD.toString();
    }
}
