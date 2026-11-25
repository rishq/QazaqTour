package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class of4 implements sy0, xa0 {
    public final long a;
    public final String b;
    public final String c;
    public final long d;
    public final String e;
    public final boolean f;
    public final ge0 g;
    public final ie0 h;

    public of4(long j, String str, String str2, long j2, String str3, boolean z, ge0 ge0Var, ie0 ie0Var) {
        str.getClass();
        str3.getClass();
        ie0Var.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = j2;
        this.e = str3;
        this.f = z;
        this.g = ge0Var;
        this.h = ie0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("challenge goal", new jz0(this.a));
        linkedHashMapW.put("challenge id", new sz0(this.b));
        String str = this.c;
        if (str != null) {
            u.C(str, "challenge name", linkedHashMapW);
        }
        linkedHashMapW.put("challenge progress count", new jz0(this.d));
        linkedHashMapW.put("challenge uid", new sz0(this.e));
        linkedHashMapW.put("completed", new gc0(this.f));
        ge0 ge0Var = this.g;
        if (ge0Var != null) {
            linkedHashMapW.put("origin", new sz0(ge0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("state", new sz0(this.h.getAnalyticsValue()));
        gb0Var.b("challenge viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ChallengeViewed : ", sjk.e(new Pair("challenge_goal", Long.valueOf(this.a)), new Pair("challenge_id", this.b), new Pair("challenge_name", this.c), new Pair("challenge_progress_count", Long.valueOf(this.d)), new Pair("challenge_uid", this.e), new Pair("completed", Boolean.valueOf(this.f)), new Pair("origin", this.g), new Pair("state", this.h)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof of4)) {
            return false;
        }
        of4 of4Var = (of4) obj;
        return this.a == of4Var.a && Intrinsics.f(this.b, of4Var.b) && Intrinsics.f(this.c, of4Var.c) && this.d == of4Var.d && Intrinsics.f(this.e, of4Var.e) && this.f == of4Var.f && this.g == of4Var.g && this.h == of4Var.h;
    }

    public final int hashCode() {
        int iA = fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        int iB = jg3.b(fbu.a(u.b((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31, this.e), 31, this.f);
        ge0 ge0Var = this.g;
        return this.h.hashCode() + ((iB + (ge0Var != null ? ge0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "ChallengeViewedEvent(challenge_goal=", ", challenge_id=", this.b);
        cy3.s(sbS, ", challenge_name=", this.c, ", challenge_progress_count=");
        jg3.j(this.d, ", challenge_uid=", this.e, sbS);
        sbS.append(", completed=");
        sbS.append(this.f);
        sbS.append(", origin=");
        sbS.append(this.g);
        sbS.append(", state=");
        sbS.append(this.h);
        sbS.append(")");
        return sbS.toString();
    }
}
