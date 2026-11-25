package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class trj implements sy0, xa0 {
    public final Long a;
    public final String b;

    public trj(int i, Long l, String str) {
        l = (i & 1) != 0 ? null : l;
        str = (i & 2) != 0 ? null : str;
        this.a = l;
        this.b = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("custom route id", new jz0(l.longValue()));
        }
        String str = this.b;
        if (str != null) {
            u.C(str, "map id", linkedHashMapW);
        }
        gb0Var.b("map card clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MapCardClicked : ", sjk.e(new Pair("custom_route_id", this.a), new Pair("map_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof trj)) {
            return false;
        }
        trj trjVar = (trj) obj;
        return Intrinsics.f(this.a, trjVar.a) && Intrinsics.f(this.b, trjVar.b);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "MapCardClickedEvent(custom_route_id=" + this.a + ", map_id=" + this.b + ")";
    }
}
