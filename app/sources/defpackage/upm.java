package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class upm implements sy0, xa0 {
    public final String a;
    public final boolean b;
    public final String c;
    public final String d;
    public final Boolean e;
    public final String f;

    public upm(String str, boolean z, String str2, String str3, Boolean bool, String str4) {
        d6e.z(str, str2, str3, str4);
        this.a = str;
        this.b = z;
        this.c = str2;
        this.d = str3;
        this.e = bool;
        this.f = str4;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("activity type", new sz0(this.a));
        linkedHashMapW.put("low power mode enabled", new gc0(this.b));
        linkedHashMapW.put("map id", new sz0(this.c));
        linkedHashMapW.put("navigator session timestamp", new sz0(this.d));
        linkedHashMapW.put("screen on lock enabled", new gc0(this.e.booleanValue()));
        linkedHashMapW.put("trail id", new sz0(this.f));
        gb0Var.b("navigator started", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorStarted : ", sjk.e(new Pair("activity_type", this.a), new Pair("low_power_mode_enabled", Boolean.valueOf(this.b)), new Pair("map_downloaded", null), new Pair("map_id", this.c), new Pair("navigator_session_timestamp", this.d), new Pair("screen_on_lock_enabled", this.e), new Pair("trail_id", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof upm)) {
            return false;
        }
        upm upmVar = (upm) obj;
        return Intrinsics.f(this.a, upmVar.a) && this.b == upmVar.b && Intrinsics.f(this.c, upmVar.c) && Intrinsics.f(this.d, upmVar.d) && this.e.equals(upmVar.e) && Intrinsics.f(this.f, upmVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + cy3.c(this.e, fbu.a(fbu.a(jg3.b(this.a.hashCode() * 31, 961, this.b), 31, this.c), 31, this.d), 31);
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.b, "NavigatorStartedEvent(activity_type=", this.a, ", low_power_mode_enabled=", ", map_downloaded=null, map_id=");
        rr4.B(sbR, this.c, ", navigator_session_timestamp=", this.d, ", screen_on_lock_enabled=");
        sbR.append(this.e);
        sbR.append(", trail_id=");
        sbR.append(this.f);
        sbR.append(")");
        return sbR.toString();
    }
}
