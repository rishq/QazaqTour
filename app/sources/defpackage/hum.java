package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hum implements sy0, xa0 {
    public final Boolean a;
    public final String b;

    public hum(String str, Boolean bool) {
        this.a = bool;
        this.b = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("route loaded", new gc0(this.a.booleanValue()));
        u.C(this.b, "trail id", linkedHashMapW);
        gb0Var.b("navigator watch map shown", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorWatchMapShown : ", sjk.e(new Pair("route_loaded", this.a), new Pair("trail_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hum)) {
            return false;
        }
        hum humVar = (hum) obj;
        return this.a.equals(humVar.a) && this.b.equals(humVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NavigatorWatchMapShownEvent(route_loaded=" + this.a + ", trail_id=" + this.b + ")";
    }
}
