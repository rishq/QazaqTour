package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zan implements sy0, xa0 {
    public final boolean a;
    public final sn0 b;
    public final un0 c;

    public zan(boolean z, sn0 sn0Var, un0 un0Var) {
        sn0Var.getClass();
        un0Var.getClass();
        this.a = z;
        this.b = sn0Var;
        this.c = un0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is enabled", new gc0(this.a));
        linkedHashMapW.put("notification medium", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("notification type", new sz0(this.c.getAnalyticsValue()));
        gb0Var.b("notification settings changed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NotificationSettingsChanged : ", sjk.e(new Pair("is_enabled", Boolean.valueOf(this.a)), new Pair("notification_medium", this.b), new Pair("notification_type", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zan)) {
            return false;
        }
        zan zanVar = (zan) obj;
        return this.a == zanVar.a && this.b == zanVar.b && this.c == zanVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "NotificationSettingsChangedEvent(is_enabled=" + this.a + ", notification_medium=" + this.b + ", notification_type=" + this.c + ")";
    }
}
