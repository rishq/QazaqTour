package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v8m implements sy0, xa0 {
    public final cm0 a;
    public final String b;

    public v8m(cm0 cm0Var, String str) {
        this.a = cm0Var;
        this.b = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        cm0 cm0Var = this.a;
        if (cm0Var != null) {
            linkedHashMapW.put("navigator controls location", new sz0(cm0Var.getAnalyticsValue()));
        }
        String str = this.b;
        if (str != null) {
            u.C(str, "trail id", linkedHashMapW);
        }
        gb0Var.b("navigator confirmation window keep navigating tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorConfirmationWindowKeepNavigatingTapped : ", sjk.e(new Pair("navigator_controls_location", this.a), new Pair("trail_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v8m)) {
            return false;
        }
        v8m v8mVar = (v8m) obj;
        return this.a == v8mVar.a && Intrinsics.f(this.b, v8mVar.b);
    }

    public final int hashCode() {
        cm0 cm0Var = this.a;
        int iHashCode = (cm0Var == null ? 0 : cm0Var.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "NavigatorConfirmationWindowKeepNavigatingTappedEvent(navigator_controls_location=" + this.a + ", trail_id=" + this.b + ")";
    }
}
