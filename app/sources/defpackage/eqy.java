package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eqy implements sy0, xa0 {
    public final ah0 a;
    public final boolean b;
    public final Boolean c;

    public eqy(ah0 ah0Var, boolean z, Boolean bool) {
        ah0Var.getClass();
        this.a = ah0Var;
        this.b = z;
        this.c = bool;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("device", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("is enabled", new gc0(this.b));
        Boolean bool = this.c;
        if (bool != null) {
            linkedHashMapW.put("oauth 2 enabled", new gc0(bool.booleanValue()));
        }
        gb0Var.b("third party connection changed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ThirdPartyConnectionChanged : ", sjk.e(new Pair("device", this.a), new Pair("is_enabled", Boolean.valueOf(this.b)), new Pair("oauth_2_enabled", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eqy)) {
            return false;
        }
        eqy eqyVar = (eqy) obj;
        return this.a == eqyVar.a && this.b == eqyVar.b && Intrinsics.f(this.c, eqyVar.c);
    }

    public final int hashCode() {
        int iB = jg3.b(this.a.hashCode() * 31, 31, this.b);
        Boolean bool = this.c;
        return iB + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        return "ThirdPartyConnectionChangedEvent(device=" + this.a + ", is_enabled=" + this.b + ", oauth_2_enabled=" + this.c + ")";
    }
}
