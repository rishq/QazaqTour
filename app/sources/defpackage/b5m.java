package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b5m implements sy0, xa0 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final String l;
    public final Boolean m;

    public b5m(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, Boolean bool) {
        str7.getClass();
        str8.getClass();
        str9.getClass();
        str10.getClass();
        str11.getClass();
        str12.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
        this.i = str9;
        this.j = str10;
        this.k = str11;
        this.l = str12;
        this.m = bool;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("activity type", new sz0(this.a));
        u.C(this.b, "android exit process name", linkedHashMapW);
        u.C(this.c, "android exit reason code", linkedHashMapW);
        u.C(this.d, "android exit reason description", linkedHashMapW);
        u.C(this.e, "android exit reason name", linkedHashMapW);
        String str = this.f;
        if (str != null) {
            u.C(str, "last point timestamp", linkedHashMapW);
        }
        linkedHashMapW.put("map id", new sz0(this.g));
        linkedHashMapW.put("map local id", new sz0(this.h));
        linkedHashMapW.put("navigator session timestamp", new sz0(this.i));
        linkedHashMapW.put("system uptime", new sz0(this.j));
        linkedHashMapW.put("time since last point", new sz0(this.k));
        linkedHashMapW.put("trail id", new sz0(this.l));
        linkedHashMapW.put("was restarted", new gc0(this.m.booleanValue()));
        gb0Var.b("navigator background termination", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorBackgroundTermination : ", sjk.e(new Pair("activity_type", this.a), new Pair("android_exit_process_name", this.b), new Pair("android_exit_reason_code", this.c), new Pair("android_exit_reason_description", this.d), new Pair("android_exit_reason_name", this.e), new Pair("last_point_timestamp", this.f), new Pair("map_id", this.g), new Pair("map_local_id", this.h), new Pair("navigator_session_timestamp", this.i), new Pair("system_uptime", this.j), new Pair("time_since_last_point", this.k), new Pair("trail_id", this.l), new Pair("was_restarted", this.m)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b5m)) {
            return false;
        }
        b5m b5mVar = (b5m) obj;
        return this.a.equals(b5mVar.a) && this.b.equals(b5mVar.b) && this.c.equals(b5mVar.c) && this.d.equals(b5mVar.d) && this.e.equals(b5mVar.e) && Intrinsics.f(this.f, b5mVar.f) && Intrinsics.f(this.g, b5mVar.g) && Intrinsics.f(this.h, b5mVar.h) && Intrinsics.f(this.i, b5mVar.i) && Intrinsics.f(this.j, b5mVar.j) && Intrinsics.f(this.k, b5mVar.k) && Intrinsics.f(this.l, b5mVar.l) && this.m.equals(b5mVar.m);
    }

    public final int hashCode() {
        int iA = fbu.a(fbu.a(fbu.a(fbu.a(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
        String str = this.f;
        return this.m.hashCode() + fbu.a(fbu.a(fbu.a(fbu.a(fbu.a(fbu.a((iA + (str == null ? 0 : str.hashCode())) * 31, 31, this.g), 31, this.h), 31, this.i), 31, this.j), 31, this.k), 31, this.l);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("NavigatorBackgroundTerminationEvent(activity_type=", this.a, ", android_exit_process_name=", this.b, ", android_exit_reason_code=");
        rr4.B(sbW, this.c, ", android_exit_reason_description=", this.d, ", android_exit_reason_name=");
        rr4.B(sbW, this.e, ", last_point_timestamp=", this.f, ", map_id=");
        rr4.B(sbW, this.g, ", map_local_id=", this.h, ", navigator_session_timestamp=");
        rr4.B(sbW, this.i, ", system_uptime=", this.j, ", time_since_last_point=");
        rr4.B(sbW, this.k, ", trail_id=", this.l, ", was_restarted=");
        sbW.append(this.m);
        sbW.append(")");
        return sbW.toString();
    }
}
