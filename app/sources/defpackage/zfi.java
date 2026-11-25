package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zfi implements sy0, xa0 {
    public final String a;
    public final String b;
    public final String c;
    public final qn0 d;
    public final Long e;

    public zfi(String str, String str2, String str3, qn0 qn0Var, Long l) {
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = qn0Var;
        this.e = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "list download attempt id", linkedHashMapW);
        }
        linkedHashMapW.put("list id", new sz0(this.b));
        String str2 = this.c;
        if (str2 != null) {
            u.C(str2, "network subtype", linkedHashMapW);
        }
        qn0 qn0Var = this.d;
        if (qn0Var != null) {
            linkedHashMapW.put("network type", new sz0(qn0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("num items", new jz0(this.e.longValue()));
        gb0Var.b("list download started", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ListDownloadStarted : ", sjk.e(new Pair("attempts", null), new Pair("is_retry", null), new Pair("list_download_attempt_id", this.a), new Pair("list_id", this.b), new Pair("list_type", null), new Pair("network_subtype", this.c), new Pair("network_type", this.d), new Pair("num_items", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zfi)) {
            return false;
        }
        zfi zfiVar = (zfi) obj;
        return Intrinsics.f(this.a, zfiVar.a) && Intrinsics.f(this.b, zfiVar.b) && Intrinsics.f(this.c, zfiVar.c) && this.d == zfiVar.d && this.e.equals(zfiVar.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iA = fbu.a((str == null ? 0 : str.hashCode()) * 31, 961, this.b);
        String str2 = this.c;
        int iHashCode = (iA + (str2 == null ? 0 : str2.hashCode())) * 31;
        qn0 qn0Var = this.d;
        return this.e.hashCode() + ((iHashCode + (qn0Var != null ? qn0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ListDownloadStartedEvent(attempts=null, is_retry=null, list_download_attempt_id=", this.a, ", list_id=", this.b, ", list_type=null, network_subtype=");
        sbW.append(this.c);
        sbW.append(", network_type=");
        sbW.append(this.d);
        sbW.append(", num_items=");
        return h18.m(sbW, this.e, ")");
    }
}
