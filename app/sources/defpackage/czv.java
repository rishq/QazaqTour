package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class czv implements sy0, xa0, bzw {
    public final ws0 a;
    public final ys0 b;
    public final Long c;

    public czv(ws0 ws0Var, ys0 ys0Var, Long l) {
        this.a = ws0Var;
        this.b = ys0Var;
        this.c = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ws0 ws0Var = this.a;
        if (ws0Var != null) {
            linkedHashMapW.put("share target", new sz0(ws0Var.getAnalyticsValue()));
        }
        ys0 ys0Var = this.b;
        if (ys0Var != null) {
            linkedHashMapW.put("source", new sz0(ys0Var.getAnalyticsValue()));
        }
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("source id", new jz0(l.longValue()));
        }
        gb0Var.b("share get link succeeded", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ShareGetLinkSucceeded : ", sjk.e(new Pair("share_target", this.a), new Pair("source", this.b), new Pair("source_id", this.c)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ws0 ws0Var = this.a;
        if (ws0Var != null) {
            linkedHashMap.put("share_target", new sz0(ws0Var.getAnalyticsValue()));
        }
        ys0 ys0Var = this.b;
        if (ys0Var != null) {
            linkedHashMap.put("source", new sz0(ys0Var.getAnalyticsValue()));
        }
        Long l = this.c;
        if (l != null) {
            linkedHashMap.put("source_id", new jz0(l.longValue()));
        }
        c6jVar.x("Share_Get_Link_Succeeded", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof czv)) {
            return false;
        }
        czv czvVar = (czv) obj;
        return this.a == czvVar.a && this.b == czvVar.b && Intrinsics.f(this.c, czvVar.c);
    }

    public final int hashCode() {
        ws0 ws0Var = this.a;
        int iHashCode = (ws0Var == null ? 0 : ws0Var.hashCode()) * 31;
        ys0 ys0Var = this.b;
        int iHashCode2 = (iHashCode + (ys0Var == null ? 0 : ys0Var.hashCode())) * 31;
        Long l = this.c;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShareGetLinkSucceededEvent(share_target=");
        sb.append(this.a);
        sb.append(", source=");
        sb.append(this.b);
        sb.append(", source_id=");
        return h18.m(sb, this.c, ")");
    }
}
