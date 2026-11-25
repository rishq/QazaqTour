package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jh20 implements sy0, xa0 {
    public final String a;
    public final am0 b;
    public final String c;
    public final qx0 d;

    public jh20(String str, am0 am0Var, String str2, qx0 qx0Var) {
        qx0Var.getClass();
        this.a = str;
        this.b = am0Var;
        this.c = str2;
        this.d = qx0Var;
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
        linkedHashMapW.put("page slug", new sz0(this.c));
        linkedHashMapW.put("video location", new sz0(this.d.getAnalyticsValue()));
        gb0Var.b("video display succeeded", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("VideoDisplaySucceeded : ", sjk.e(new Pair("inspirational_list_type", this.a), new Pair("navigated_from", this.b), new Pair("page_slug", this.c), new Pair("video_location", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jh20)) {
            return false;
        }
        jh20 jh20Var = (jh20) obj;
        return Intrinsics.f(this.a, jh20Var.a) && this.b == jh20Var.b && this.c.equals(jh20Var.c) && this.d == jh20Var.d;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        am0 am0Var = this.b;
        return this.d.hashCode() + fbu.a((iHashCode + (am0Var != null ? am0Var.hashCode() : 0)) * 31, 31, this.c);
    }

    public final String toString() {
        return "VideoDisplaySucceededEvent(inspirational_list_type=" + this.a + ", navigated_from=" + this.b + ", page_slug=" + this.c + ", video_location=" + this.d + ")";
    }
}
