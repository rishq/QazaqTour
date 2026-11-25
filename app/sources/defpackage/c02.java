package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c02 implements sy0, xa0 {
    public final yl0 a;
    public final String b;

    public c02(yl0 yl0Var, String str) {
        yl0Var.getClass();
        this.a = yl0Var;
        this.b = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("modal type", new sz0(this.a.getAnalyticsValue()));
        String str = this.b;
        if (str != null) {
            u.C(str, "network type", linkedHashMapW);
        }
        gb0Var.b("area download modal shown", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("AreaDownloadModalShown : ", sjk.e(new Pair("modal_type", this.a), new Pair("network_type", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c02)) {
            return false;
        }
        c02 c02Var = (c02) obj;
        return this.a == c02Var.a && Intrinsics.f(this.b, c02Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "AreaDownloadModalShownEvent(modal_type=" + this.a + ", network_type=" + this.b + ")";
    }
}
