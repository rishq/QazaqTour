package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class loz implements sy0, xa0, bzw {
    public final qv0 a;
    public final wv0 b;
    public final Long c;
    public final uv0 d;
    public final Boolean e;
    public final long f;

    public loz(qv0 qv0Var, wv0 wv0Var, Long l, uv0 uv0Var, Boolean bool, long j) {
        uv0Var.getClass();
        this.a = qv0Var;
        this.b = wv0Var;
        this.c = l;
        this.d = uv0Var;
        this.e = bool;
        this.f = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        qv0 qv0Var = this.a;
        if (qv0Var != null) {
            linkedHashMapW.put("action taken", new sz0(qv0Var.getAnalyticsValue()));
        }
        wv0 wv0Var = this.b;
        if (wv0Var != null) {
            linkedHashMapW.put("conditions screen", new sz0(wv0Var.getAnalyticsValue()));
        }
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("cta index", new jz0(l.longValue()));
        }
        linkedHashMapW.put("cta type", new sz0(this.d.getAnalyticsValue()));
        linkedHashMapW.put("is peak", new gc0(this.e.booleanValue()));
        linkedHashMapW.put("trail id", new jz0(this.f));
        gb0Var.b("trail details conditions cta tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsConditionsCTATapped : ", sjk.e(new Pair("action_taken", this.a), new Pair("conditions_screen", this.b), new Pair("cta_index", this.c), new Pair("cta_type", this.d), new Pair("is_peak", this.e), new Pair("trail_id", Long.valueOf(this.f))));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        qv0 qv0Var = this.a;
        if (qv0Var != null) {
            linkedHashMap.put("action_taken", new sz0(qv0Var.getAnalyticsValue()));
        }
        wv0 wv0Var = this.b;
        if (wv0Var != null) {
            linkedHashMap.put("conditions_screen", new sz0(wv0Var.getAnalyticsValue()));
        }
        Long l = this.c;
        if (l != null) {
            linkedHashMap.put("cta_index", new jz0(l.longValue()));
        }
        linkedHashMap.put("cta_type", new sz0(this.d.getAnalyticsValue()));
        linkedHashMap.put("is_peak", new gc0(this.e.booleanValue()));
        linkedHashMap.put("trail_id", new jz0(this.f));
        c6jVar.x("Trail_Details_Conditions_Cta_Tapped", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof loz)) {
            return false;
        }
        loz lozVar = (loz) obj;
        return this.a == lozVar.a && this.b == lozVar.b && Intrinsics.f(this.c, lozVar.c) && this.d == lozVar.d && this.e.equals(lozVar.e) && this.f == lozVar.f;
    }

    public final int hashCode() {
        qv0 qv0Var = this.a;
        int iHashCode = (qv0Var == null ? 0 : qv0Var.hashCode()) * 31;
        wv0 wv0Var = this.b;
        int iHashCode2 = (iHashCode + (wv0Var == null ? 0 : wv0Var.hashCode())) * 31;
        Long l = this.c;
        return Long.hashCode(this.f) + cy3.c(this.e, (this.d.hashCode() + ((iHashCode2 + (l != null ? l.hashCode() : 0)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "TrailDetailsConditionsCTATappedEvent(action_taken=" + this.a + ", conditions_screen=" + this.b + ", cta_index=" + this.c + ", cta_type=" + this.d + ", is_peak=" + this.e + ", trail_id=" + this.f + ")";
    }
}
