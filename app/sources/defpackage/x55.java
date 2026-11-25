package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x55 implements sy0, xa0 {
    public final ye0 a;
    public final we0 b;

    public x55(ye0 ye0Var, we0 we0Var) {
        ye0Var.getClass();
        we0Var.getClass();
        this.a = ye0Var;
        this.b = we0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("contacts source", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("is disconnected", new gc0(false));
        linkedHashMapW.put("is refreshed", new gc0(false));
        linkedHashMapW.put("num contacts", new jz0(-1L));
        linkedHashMapW.put("num registered contacts", new jz0(-1L));
        linkedHashMapW.put("sync location", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("community contacts synced", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        Pair pair = new Pair("contacts_source", this.a);
        Boolean bool = Boolean.FALSE;
        return fbu.l("CommunityContactsSynced : ", sjk.e(pair, new Pair("is_disconnected", bool), new Pair("is_refreshed", bool), new Pair("num_contacts", -1L), new Pair("num_registered_contacts", -1L), new Pair("sync_location", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x55)) {
            return false;
        }
        x55 x55Var = (x55) obj;
        return this.a == x55Var.a && this.b == x55Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + u.b(u.b(jg3.b(jg3.b(this.a.hashCode() * 31, 31, false), 31, false), 31, -1L), 31, -1L);
    }

    public final String toString() {
        return "CommunityContactsSyncedEvent(contacts_source=" + this.a + ", is_disconnected=false, is_refreshed=false, num_contacts=-1, num_registered_contacts=-1, sync_location=" + this.b + ")";
    }
}
