package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qpj implements sy0, xa0 {
    public final al0 a;
    public final cl0 b;
    public final Long c;
    public final kl0 d;
    public final Long e;

    public qpj(al0 al0Var, cl0 cl0Var, Long l, kl0 kl0Var, Long l2) {
        al0Var.getClass();
        this.a = al0Var;
        this.b = cl0Var;
        this.c = l;
        this.d = kl0Var;
        this.e = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("map base layer", new sz0(this.a.getAnalyticsValue()));
        cl0 cl0Var = this.b;
        if (cl0Var != null) {
            linkedHashMapW.put("map drawer location", new sz0(cl0Var.getAnalyticsValue()));
        }
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("map id", new jz0(l.longValue()));
        }
        kl0 kl0Var = this.d;
        if (kl0Var != null) {
            linkedHashMapW.put("page", new sz0(kl0Var.getAnalyticsValue()));
        }
        Long l2 = this.e;
        if (l2 != null) {
            linkedHashMapW.put("trail id", new jz0(l2.longValue()));
        }
        gb0Var.b("map base layer tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapBaseLayerTapped : ", sjk.e(new Pair("entry_menu", null), new Pair("map_base_layer", this.a), new Pair("map_drawer_location", this.b), new Pair("map_id", this.c), new Pair("page", this.d), new Pair("trail_id", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qpj)) {
            return false;
        }
        qpj qpjVar = (qpj) obj;
        return this.a == qpjVar.a && this.b == qpjVar.b && Intrinsics.f(this.c, qpjVar.c) && this.d == qpjVar.d && Intrinsics.f(this.e, qpjVar.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        cl0 cl0Var = this.b;
        int iHashCode2 = (iHashCode + (cl0Var == null ? 0 : cl0Var.hashCode())) * 31;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        kl0 kl0Var = this.d;
        int iHashCode4 = (iHashCode3 + (kl0Var == null ? 0 : kl0Var.hashCode())) * 31;
        Long l2 = this.e;
        return iHashCode4 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapBaseLayerTappedEvent(entry_menu=null, map_base_layer=");
        sb.append(this.a);
        sb.append(", map_drawer_location=");
        sb.append(this.b);
        sb.append(", map_id=");
        sb.append(this.c);
        sb.append(", page=");
        sb.append(this.d);
        sb.append(", trail_id=");
        return h18.m(sb, this.e, ")");
    }
}
