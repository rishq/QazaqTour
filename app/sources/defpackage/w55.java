package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w55 implements sy0, xa0, kk3 {
    public final ye0 a;
    public final we0 b;

    public w55(ye0 ye0Var, we0 we0Var) {
        ye0Var.getClass();
        we0Var.getClass();
        this.a = ye0Var;
        this.b = we0Var;
    }

    @Override // defpackage.kk3
    public final void a(s0f s0fVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("contacts_source", new sz0(this.a.getAnalyticsValue()));
        linkedHashMap.put("sync_location", new sz0(this.b.getAnalyticsValue()));
        ((xk3) ((wk3) s0fVar.c)).a("Community_Contacts_Sync_Clicked", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("contacts source", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("sync location", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("community contacts sync clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityContactsSyncClicked : ", sjk.e(new Pair("contacts_source", this.a), new Pair("sync_location", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w55)) {
            return false;
        }
        w55 w55Var = (w55) obj;
        return this.a == w55Var.a && this.b == w55Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CommunityContactsSyncClickedEvent(contacts_source=" + this.a + ", sync_location=" + this.b + ")";
    }
}
