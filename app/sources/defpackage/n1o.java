package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n1o implements sy0, xa0 {
    public final ko0 a;
    public final io0 b;

    public n1o(ko0 ko0Var, io0 io0Var) {
        this.a = ko0Var;
        this.b = io0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is refresh", new gc0(true));
        ko0 ko0Var = this.a;
        if (ko0Var != null) {
            linkedHashMapW.put("screen", new sz0(ko0Var.getAnalyticsValue()));
        }
        io0 io0Var = this.b;
        if (io0Var != null) {
            linkedHashMapW.put("screen position", new sz0(io0Var.getAnalyticsValue()));
        }
        gb0Var.b("offline notification tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("OfflineNotificationTapped : ", sjk.e(new Pair("is_refresh", Boolean.TRUE), new Pair("screen", this.a), new Pair("screen_position", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1o)) {
            return false;
        }
        n1o n1oVar = (n1o) obj;
        Object obj2 = Boolean.TRUE;
        return obj2.equals(obj2) && this.a == n1oVar.a && this.b == n1oVar.b;
    }

    public final int hashCode() {
        int iHashCode = Boolean.TRUE.hashCode() * 31;
        ko0 ko0Var = this.a;
        int iHashCode2 = (iHashCode + (ko0Var == null ? 0 : ko0Var.hashCode())) * 31;
        io0 io0Var = this.b;
        return iHashCode2 + (io0Var != null ? io0Var.hashCode() : 0);
    }

    public final String toString() {
        return "OfflineNotificationTappedEvent(is_refresh=" + Boolean.TRUE + ", screen=" + this.a + ", screen_position=" + this.b + ")";
    }
}
