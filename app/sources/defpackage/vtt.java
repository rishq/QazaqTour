package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vtt implements sy0, xa0 {
    public final boolean a;
    public final String b;

    public vtt(String str, boolean z) {
        this.a = z;
        this.b = str;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("owned by user", new gc0(this.a));
        String str = this.b;
        if (str != null) {
            u.C(str, "owner id", linkedHashMapW);
        }
        gb0Var.b("reviews viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ReviewsViewed : ", sjk.e(new Pair("owned_by_user", Boolean.valueOf(this.a)), new Pair("owner_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vtt)) {
            return false;
        }
        vtt vttVar = (vtt) obj;
        return this.a == vttVar.a && Intrinsics.f(this.b, vttVar.b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "ReviewsViewedEvent(owned_by_user=" + this.a + ", owner_id=" + this.b + ")";
    }
}
