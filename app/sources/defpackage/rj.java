package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rj implements sy0, xa0 {
    public final ed0 a;
    public final yc0 b;
    public final boolean c;
    public final String d;
    public final String e;

    public rj(ed0 ed0Var, yc0 yc0Var, boolean z, String str, String str2) {
        ed0Var.getClass();
        yc0Var.getClass();
        str.getClass();
        this.a = ed0Var;
        this.b = yc0Var;
        this.c = z;
        this.d = str;
        this.e = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("activity type", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("entry point location", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("owned by user", new gc0(this.c));
        linkedHashMapW.put("recording id", new sz0(this.d));
        String str = this.e;
        if (str != null) {
            u.C(str, "trail id", linkedHashMapW);
        }
        gb0Var.b("activity recap tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ActivityRecapTapped : ", sjk.e(new Pair("activity_type", this.a), new Pair("entry_point_location", this.b), new Pair("owned_by_user", Boolean.valueOf(this.c)), new Pair("recording_id", this.d), new Pair("trail_id", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rj)) {
            return false;
        }
        rj rjVar = (rj) obj;
        return this.a == rjVar.a && this.b == rjVar.b && this.c == rjVar.c && Intrinsics.f(this.d, rjVar.d) && Intrinsics.f(this.e, rjVar.e);
    }

    public final int hashCode() {
        int iA = fbu.a(jg3.b((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d);
        String str = this.e;
        return iA + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ActivityRecapTappedEvent(activity_type=");
        sb.append(this.a);
        sb.append(", entry_point_location=");
        sb.append(this.b);
        sb.append(", owned_by_user=");
        jg3.n(", recording_id=", this.d, ", trail_id=", sb, this.c);
        return u.p(sb, this.e, ")");
    }
}
