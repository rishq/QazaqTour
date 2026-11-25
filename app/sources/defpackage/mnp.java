package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mnp implements sy0, xa0 {
    public final Boolean a;
    public final String b;

    public mnp(String str, Boolean bool) {
        str.getClass();
        this.a = bool;
        this.b = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("downloaded", new gc0(this.a.booleanValue()));
        linkedHashMapW.put("park id", new sz0(this.b));
        gb0Var.b("park welcome modal viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ParkWelcomeModalViewed : ", sjk.e(new Pair("downloaded", this.a), new Pair(mcp.ParkIdAttributeKey, this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mnp)) {
            return false;
        }
        mnp mnpVar = (mnp) obj;
        return this.a.equals(mnpVar.a) && Intrinsics.f(this.b, mnpVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ParkWelcomeModalViewedEvent(downloaded=" + this.a + ", park_id=" + this.b + ")";
    }
}
