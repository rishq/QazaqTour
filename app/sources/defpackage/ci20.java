package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ci20 implements sy0, xa0 {
    public final String a;
    public final am0 b;
    public final Boolean c;
    public final String d;
    public final qx0 e;

    public ci20(String str, am0 am0Var, Boolean bool, String str2, qx0 qx0Var, int i) {
        str = (i & 1) != 0 ? null : str;
        am0Var = (i & 2) != 0 ? null : am0Var;
        bool = (i & 4) != 0 ? null : bool;
        str2 = (i & 8) != 0 ? null : str2;
        qx0Var.getClass();
        this.a = str;
        this.b = am0Var;
        this.c = bool;
        this.d = str2;
        this.e = qx0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "inspirational list type", linkedHashMapW);
        }
        am0 am0Var = this.b;
        if (am0Var != null) {
            linkedHashMapW.put("navigated from", new sz0(am0Var.getAnalyticsValue()));
        }
        Boolean bool = this.c;
        if (bool != null) {
            linkedHashMapW.put("owned by user", new gc0(bool.booleanValue()));
        }
        String str2 = this.d;
        if (str2 != null) {
            u.C(str2, "page slug", linkedHashMapW);
        }
        linkedHashMapW.put("video location", new sz0(this.e.getAnalyticsValue()));
        gb0Var.b("video play tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("VideoPlayTapped : ", sjk.e(new Pair("inspirational_list_type", this.a), new Pair("navigated_from", this.b), new Pair("owned_by_user", this.c), new Pair("page_slug", this.d), new Pair("video_location", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ci20)) {
            return false;
        }
        ci20 ci20Var = (ci20) obj;
        return Intrinsics.f(this.a, ci20Var.a) && this.b == ci20Var.b && Intrinsics.f(this.c, ci20Var.c) && Intrinsics.f(this.d, ci20Var.d) && this.e == ci20Var.e;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        am0 am0Var = this.b;
        int iHashCode2 = (iHashCode + (am0Var == null ? 0 : am0Var.hashCode())) * 31;
        Boolean bool = this.c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.d;
        return this.e.hashCode() + ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoPlayTappedEvent(inspirational_list_type=");
        sb.append(this.a);
        sb.append(", navigated_from=");
        sb.append(this.b);
        sb.append(", owned_by_user=");
        phd.m(sb, this.c, ", page_slug=", this.d, ", video_location=");
        sb.append(this.e);
        sb.append(")");
        return sb.toString();
    }
}
