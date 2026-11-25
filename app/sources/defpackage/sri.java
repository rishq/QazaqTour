package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sri implements sy0, xa0 {
    public final ql0 a;
    public final wq0 b;

    public sri(ql0 ql0Var, wq0 wq0Var) {
        ql0Var.getClass();
        wq0Var.getClass();
        this.a = ql0Var;
        this.b = wq0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("message type", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("reminder type", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("live share end time reminder", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("LiveShareEndTimeReminder : ", sjk.e(new Pair("message_type", this.a), new Pair("reminder_type", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sri)) {
            return false;
        }
        sri sriVar = (sri) obj;
        return this.a == sriVar.a && this.b == sriVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LiveShareEndTimeReminderEvent(message_type=" + this.a + ", reminder_type=" + this.b + ")";
    }
}
