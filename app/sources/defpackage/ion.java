package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ion implements sy0, xa0 {
    public final Long a;
    public final String b;

    public ion(Long l, String str) {
        str.getClass();
        this.a = l;
        this.b = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("probability", new jz0(this.a.longValue()));
        linkedHashMapW.put("specimen common name", new sz0(this.b));
        gb0Var.b("observation id scan deleted", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ObservationIDScanDeleted : ", sjk.e(new Pair("probability", this.a), new Pair("specimen_common_name", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ion)) {
            return false;
        }
        ion ionVar = (ion) obj;
        return this.a.equals(ionVar.a) && Intrinsics.f(this.b, ionVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ObservationIDScanDeletedEvent(probability=" + this.a + ", specimen_common_name=" + this.b + ")";
    }
}
