package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yit implements sy0, xa0 {
    public final ed0 a;
    public final ir0 b;
    public final long c;

    public yit(ed0 ed0Var, ir0 ir0Var, long j) {
        ed0Var.getClass();
        ir0Var.getClass();
        this.a = ed0Var;
        this.b = ir0Var;
        this.c = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("activity type", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("permission type", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("trail id", new jz0(this.c));
        gb0Var.b("review flow photo access granted", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReviewFlowPhotoAccessGranted : ", sjk.e(new Pair("activity_type", this.a), new Pair("permission_type", this.b), new Pair("trail_id", Long.valueOf(this.c))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yit)) {
            return false;
        }
        yit yitVar = (yit) obj;
        return this.a == yitVar.a && this.b == yitVar.b && this.c == yitVar.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReviewFlowPhotoAccessGrantedEvent(activity_type=");
        sb.append(this.a);
        sb.append(", permission_type=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return d6e.r(sb, ")", this.c);
    }
}
