package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nfm implements sy0, xa0 {
    public final ed0 a;
    public final long b;
    public final String c;
    public final boolean d;
    public final String e;

    public nfm(ed0 ed0Var, long j, String str, boolean z, String str2) {
        ed0Var.getClass();
        this.a = ed0Var;
        this.b = j;
        this.c = str;
        this.d = z;
        this.e = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("activity type", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("battery percentage", new jz0(this.b));
        linkedHashMapW.put("map id", new sz0(this.c));
        linkedHashMapW.put("screen on lock enabled", new gc0(this.d));
        linkedHashMapW.put("trail id", new sz0(this.e));
        gb0Var.b("navigator keep screen on toggled", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorKeepScreenOnToggled : ", sjk.e(new Pair("activity_type", this.a), new Pair("battery_percentage", Long.valueOf(this.b)), new Pair("map_id", this.c), new Pair("screen_on_lock_enabled", Boolean.valueOf(this.d)), new Pair("trail_id", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nfm)) {
            return false;
        }
        nfm nfmVar = (nfm) obj;
        return this.a == nfmVar.a && this.b == nfmVar.b && this.c.equals(nfmVar.c) && this.d == nfmVar.d && this.e.equals(nfmVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + jg3.b(fbu.a(u.b(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigatorKeepScreenOnToggledEvent(activity_type=");
        sb.append(this.a);
        sb.append(", battery_percentage=");
        sb.append(this.b);
        sb.append(", map_id=");
        sb.append(this.c);
        sb.append(", screen_on_lock_enabled=");
        sb.append(this.d);
        return u.q(sb, ", trail_id=", this.e, ")");
    }
}
