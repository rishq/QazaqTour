package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zqf implements sy0, xa0 {
    public final Long a;
    public final String b;
    public final vei c;
    public final Long d;

    public zqf(Long l, String str, vei veiVar, Long l2) {
        this.a = l;
        this.b = str;
        this.c = veiVar;
        this.d = l2;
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
            u.C(str, "event id", linkedHashMapW);
        }
        vei veiVar = this.c;
        ArrayList arrayList = new ArrayList(jz4.q(10, veiVar));
        Iterator<E> it = veiVar.iterator();
        while (it.hasNext()) {
            arrayList.add(((kj0) it.next()).getAnalyticsValue());
        }
        rr4.D(arrayList, linkedHashMapW, "fields changed");
        Long l2 = this.d;
        if (l2 != null) {
            linkedHashMapW.put("trail id", new jz0(l2.longValue()));
        }
        gb0Var.b("hike event edited", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("HikeEventEdited : ", sjk.e(new Pair("custom_route_id", this.a), new Pair("event_id", this.b), new Pair("fields_changed", this.c), new Pair("trail_id", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zqf)) {
            return false;
        }
        zqf zqfVar = (zqf) obj;
        return Intrinsics.f(this.a, zqfVar.a) && Intrinsics.f(this.b, zqfVar.b) && this.c.equals(zqfVar.c) && Intrinsics.f(this.d, zqfVar.d);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31)) * 31;
        Long l2 = this.d;
        return iHashCode2 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("HikeEventEditedEvent(custom_route_id=", this.a, ", event_id=", this.b, ", fields_changed=");
        sbG.append(this.c);
        sbG.append(", trail_id=");
        sbG.append(this.d);
        sbG.append(")");
        return sbG.toString();
    }
}
