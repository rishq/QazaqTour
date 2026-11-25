package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fon implements sy0, xa0 {
    public final Long a;
    public final String b;

    public fon(Long l, String str) {
        this.a = l;
        this.b = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        Long l = this.a;
        if (l != null) {
            linkedHashMapW.put("probability", new jz0(l.longValue()));
        }
        String str = this.b;
        if (str != null) {
            u.C(str, "specimen common name", linkedHashMapW);
        }
        gb0Var.b("observation id reference image clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ObservationIDReferenceImageClicked : ", sjk.e(new Pair("probability", this.a), new Pair("specimen_common_name", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fon)) {
            return false;
        }
        fon fonVar = (fon) obj;
        return Intrinsics.f(this.a, fonVar.a) && Intrinsics.f(this.b, fonVar.b);
    }

    public final int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "ObservationIDReferenceImageClickedEvent(probability=" + this.a + ", specimen_common_name=" + this.b + ")";
    }
}
