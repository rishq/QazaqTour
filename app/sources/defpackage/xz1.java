package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xz1 implements sy0, xa0 {
    public final String a;
    public final String b;
    public final String c;

    public xz1(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "area download attempt id", linkedHashMapW);
        }
        String str2 = this.b;
        if (str2 != null) {
            u.C(str2, "area download id", linkedHashMapW);
        }
        String str3 = this.c;
        if (str3 != null) {
            u.C(str3, "network type", linkedHashMapW);
        }
        gb0Var.b("area download cancelled", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("AreaDownloadCancelled : ", sjk.e(new Pair("area_download_attempt_id", this.a), new Pair("area_download_id", this.b), new Pair("network_type", this.c), new Pair("requested_num_trails", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xz1)) {
            return false;
        }
        xz1 xz1Var = (xz1) obj;
        return Intrinsics.f(this.a, xz1Var.a) && Intrinsics.f(this.b, xz1Var.b) && Intrinsics.f(this.c, xz1Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return u.p(rr4.w("AreaDownloadCancelledEvent(area_download_attempt_id=", this.a, ", area_download_id=", this.b, ", network_type="), this.c, ", requested_num_trails=null)");
    }
}
