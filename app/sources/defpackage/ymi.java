package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ymi implements sy0, xa0 {
    public final Long a;
    public final Long b;
    public final Long c;
    public final Long d;

    public ymi(Long l, Long l2, Long l3, Long l4) {
        this.a = l;
        this.b = l2;
        this.c = l3;
        this.d = l4;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("completed item count", new jz0(this.a.longValue()));
        linkedHashMapW.put("item count", new jz0(this.b.longValue()));
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("list id", new jz0(l.longValue()));
        }
        Long l2 = this.d;
        if (l2 != null) {
            linkedHashMapW.put("owner id", new jz0(l2.longValue()));
        }
        gb0Var.b("list progress tracker opened", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ListProgressTrackerOpened : ", sjk.e(new Pair("completed_item_count", this.a), new Pair("item_count", this.b), new Pair("list_id", this.c), new Pair("owner_id", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ymi)) {
            return false;
        }
        ymi ymiVar = (ymi) obj;
        return this.a.equals(ymiVar.a) && this.b.equals(ymiVar.b) && Intrinsics.f(this.c, ymiVar.c) && Intrinsics.f(this.d, ymiVar.d);
    }

    public final int hashCode() {
        int iE = coi.e(this.b, this.a.hashCode() * 31, 31);
        Long l = this.c;
        int iHashCode = (iE + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.d;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbD = phd.d("ListProgressTrackerOpenedEvent(completed_item_count=", this.a, ", item_count=", this.b, ", list_id=");
        sbD.append(this.c);
        sbD.append(", owner_id=");
        sbD.append(this.d);
        sbD.append(")");
        return sbD.toString();
    }
}
