package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hf4 implements sy0, xa0 {
    public final long a;
    public final String b;
    public final String c;
    public final long d;
    public final String e;
    public final boolean f;

    public hf4(long j, String str, String str2, long j2, String str3, boolean z) {
        str.getClass();
        str3.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = j2;
        this.e = str3;
        this.f = z;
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
        gb0Var.b("challenge progress viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ChallengeProgressViewed : ", sjk.e(new Pair("challenge_goal", Long.valueOf(this.a)), new Pair("challenge_id", this.b), new Pair("challenge_name", this.c), new Pair("challenge_progress_count", Long.valueOf(this.d)), new Pair("challenge_uid", this.e), new Pair("completed", Boolean.valueOf(this.f))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hf4)) {
            return false;
        }
        hf4 hf4Var = (hf4) obj;
        return this.a == hf4Var.a && Intrinsics.f(this.b, hf4Var.b) && Intrinsics.f(this.c, hf4Var.c) && this.d == hf4Var.d && Intrinsics.f(this.e, hf4Var.e) && this.f == hf4Var.f;
    }

    public final int hashCode() {
        int iA = fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return Boolean.hashCode(this.f) + fbu.a(u.b((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "ChallengeProgressViewedEvent(challenge_goal=", ", challenge_id=", this.b);
        cy3.s(sbS, ", challenge_name=", this.c, ", challenge_progress_count=");
        jg3.j(this.d, ", challenge_uid=", this.e, sbS);
        return coi.m(sbS, ", completed=", this.f, ")");
    }
}
