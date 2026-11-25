package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xpd implements sy0, xa0 {
    public final boolean a;
    public final String b;

    public xpd(String str, boolean z) {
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
        gb0Var.b("followers viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("FollowersViewed : ", sjk.e(new Pair("owned_by_user", Boolean.valueOf(this.a)), new Pair("owner_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xpd)) {
            return false;
        }
        xpd xpdVar = (xpd) obj;
        return this.a == xpdVar.a && Intrinsics.f(this.b, xpdVar.b);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "FollowersViewedEvent(owned_by_user=" + this.a + ", owner_id=" + this.b + ")";
    }
}
