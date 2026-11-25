package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e5a implements sy0, xa0, kk3 {
    public final Boolean a;
    public final qh0 b;
    public final String c;

    public e5a(Boolean bool, qh0 qh0Var, String str) {
        qh0Var.getClass();
        this.a = bool;
        this.b = qh0Var;
        this.c = str;
    }

    @Override // defpackage.kk3
    public final void a(s0f s0fVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("airplane_mode", new gc0(this.a.booleanValue()));
        linkedHashMap.put("device_type", new sz0("Android"));
        linkedHashMap.put("embedded_upsell_trigger", new sz0(this.b.getAnalyticsValue()));
        linkedHashMap.put("timestamp", new sz0(this.c));
        ((xk3) ((wk3) s0fVar.c)).a("Embedded_Pro_Reminder_Requested", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("airplane mode", new gc0(this.a.booleanValue()));
        linkedHashMapW.put("device type", new sz0("Android"));
        linkedHashMapW.put("embedded upsell trigger", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("timestamp", new sz0(this.c));
        gb0Var.b("embedded pro reminder requested", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("EmbeddedProReminderRequested : ", sjk.e(new Pair("airplane_mode", this.a), new Pair("device_type", "Android"), new Pair("embedded_upsell_trigger", this.b), new Pair("timestamp", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e5a)) {
            return false;
        }
        e5a e5aVar = (e5a) obj;
        return this.a.equals(e5aVar.a) && this.b == e5aVar.b && this.c.equals(e5aVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (((this.a.hashCode() * 31) + 803262031) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EmbeddedProReminderRequestedEvent(airplane_mode=");
        sb.append(this.a);
        sb.append(", device_type=Android, embedded_upsell_trigger=");
        sb.append(this.b);
        sb.append(", timestamp=");
        return u.p(sb, this.c, ")");
    }
}
