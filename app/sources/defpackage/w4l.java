package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w4l implements sy0, xa0 {
    public final ul0 a;
    public final Boolean b;
    public final String c;

    public w4l(ul0 ul0Var, Boolean bool, String str, int i) {
        bool = (i & 4) != 0 ? null : bool;
        str = (i & 8) != 0 ? null : str;
        this.a = ul0Var;
        this.b = bool;
        this.c = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        ul0 ul0Var = this.a;
        if (ul0Var != null) {
            linkedHashMapW.put("mobile screenshot location", new sz0(ul0Var.getAnalyticsValue()));
        }
        Boolean bool = this.b;
        if (bool != null) {
            linkedHashMapW.put("owned by user", new gc0(bool.booleanValue()));
        }
        String str = this.c;
        if (str != null) {
            u.C(str, "owner id", linkedHashMapW);
        }
        gb0Var.b("mobile screenshot taken", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("MobileScreenshotTaken : ", sjk.e(new Pair("blocked", null), new Pair("mobile_screenshot_location", this.a), new Pair("owned_by_user", this.b), new Pair("owner_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w4l)) {
            return false;
        }
        w4l w4lVar = (w4l) obj;
        return this.a == w4lVar.a && Intrinsics.f(this.b, w4lVar.b) && Intrinsics.f(this.c, w4lVar.c);
    }

    public final int hashCode() {
        ul0 ul0Var = this.a;
        int iHashCode = (ul0Var == null ? 0 : ul0Var.hashCode()) * 31;
        Boolean bool = this.b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MobileScreenshotTakenEvent(blocked=null, mobile_screenshot_location=");
        sb.append(this.a);
        sb.append(", owned_by_user=");
        sb.append(this.b);
        sb.append(", owner_id=");
        return u.p(sb, this.c, ")");
    }
}
