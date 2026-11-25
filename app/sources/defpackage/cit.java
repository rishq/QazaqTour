package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class cit implements sy0, xa0 {
    public final String a;
    public final Long b;

    public cit(Long l, String str) {
        str.getClass();
        this.a = str;
        this.b = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("activity type", new sz0(this.a));
        linkedHashMapW.put("trail id", new jz0(this.b.longValue()));
        gb0Var.b("review flow activity type clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReviewFlowActivityTypeClicked : ", sjk.e(new Pair("activity_type", this.a), new Pair("trail_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cit)) {
            return false;
        }
        cit citVar = (cit) obj;
        return Intrinsics.f(this.a, citVar.a) && this.b.equals(citVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ReviewFlowActivityTypeClickedEvent(activity_type=" + this.a + ", trail_id=" + this.b + ")";
    }
}
