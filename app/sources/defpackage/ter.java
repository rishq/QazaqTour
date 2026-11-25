package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ter implements sy0, xa0, bzw {
    public final wd0 a;
    public final boolean b;
    public final String c;
    public final oe0 d;

    public ter(wd0 wd0Var, boolean z, String str, oe0 oe0Var) {
        this.a = wd0Var;
        this.b = z;
        this.c = str;
        this.d = oe0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("from tab", new sz0(this.a.getAnalyticsValue()));
        linkedHashMapW.put("owned by user", new gc0(this.b));
        String str = this.c;
        if (str != null) {
            u.C(str, "owner id", linkedHashMapW);
        }
        oe0 oe0Var = this.d;
        if (oe0Var != null) {
            linkedHashMapW.put("profile view source", new sz0(oe0Var.getAnalyticsValue()));
        }
        gb0Var.b("profile viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ProfileViewed : ", sjk.e(new Pair("from_tab", this.a), new Pair("owned_by_user", Boolean.valueOf(this.b)), new Pair("owner_id", this.c), new Pair("profile_view_source", this.d)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("from_tab", new sz0(this.a.getAnalyticsValue()));
        linkedHashMap.put("owned_by_user", new gc0(this.b));
        String str = this.c;
        if (str != null) {
            u.C(str, "owner_id", linkedHashMap);
        }
        oe0 oe0Var = this.d;
        if (oe0Var != null) {
            linkedHashMap.put("profile_view_source", new sz0(oe0Var.getAnalyticsValue()));
        }
        c6jVar.x("Profile_View", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ter)) {
            return false;
        }
        ter terVar = (ter) obj;
        return this.a == terVar.a && this.b == terVar.b && Intrinsics.f(this.c, terVar.c) && this.d == terVar.d;
    }

    public final int hashCode() {
        int iB = jg3.b(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        oe0 oe0Var = this.d;
        return iHashCode + (oe0Var != null ? oe0Var.hashCode() : 0);
    }

    public final String toString() {
        return "ProfileViewedEvent(from_tab=" + this.a + ", owned_by_user=" + this.b + ", owner_id=" + this.c + ", profile_view_source=" + this.d + ")";
    }
}
