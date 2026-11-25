package defpackage;

import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class irs implements sy0, xa0 {
    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        gb0Var.b("rei connect membership page viewed", u.w(gb0Var));
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReiConnectMembershipPageViewed : ", rjk.b(new Pair("source", null)));
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof irs);
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        return "ReiConnectMembershipPageViewedEvent(source=null)";
    }
}
