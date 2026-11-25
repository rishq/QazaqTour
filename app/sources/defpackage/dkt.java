package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dkt implements sy0, xa0 {
    public final String a;
    public final String b;
    public final ay0 c;

    public dkt(String str, String str2, ay0 ay0Var) {
        str.getClass();
        str2.getClass();
        ay0Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = ay0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("review id", new sz0(this.a));
        linkedHashMapW.put("trail id", new sz0(this.b));
        linkedHashMapW.put("vote action", new sz0(this.c.getAnalyticsValue()));
        gb0Var.b("review helpful vote updated", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReviewHelpfulVoteUpdated : ", sjk.e(new Pair("review_id", this.a), new Pair("trail_id", this.b), new Pair("vote_action", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dkt)) {
            return false;
        }
        dkt dktVar = (dkt) obj;
        return Intrinsics.f(this.a, dktVar.a) && Intrinsics.f(this.b, dktVar.b) && this.c == dktVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ReviewHelpfulVoteUpdatedEvent(review_id=", this.a, ", trail_id=", this.b, ", vote_action=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
