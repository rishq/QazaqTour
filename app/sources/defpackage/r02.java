package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r02 implements sy0, xa0 {
    public final Long a;
    public final kh0 b;
    public final Long c;

    public r02(Long l, kh0 kh0Var, Long l2, int i) {
        l = (i & 1) != 0 ? null : l;
        l2 = (i & 4) != 0 ? null : l2;
        kh0Var.getClass();
        this.a = l;
        this.b = kh0Var;
        this.c = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("captured num trails", new jz0(l.longValue()));
        }
        linkedHashMapW.put("download location", new sz0(this.b.getAnalyticsValue()));
        Long l2 = this.c;
        if (l2 != null) {
            linkedHashMapW.put("requested num trails", new jz0(l2.longValue()));
        }
        gb0Var.b("area download tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("AreaDownloadTapped : ", sjk.e(new Pair("captured_num_trails", this.a), new Pair("download_location", this.b), new Pair("requested_num_trails", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r02)) {
            return false;
        }
        r02 r02Var = (r02) obj;
        return Intrinsics.f(this.a, r02Var.a) && this.b == r02Var.b && Intrinsics.f(this.c, r02Var.c);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (this.b.hashCode() + ((l == null ? 0 : l.hashCode()) * 31)) * 31;
        Long l2 = this.c;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AreaDownloadTappedEvent(captured_num_trails=");
        sb.append(this.a);
        sb.append(", download_location=");
        sb.append(this.b);
        sb.append(", requested_num_trails=");
        return h18.m(sb, this.c, ")");
    }
}
