package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dit implements sy0, xa0 {
    public final ed0 a;
    public final Long b;

    public dit(ed0 ed0Var, Long l) {
        this.a = ed0Var;
        this.b = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ed0 ed0Var = this.a;
        if (ed0Var != null) {
            linkedHashMapW.put("activity type", new sz0(ed0Var.getAnalyticsValue()));
        }
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        gb0Var.b("review flow add photo clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReviewFlowAddPhotoClicked : ", sjk.e(new Pair("activity_type", this.a), new Pair("trail_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dit)) {
            return false;
        }
        dit ditVar = (dit) obj;
        return this.a == ditVar.a && Intrinsics.f(this.b, ditVar.b);
    }

    public final int hashCode() {
        ed0 ed0Var = this.a;
        int iHashCode = (ed0Var == null ? 0 : ed0Var.hashCode()) * 31;
        Long l = this.b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "ReviewFlowAddPhotoClickedEvent(activity_type=" + this.a + ", trail_id=" + this.b + ")";
    }
}
