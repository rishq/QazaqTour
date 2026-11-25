package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wfm implements sy0, xa0 {
    public final long a;
    public final Boolean b;
    public final ym0 c;
    public final Boolean d;

    public wfm(long j, Boolean bool, ym0 ym0Var, Boolean bool2) {
        ym0Var.getClass();
        this.a = j;
        this.b = bool;
        this.c = ym0Var;
        this.d = bool2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("battery level", new jz0(this.a));
        linkedHashMapW.put("is in airplane mode", new gc0(this.b.booleanValue()));
        linkedHashMapW.put("navigator state", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("screen on lock enabled", new gc0(this.d.booleanValue()));
        gb0Var.b("navigator low battery", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorLowBattery : ", sjk.e(new Pair("battery_level", Long.valueOf(this.a)), new Pair("has_network_connection", null), new Pair("is_in_airplane_mode", this.b), new Pair("navigator_state", this.c), new Pair("screen_on_lock_enabled", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wfm)) {
            return false;
        }
        wfm wfmVar = (wfm) obj;
        return this.a == wfmVar.a && this.b.equals(wfmVar.b) && this.c == wfmVar.c && this.d.equals(wfmVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + cy3.c(this.b, Long.hashCode(this.a) * 961, 31)) * 31);
    }

    public final String toString() {
        return "NavigatorLowBatteryEvent(battery_level=" + this.a + ", has_network_connection=null, is_in_airplane_mode=" + this.b + ", navigator_state=" + this.c + ", screen_on_lock_enabled=" + this.d + ")";
    }
}
