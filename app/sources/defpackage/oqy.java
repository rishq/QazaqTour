package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oqy implements sy0, xa0, kk3 {
    public final ah0 a;
    public final Long b;
    public final Boolean c;
    public final Long d;

    public oqy(ah0 ah0Var, Long l, Boolean bool, Long l2) {
        ah0Var.getClass();
        this.a = ah0Var;
        this.b = l;
        this.c = bool;
        this.d = l2;
    }

    @Override // defpackage.kk3
    public final void a(s0f s0fVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("device", new sz0(this.a.getAnalyticsValue()));
        linkedHashMap.put("map_remote_id", new jz0(this.b.longValue()));
        linkedHashMap.put("sent_by_user", new gc0(this.c.booleanValue()));
        Long l = this.d;
        if (l != null) {
            linkedHashMap.put("trail_id", new jz0(l.longValue()));
        }
        ((xk3) ((wk3) s0fVar.c)).a("Third_Party_Route_Sent", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("device", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("map remote id", new jz0(this.b.longValue()));
        linkedHashMapW.put("sent by user", new gc0(this.c.booleanValue()));
        Long l = this.d;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        gb0Var.b("third party route sent", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ThirdPartyRouteSent : ", sjk.e(new Pair("device", this.a), new Pair("map_remote_id", this.b), new Pair("sent_by_user", this.c), new Pair("trail_id", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oqy)) {
            return false;
        }
        oqy oqyVar = (oqy) obj;
        return this.a == oqyVar.a && this.b.equals(oqyVar.b) && this.c.equals(oqyVar.c) && Intrinsics.f(this.d, oqyVar.d);
    }

    public final int hashCode() {
        int iC = cy3.c(this.c, coi.e(this.b, this.a.hashCode() * 31, 31), 31);
        Long l = this.d;
        return iC + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "ThirdPartyRouteSentEvent(device=" + this.a + ", map_remote_id=" + this.b + ", sent_by_user=" + this.c + ", trail_id=" + this.d + ")";
    }
}
