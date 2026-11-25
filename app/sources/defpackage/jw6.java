package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jw6 implements sy0, xa0 {
    public final String a;
    public final double b;
    public final double c;

    public jw6(String str, double d, double d2) {
        str.getClass();
        this.a = str;
        this.b = d;
        this.c = d2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("map id", new sz0(this.a));
        linkedHashMapW.put("postcrop activity distance miles", new wc0(this.b));
        linkedHashMapW.put("precrop activity distance miles", new wc0(this.c));
        gb0Var.b("crop activity confirmed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CropActivityConfirmed : ", sjk.e(new Pair("map_id", this.a), new Pair("postcrop_activity_distance_miles", Double.valueOf(this.b)), new Pair("precrop_activity_distance_miles", Double.valueOf(this.c)), new Pair("smartcrop_activity_distance_miles", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jw6)) {
            return false;
        }
        jw6 jw6Var = (jw6) obj;
        return Intrinsics.f(this.a, jw6Var.a) && Double.compare(this.b, jw6Var.b) == 0 && Double.compare(this.c, jw6Var.c) == 0;
    }

    public final int hashCode() {
        return jg3.a(this.c, jg3.a(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CropActivityConfirmedEvent(map_id=");
        sb.append(this.a);
        sb.append(", postcrop_activity_distance_miles=");
        sb.append(this.b);
        return coi.l(sb, ", precrop_activity_distance_miles=", this.c, ", smartcrop_activity_distance_miles=null)");
    }
}
