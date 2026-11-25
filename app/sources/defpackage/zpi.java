package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zpi implements sy0, xa0, kk3, bzw {
    public final String a;
    public final boolean b;
    public final String c;

    public zpi(String str, String str2, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = str2;
    }

    @Override // defpackage.kk3
    public final void a(s0f s0fVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("list_count", new sz0(this.a));
        linkedHashMap.put("owned_by_user", new gc0(this.b));
        String str = this.c;
        if (str != null) {
            u.C(str, "owner_id", linkedHashMap);
        }
        ((xk3) ((wk3) s0fVar.c)).a("List_Of_Lists_Viewed", linkedHashMap);
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("list count", new sz0(this.a));
        linkedHashMapW.put("owned by user", new gc0(this.b));
        String str = this.c;
        if (str != null) {
            u.C(str, "owner id", linkedHashMapW);
        }
        gb0Var.b("list of lists viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ListofListsViewed : ", sjk.e(new Pair("list_count", this.a), new Pair("owned_by_user", Boolean.valueOf(this.b)), new Pair("owner_id", this.c)));
    }

    @Override // defpackage.bzw
    public final void d(c6j c6jVar) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("list_count", new sz0(this.a));
        linkedHashMap.put("owned_by_user", new gc0(this.b));
        String str = this.c;
        if (str != null) {
            u.C(str, "owner_id", linkedHashMap);
        }
        c6jVar.x("List_Of_Lists_Viewed", linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zpi)) {
            return false;
        }
        zpi zpiVar = (zpi) obj;
        return Intrinsics.f(this.a, zpiVar.a) && this.b == zpiVar.b && Intrinsics.f(this.c, zpiVar.c);
    }

    public final int hashCode() {
        int iB = jg3.b(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return u.p(sh5.r(this.b, "ListofListsViewedEvent(list_count=", this.a, ", owned_by_user=", ", owner_id="), this.c, ")");
    }
}
