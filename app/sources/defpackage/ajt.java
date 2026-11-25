package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ajt implements sy0, xa0 {
    public final ed0 a;
    public final long b;
    public final Long c;

    public ajt(ed0 ed0Var, long j, Long l) {
        this.a = ed0Var;
        this.b = j;
        this.c = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ed0 ed0Var = this.a;
        if (ed0Var != null) {
            linkedHashMapW.put("activity type", new sz0(ed0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("num stars clicked", new jz0(this.b));
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        gb0Var.b("review flow stars clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReviewFlowStarsClicked : ", sjk.e(new Pair("activity_type", this.a), new Pair("num_stars_clicked", Long.valueOf(this.b)), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ajt)) {
            return false;
        }
        ajt ajtVar = (ajt) obj;
        return this.a == ajtVar.a && this.b == ajtVar.b && Intrinsics.f(this.c, ajtVar.c);
    }

    public final int hashCode() {
        ed0 ed0Var = this.a;
        int iB = u.b((ed0Var == null ? 0 : ed0Var.hashCode()) * 31, 31, this.b);
        Long l = this.c;
        return iB + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "ReviewFlowStarsClickedEvent(activity_type=" + this.a + ", num_stars_clicked=" + this.b + ", trail_id=" + this.c + ")";
    }
}
