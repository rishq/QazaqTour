package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rri implements sy0, xa0 {
    public final ok0 a;

    public rri(ok0 ok0Var) {
        ok0Var.getClass();
        this.a = ok0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("live share end time prompt location", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("live share end time extended", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("LiveShareEndTimeExtended : ", sjk.e(new Pair("live_share_end_time_prompt_location", this.a), new Pair("opted_in", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rri) && this.a == ((rri) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    public final String toString() {
        return "LiveShareEndTimeExtendedEvent(live_share_end_time_prompt_location=" + this.a + ", opted_in=null)";
    }
}
