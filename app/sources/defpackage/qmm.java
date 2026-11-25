package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qmm implements sy0, xa0 {
    public final Boolean a;
    public final Long b;
    public final String c;

    public qmm(Boolean bool, Long l, String str) {
        this.a = bool;
        this.b = l;
        this.c = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is recording", new gc0(this.a.booleanValue()));
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("map id", new jz0(l.longValue()));
        }
        String str = this.c;
        if (str != null) {
            u.C(str, "trail id", linkedHashMapW);
        }
        gb0Var.b("navigator search button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("NavigatorSearchButtonTapped : ", sjk.e(new Pair("is_recording", this.a), new Pair("map_id", this.b), new Pair("trail_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qmm)) {
            return false;
        }
        qmm qmmVar = (qmm) obj;
        return this.a.equals(qmmVar.a) && Intrinsics.f(this.b, qmmVar.b) && Intrinsics.f(this.c, qmmVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavigatorSearchButtonTappedEvent(is_recording=");
        sb.append(this.a);
        sb.append(", map_id=");
        sb.append(this.b);
        sb.append(", trail_id=");
        return u.p(sb, this.c, ")");
    }
}
