package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d02 implements sy0, xa0 {
    public final wl0 a;
    public final yl0 b;
    public final String c;

    public d02(wl0 wl0Var, yl0 yl0Var, String str) {
        wl0Var.getClass();
        yl0Var.getClass();
        this.a = wl0Var;
        this.b = yl0Var;
        this.c = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("modal cta", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("modal type", new sz0(this.b.getAnalyticsValue()));
        String str = this.c;
        if (str != null) {
            u.C(str, "network type", linkedHashMapW);
        }
        gb0Var.b("area download modal tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("AreaDownloadModalTapped : ", sjk.e(new Pair("modal_cta", this.a), new Pair("modal_type", this.b), new Pair("network_type", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d02)) {
            return false;
        }
        d02 d02Var = (d02) obj;
        return this.a == d02Var.a && this.b == d02Var.b && Intrinsics.f(this.c, d02Var.c);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AreaDownloadModalTappedEvent(modal_cta=");
        sb.append(this.a);
        sb.append(", modal_type=");
        sb.append(this.b);
        sb.append(", network_type=");
        return u.p(sb, this.c, ")");
    }
}
