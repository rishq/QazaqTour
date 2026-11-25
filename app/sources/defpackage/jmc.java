package defpackage;

import android.content.Context;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jmc {
    public final Context a;
    public final boolean b;
    public final d4y c;
    public final ene d;
    public final boolean e;
    public final dhb f;
    public final q56 g;
    public final lvp h;
    public final Map i;
    public final long j;
    public final Map k;

    public jmc(Context context, boolean z, d4y d4yVar, ene eneVar, boolean z2, dhb dhbVar, q56 q56Var, lvp lvpVar, Map map, long j, Map map2) {
        context.getClass();
        eneVar.getClass();
        this.a = context;
        this.b = z;
        this.c = d4yVar;
        this.d = eneVar;
        this.e = z2;
        this.f = dhbVar;
        this.g = q56Var;
        this.h = lvpVar;
        this.i = map;
        this.j = j;
        this.k = map2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jmc)) {
            return false;
        }
        jmc jmcVar = (jmc) obj;
        return Intrinsics.f(this.a, jmcVar.a) && this.b == jmcVar.b && this.c.equals(jmcVar.c) && Intrinsics.f(this.d, jmcVar.d) && this.e == jmcVar.e && Intrinsics.f(this.f, jmcVar.f) && this.g.equals(jmcVar.g) && this.h.equals(jmcVar.h) && this.i.equals(jmcVar.i) && this.j == jmcVar.j && this.k.equals(jmcVar.k);
    }

    public final int hashCode() {
        int iB = jg3.b((this.d.hashCode() + ((this.c.hashCode() + jg3.b(this.a.hashCode() * 31, 31, this.b)) * 31)) * 31, 31, this.e);
        dhb dhbVar = this.f;
        return this.k.hashCode() + u.b(yjx.a((this.h.hashCode() + yjx.a((iB + (dhbVar == null ? 0 : dhbVar.hashCode())) * 31, 31, this.g.a)) * 31, 31, this.i), 31, this.j);
    }

    public final String toString() {
        return "FeedParsingResources(context=" + this.a + ", isMetric=" + this.b + ", systemLists=" + this.c + ", getCurrentNetworkConstraintTierUseCase=" + this.d + ", isLoggedIn=" + this.e + ", mapIdentifierLookup=" + this.f + ", outboundConnectionUpdatesMap=" + this.g + ", connectionsIntegrationsUpdates=" + this.h + ", feedItemReactionUpdates=" + this.i + ", currentUserRemoteId=" + this.j + ", reviewCache=" + this.k + ")";
    }
}
