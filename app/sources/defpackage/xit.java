package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xit implements sy0, xa0 {
    public final ed0 a;
    public final Boolean b;
    public final Long c;

    public xit(ed0 ed0Var, Boolean bool, Long l) {
        this.a = ed0Var;
        this.b = bool;
        this.c = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ed0 ed0Var = this.a;
        if (ed0Var != null) {
            linkedHashMapW.put("activity type", new sz0(ed0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("settings tapped", new gc0(this.b.booleanValue()));
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        gb0Var.b("review flow photo access cta tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReviewFlowPhotoAccessCTATapped : ", sjk.e(new Pair("activity_type", this.a), new Pair("settings_tapped", this.b), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xit)) {
            return false;
        }
        xit xitVar = (xit) obj;
        return this.a == xitVar.a && this.b.equals(xitVar.b) && Intrinsics.f(this.c, xitVar.c);
    }

    public final int hashCode() {
        ed0 ed0Var = this.a;
        int iC = cy3.c(this.b, (ed0Var == null ? 0 : ed0Var.hashCode()) * 31, 31);
        Long l = this.c;
        return iC + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReviewFlowPhotoAccessCTATappedEvent(activity_type=");
        sb.append(this.a);
        sb.append(", settings_tapped=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return h18.m(sb, this.c, ")");
    }
}
