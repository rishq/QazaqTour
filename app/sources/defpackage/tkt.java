package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tkt implements sy0, xa0 {
    public final ed0 a;
    public final ArrayList b;
    public final long c;
    public final long d;
    public final long e;
    public final Long f;

    public tkt(ed0 ed0Var, ArrayList arrayList, long j, long j2, long j3, Long l) {
        ed0Var.getClass();
        this.a = ed0Var;
        this.b = arrayList;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("activity type", new sz0(this.a.getAnalyticsValue()));
        ArrayList arrayList = this.b;
        ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((gr0) it.next()).getAnalyticsValue());
        }
        linkedHashMapW.put("chips selected", new ez0(arrayList2));
        linkedHashMapW.put("num chips displayed", new jz0(this.c));
        linkedHashMapW.put("num chips tapped", new jz0(this.d));
        linkedHashMapW.put("text review length", new jz0(this.e));
        Long l = this.f;
        if (l != null) {
            linkedHashMapW.put("trail id", new jz0(l.longValue()));
        }
        gb0Var.b("review issue reported", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReviewIssueReported : ", sjk.e(new Pair("activity_type", this.a), new Pair("chips_selected", this.b), new Pair("num_chips_displayed", Long.valueOf(this.c)), new Pair("num_chips_tapped", Long.valueOf(this.d)), new Pair("text_review_length", Long.valueOf(this.e)), new Pair("trail_id", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tkt)) {
            return false;
        }
        tkt tktVar = (tkt) obj;
        return this.a == tktVar.a && this.b.equals(tktVar.b) && this.c == tktVar.c && this.d == tktVar.d && this.e == tktVar.e && Intrinsics.f(this.f, tktVar.f);
    }

    public final int hashCode() {
        int iB = u.b(u.b(u.b(jwo.c(this.b, this.a.hashCode() * 31, 31), 31, this.c), 31, this.d), 31, this.e);
        Long l = this.f;
        return iB + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReviewIssueReportedEvent(activity_type=");
        sb.append(this.a);
        sb.append(", chips_selected=");
        sb.append(this.b);
        sb.append(", num_chips_displayed=");
        sb.append(this.c);
        u.B(this.d, ", num_chips_tapped=", ", text_review_length=", sb);
        sb.append(this.e);
        sb.append(", trail_id=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
