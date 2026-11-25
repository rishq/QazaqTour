package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e02 implements sy0, xa0 {
    public final String a;
    public final Long b;

    public e02(Long l, String str) {
        this.a = str;
        this.b = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        u.C(this.a, "area name", linkedHashMapW);
        linkedHashMapW.put("requested num trails", new jz0(this.b.longValue()));
        gb0Var.b("area download naming screen tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("AreaDownloadNamingScreenTapped : ", sjk.e(new Pair("area_name", this.a), new Pair("requested_num_trails", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e02)) {
            return false;
        }
        e02 e02Var = (e02) obj;
        return this.a.equals(e02Var.a) && this.b.equals(e02Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AreaDownloadNamingScreenTappedEvent(area_name=" + this.a + ", requested_num_trails=" + this.b + ")";
    }
}
