package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r0h implements sy0, xa0 {
    public final wj0 a;

    public r0h(wj0 wj0Var) {
        wj0Var.getClass();
        this.a = wj0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("banner source", new sz0(this.a.getAnalyticsValue()));
        gb0Var.b("invite friends banner viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("InviteFriendsBannerViewed : ", rjk.b(new Pair("banner_source", this.a)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof r0h) && this.a == ((r0h) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "InviteFriendsBannerViewedEvent(banner_source=" + this.a + ")";
    }
}
