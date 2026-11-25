package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j55 implements sy0, xa0 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public j55(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("num follow requests", new jz0(this.a));
        linkedHashMapW.put("num new followers", new jz0(this.b));
        linkedHashMapW.put("num suggested members", new jz0(this.c));
        linkedHashMapW.put("num synced contacts", new jz0(this.d));
        gb0Var.b("community connect page loaded", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityConnectPageLoaded : ", sjk.e(new Pair("num_follow_requests", Long.valueOf(this.a)), new Pair("num_new_followers", Long.valueOf(this.b)), new Pair("num_suggested_members", Long.valueOf(this.c)), new Pair("num_synced_contacts", Long.valueOf(this.d))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j55)) {
            return false;
        }
        j55 j55Var = (j55) obj;
        return this.a == j55Var.a && this.b == j55Var.b && this.c == j55Var.c && this.d == j55Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + u.b(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "CommunityConnectPageLoadedEvent(num_follow_requests=", ", num_new_followers=");
        sbP.append(this.b);
        u.B(this.c, ", num_suggested_members=", ", num_synced_contacts=", sbP);
        return d6e.r(sbP, ")", this.d);
    }
}
