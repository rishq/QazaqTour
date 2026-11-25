package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g57 implements sy0, xa0 {
    public final String a;
    public final String b;

    public g57(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("map count", new sz0(this.a));
        linkedHashMapW.put("owned by user", new gc0(true));
        String str = this.b;
        if (str != null) {
            u.C(str, "owner id", linkedHashMapW);
        }
        gb0Var.b("list of a user's custom maps viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CustomMapsViewed : ", sjk.e(new Pair("map_count", this.a), new Pair("owned_by_user", Boolean.TRUE), new Pair("owner_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g57)) {
            return false;
        }
        g57 g57Var = (g57) obj;
        return Intrinsics.f(this.a, g57Var.a) && Intrinsics.f(this.b, g57Var.b);
    }

    public final int hashCode() {
        int iB = jg3.b(this.a.hashCode() * 31, 31, true);
        String str = this.b;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return u.k("CustomMapsViewedEvent(map_count=", this.a, ", owned_by_user=true, owner_id=", this.b, ")");
    }
}
