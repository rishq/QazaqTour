package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class su4 implements sy0, xa0 {
    public final String a;
    public final String b;
    public final me0 c;
    public final Long d;
    public final Boolean e;

    public su4(String str, String str2, me0 me0Var, Long l, Boolean bool) {
        str2.getClass();
        me0Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = me0Var;
        this.d = l;
        this.e = bool;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "collaborator user id", linkedHashMapW);
        }
        linkedHashMapW.put("list id", new sz0(this.b));
        linkedHashMapW.put("modal type", new sz0(this.c.getAnalyticsValue()));
        Long l = this.d;
        if (l != null) {
            linkedHashMapW.put("num non public items", new jz0(l.longValue()));
        }
        Boolean bool = this.e;
        if (bool != null) {
            linkedHashMapW.put("owned by user", new gc0(bool.booleanValue()));
        }
        gb0Var.b("collab list modal viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CollabListModalViewed : ", sjk.e(new Pair("collaborator_user_id", this.a), new Pair("list_id", this.b), new Pair("modal_type", this.c), new Pair("num_non_public_items", this.d), new Pair("owned_by_user", this.e)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof su4)) {
            return false;
        }
        su4 su4Var = (su4) obj;
        return Intrinsics.f(this.a, su4Var.a) && Intrinsics.f(this.b, su4Var.b) && this.c == su4Var.c && Intrinsics.f(this.d, su4Var.d) && Intrinsics.f(this.e, su4Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (this.c.hashCode() + fbu.a((str == null ? 0 : str.hashCode()) * 31, 31, this.b)) * 31;
        Long l = this.d;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.e;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("CollabListModalViewedEvent(collaborator_user_id=", this.a, ", list_id=", this.b, ", modal_type=");
        sbW.append(this.c);
        sbW.append(", num_non_public_items=");
        sbW.append(this.d);
        sbW.append(", owned_by_user=");
        sbW.append(this.e);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ su4(String str, String str2, me0 me0Var, Boolean bool, int i) {
        this((i & 1) != 0 ? null : str, str2, me0Var, (Long) null, (i & 16) != 0 ? null : bool);
    }
}
