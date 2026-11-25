package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class krm implements sy0, xa0, kk3 {
    public final String a;
    public final String b;
    public final String c;
    public final Double d;
    public final Double e;
    public final Double f;

    public krm(String str, String str2, String str3, Double d, Double d2, Double d3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = d;
        this.e = d2;
        this.f = d3;
    }

    @Override // defpackage.kk3
    public final void a(s0f s0fVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = this.a;
        if (str != null) {
            u.C(str, "activity_name", linkedHashMap);
        }
        linkedHashMap.put("data_uid", new sz0(this.b));
        linkedHashMap.put("is_memories_enabled", new gc0(true));
        String str2 = this.c;
        if (str2 != null) {
            u.C(str2, "recording_id", linkedHashMap);
        }
        Double d = this.d;
        if (d != null) {
            linkedHashMap.put("total_client_value_elevation_gain_feet", new wc0(d.doubleValue()));
        }
        linkedHashMap.put("total_distance_miles", new wc0(this.e.doubleValue()));
        Double d2 = this.f;
        if (d2 != null) {
            linkedHashMap.put("total_server_value_elevation_gain_feet", new wc0(d2.doubleValue()));
        }
        ((xk3) ((wk3) s0fVar.c)).a("Navigator_Track_Server_Confirmed", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "activity name", linkedHashMapW);
        }
        linkedHashMapW.put("data uid", new sz0(this.b));
        linkedHashMapW.put("is memories enabled", new gc0(true));
        String str2 = this.c;
        if (str2 != null) {
            u.C(str2, "recording id", linkedHashMapW);
        }
        Double d = this.d;
        if (d != null) {
            linkedHashMapW.put("total client value elevation gain feet", new wc0(d.doubleValue()));
        }
        linkedHashMapW.put("total distance miles", new wc0(this.e.doubleValue()));
        Double d2 = this.f;
        if (d2 != null) {
            linkedHashMapW.put("total server value elevation gain feet", new wc0(d2.doubleValue()));
        }
        gb0Var.b("navigator track server confirmed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorTrackServerConfirmed : ", sjk.e(new Pair("activity_name", this.a), new Pair("data_uid", this.b), new Pair("is_memories_enabled", Boolean.TRUE), new Pair("recording_id", this.c), new Pair("total_client_value_elevation_gain_feet", this.d), new Pair("total_distance_miles", this.e), new Pair("total_server_value_elevation_gain_feet", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof krm)) {
            return false;
        }
        krm krmVar = (krm) obj;
        if (!Intrinsics.f(this.a, krmVar.a) || !this.b.equals(krmVar.b)) {
            return false;
        }
        Object obj2 = Boolean.TRUE;
        return obj2.equals(obj2) && Intrinsics.f(this.c, krmVar.c) && Intrinsics.f(this.d, krmVar.d) && this.e.equals(krmVar.e) && Intrinsics.f(this.f, krmVar.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iC = cy3.c(Boolean.TRUE, fbu.a((str == null ? 0 : str.hashCode()) * 31, 31, this.b), 31);
        String str2 = this.c;
        int iHashCode = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        Double d = this.d;
        int iHashCode2 = (this.e.hashCode() + ((iHashCode + (d == null ? 0 : d.hashCode())) * 31)) * 31;
        Double d2 = this.f;
        return iHashCode2 + (d2 != null ? d2.hashCode() : 0);
    }

    public final String toString() {
        Boolean bool = Boolean.TRUE;
        StringBuilder sbW = rr4.w("NavigatorTrackServerConfirmedEvent(activity_name=", this.a, ", data_uid=", this.b, ", is_memories_enabled=");
        phd.m(sbW, bool, ", recording_id=", this.c, ", total_client_value_elevation_gain_feet=");
        phd.n(sbW, this.d, ", total_distance_miles=", this.e, ", total_server_value_elevation_gain_feet=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
