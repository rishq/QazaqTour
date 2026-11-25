package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bar implements sy0, xa0, kk3 {
    public final Boolean a;
    public final String b;
    public final mx0 c;

    public bar(Boolean bool, String str, mx0 mx0Var) {
        str.getClass();
        this.a = bool;
        this.b = str;
        this.c = mx0Var;
    }

    @Override // defpackage.kk3
    public final void a(s0f s0fVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("airplane_mode", new gc0(this.a.booleanValue()));
        linkedHashMap.put("device_type", new sz0("Android"));
        linkedHashMap.put("timestamp", new sz0(this.b));
        mx0 mx0Var = this.c;
        if (mx0Var != null) {
            linkedHashMap.put("upsell_trigger", new sz0(mx0Var.getAnalyticsValue()));
        }
        ((xk3) ((wk3) s0fVar.c)).a("pro_reminder_requested", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("airplane mode", new gc0(this.a.booleanValue()));
        linkedHashMapW.put("device type", new sz0("Android"));
        linkedHashMapW.put("timestamp", new sz0(this.b));
        mx0 mx0Var = this.c;
        if (mx0Var != null) {
            linkedHashMapW.put("upsell trigger", new sz0(mx0Var.getAnalyticsValue()));
        }
        gb0Var.b("pro reminder requested", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ProReminderRequested : ", sjk.e(new Pair("airplane_mode", this.a), new Pair("device_type", "Android"), new Pair("source", null), new Pair("timestamp", this.b), new Pair("trigger", null), new Pair("upsell_trigger", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bar)) {
            return false;
        }
        bar barVar = (bar) obj;
        return this.a.equals(barVar.a) && Intrinsics.f(this.b, barVar.b) && this.c == barVar.c;
    }

    public final int hashCode() {
        int iA = fbu.a(((this.a.hashCode() * 31) + 803262031) * 961, 961, this.b);
        mx0 mx0Var = this.c;
        return iA + (mx0Var == null ? 0 : mx0Var.hashCode());
    }

    public final String toString() {
        return "ProReminderRequestedEvent(airplane_mode=" + this.a + ", device_type=Android, source=null, timestamp=" + this.b + ", trigger=null, upsell_trigger=" + this.c + ")";
    }
}
