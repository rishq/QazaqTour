package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class iw6 implements sy0, xa0 {
    public final double a;
    public final ed0 b;
    public final double c;
    public final String d;

    public iw6(double d, ed0 ed0Var, double d2, String str) {
        ed0Var.getClass();
        str.getClass();
        this.a = d;
        this.b = ed0Var;
        this.c = d2;
        this.d = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("activity distance miles", new wc0(this.a));
        linkedHashMapW.put("activity type", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("hours since activity saved", new wc0(this.c));
        linkedHashMapW.put("map id", new sz0(this.d));
        gb0Var.b("crop activity clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CropActivityClicked : ", sjk.e(new Pair("activity_distance_miles", Double.valueOf(this.a)), new Pair("activity_type", this.b), new Pair("hours_since_activity_saved", Double.valueOf(this.c)), new Pair("map_id", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iw6)) {
            return false;
        }
        iw6 iw6Var = (iw6) obj;
        return Double.compare(this.a, iw6Var.a) == 0 && this.b == iw6Var.b && Double.compare(this.c, iw6Var.c) == 0 && Intrinsics.f(this.d, iw6Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + jg3.a(this.c, (this.b.hashCode() + (Double.hashCode(this.a) * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CropActivityClickedEvent(activity_distance_miles=");
        sb.append(this.a);
        sb.append(", activity_type=");
        sb.append(this.b);
        jg3.o(sb, ", hours_since_activity_saved=", this.c, ", map_id=");
        return u.p(sb, this.d, ")");
    }
}
