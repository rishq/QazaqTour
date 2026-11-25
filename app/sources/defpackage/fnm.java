package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fnm implements sy0, xa0 {
    public final long a;
    public final long b;
    public final boolean c;
    public final Boolean d;
    public final long e;

    public fnm(long j, long j2, boolean z, Boolean bool, long j3) {
        this.a = j;
        this.b = j2;
        this.c = z;
        this.d = bool;
        this.e = j3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("battery end percentage", new jz0(this.a));
        linkedHashMapW.put("battery start percentage", new jz0(this.b));
        linkedHashMapW.put("low power mode enabled", new gc0(this.c));
        linkedHashMapW.put("screen on lock enabled", new gc0(this.d.booleanValue()));
        linkedHashMapW.put("segment time seconds", new jz0(this.e));
        gb0Var.b("navigator segment ended", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorSegmentEnded : ", sjk.e(new Pair("battery_end_percentage", Long.valueOf(this.a)), new Pair("battery_start_percentage", Long.valueOf(this.b)), new Pair("live_activity_status", null), new Pair("low_power_mode_enabled", Boolean.valueOf(this.c)), new Pair("screen_on_lock_enabled", this.d), new Pair("segment_time_seconds", Long.valueOf(this.e))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fnm)) {
            return false;
        }
        fnm fnmVar = (fnm) obj;
        return this.a == fnmVar.a && this.b == fnmVar.b && this.c == fnmVar.c && this.d.equals(fnmVar.d) && this.e == fnmVar.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + cy3.c(this.d, jg3.b(u.b(Long.hashCode(this.a) * 31, 961, this.b), 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "NavigatorSegmentEndedEvent(battery_end_percentage=", ", battery_start_percentage=");
        sbP.append(this.b);
        sbP.append(", live_activity_status=null, low_power_mode_enabled=");
        sbP.append(this.c);
        sbP.append(", screen_on_lock_enabled=");
        sbP.append(this.d);
        sbP.append(", segment_time_seconds=");
        return d6e.r(sbP, ")", this.e);
    }
}
