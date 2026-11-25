package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m1o implements sy0, xa0 {
    public final Boolean a;
    public final ko0 b;
    public final io0 c;

    public m1o(Boolean bool, ko0 ko0Var, io0 io0Var) {
        this.a = bool;
        this.b = ko0Var;
        this.c = io0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is forced", new gc0(this.a.booleanValue()));
        ko0 ko0Var = this.b;
        if (ko0Var != null) {
            linkedHashMapW.put("screen", new sz0(ko0Var.getAnalyticsValue()));
        }
        io0 io0Var = this.c;
        if (io0Var != null) {
            linkedHashMapW.put("screen position", new sz0(io0Var.getAnalyticsValue()));
        }
        gb0Var.b("offline notification shown", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("OfflineNotificationShown : ", sjk.e(new Pair("is_forced", this.a), new Pair("screen", this.b), new Pair("screen_position", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1o)) {
            return false;
        }
        m1o m1oVar = (m1o) obj;
        return this.a.equals(m1oVar.a) && this.b == m1oVar.b && this.c == m1oVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ko0 ko0Var = this.b;
        int iHashCode2 = (iHashCode + (ko0Var == null ? 0 : ko0Var.hashCode())) * 31;
        io0 io0Var = this.c;
        return iHashCode2 + (io0Var != null ? io0Var.hashCode() : 0);
    }

    public final String toString() {
        return "OfflineNotificationShownEvent(is_forced=" + this.a + ", screen=" + this.b + ", screen_position=" + this.c + ")";
    }
}
