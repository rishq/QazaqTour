package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rxt implements sy0, xa0 {
    public final Long a;
    public final String b;
    public final boolean c;
    public final sr0 d;

    public rxt(Long l, String str, boolean z, sr0 sr0Var) {
        str.getClass();
        sr0Var.getClass();
        this.a = l;
        this.b = str;
        this.c = z;
        this.d = sr0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        linkedHashMapW.put("feedback", new sz0(this.b));
        linkedHashMapW.put("helpful rating", new gc0(this.c));
        linkedHashMapW.put("split type", new sz0(this.d.getAnalyticsValue()));
        gb0Var.b("route assistant feedback submitted", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("RouteAssistantFeedbackSubmitted : ", sjk.e(new Pair("custom_route_id", this.a), new Pair("feedback", this.b), new Pair("helpful_rating", Boolean.valueOf(this.c)), new Pair("split_type", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rxt)) {
            return false;
        }
        rxt rxtVar = (rxt) obj;
        return Intrinsics.f(this.a, rxtVar.a) && Intrinsics.f(this.b, rxtVar.b) && this.c == rxtVar.c && this.d == rxtVar.d;
    }

    public final int hashCode() {
        Long l = this.a;
        return this.d.hashCode() + jg3.b(fbu.a((l == null ? 0 : l.hashCode()) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("RouteAssistantFeedbackSubmittedEvent(custom_route_id=", this.a, ", feedback=", this.b, ", helpful_rating=");
        sbG.append(this.c);
        sbG.append(", split_type=");
        sbG.append(this.d);
        sbG.append(")");
        return sbG.toString();
    }
}
