package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yfi implements sy0, xa0 {
    public final gl0 a;
    public final String b;
    public final ii0 c;
    public final String d;
    public final String e;
    public final String f;
    public final qn0 g;
    public final Long h;

    public yfi(gl0 gl0Var, String str, ii0 ii0Var, String str2, String str3, String str4, qn0 qn0Var, Long l) {
        gl0Var.getClass();
        str3.getClass();
        this.a = gl0Var;
        this.b = str;
        this.c = ii0Var;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = qn0Var;
        this.h = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("error", new sz0(this.a.getAnalyticsValue()));
        String str = this.b;
        if (str != null) {
            u.C(str, "error detail", linkedHashMapW);
        }
        ii0 ii0Var = this.c;
        if (ii0Var != null) {
            linkedHashMapW.put("failure origin", new sz0(ii0Var.getAnalyticsValue()));
        }
        String str2 = this.d;
        if (str2 != null) {
            u.C(str2, "list download attempt id", linkedHashMapW);
        }
        linkedHashMapW.put("list id", new sz0(this.e));
        String str3 = this.f;
        if (str3 != null) {
            u.C(str3, "network subtype", linkedHashMapW);
        }
        qn0 qn0Var = this.g;
        if (qn0Var != null) {
            linkedHashMapW.put("network type", new sz0(qn0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("num items", new jz0(this.h.longValue()));
        gb0Var.b("list download failed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ListDownloadFailed : ", sjk.e(new Pair("attempts", null), new Pair("error", this.a), new Pair("error_detail", this.b), new Pair("failure_origin", this.c), new Pair("is_retry", null), new Pair("list_download_attempt_id", this.d), new Pair("list_id", this.e), new Pair("list_type", null), new Pair("network_subtype", this.f), new Pair("network_type", this.g), new Pair("num_items", this.h)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yfi)) {
            return false;
        }
        yfi yfiVar = (yfi) obj;
        return this.a == yfiVar.a && Intrinsics.f(this.b, yfiVar.b) && this.c == yfiVar.c && Intrinsics.f(this.d, yfiVar.d) && Intrinsics.f(this.e, yfiVar.e) && Intrinsics.f(this.f, yfiVar.f) && this.g == yfiVar.g && this.h.equals(yfiVar.h);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ii0 ii0Var = this.c;
        int iHashCode3 = (iHashCode2 + (ii0Var == null ? 0 : ii0Var.hashCode())) * 961;
        String str2 = this.d;
        int iA = fbu.a((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31, 961, this.e);
        String str3 = this.f;
        int iHashCode4 = (iA + (str3 == null ? 0 : str3.hashCode())) * 31;
        qn0 qn0Var = this.g;
        return this.h.hashCode() + ((iHashCode4 + (qn0Var != null ? qn0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListDownloadFailedEvent(attempts=null, error=");
        sb.append(this.a);
        sb.append(", error_detail=");
        sb.append(this.b);
        sb.append(", failure_origin=");
        sb.append(this.c);
        sb.append(", is_retry=null, list_download_attempt_id=");
        sb.append(this.d);
        sb.append(", list_id=");
        rr4.B(sb, this.e, ", list_type=null, network_subtype=", this.f, ", network_type=");
        sb.append(this.g);
        sb.append(", num_items=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
