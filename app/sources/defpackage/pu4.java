package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pu4 implements sy0, xa0 {
    public final String a;
    public final String b;
    public final ke0 c;
    public final me0 d;
    public final Long e;
    public final Boolean f;

    public pu4(String str, String str2, ke0 ke0Var, me0 me0Var, Long l, Boolean bool) {
        str2.getClass();
        ke0Var.getClass();
        me0Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = ke0Var;
        this.d = me0Var;
        this.e = l;
        this.f = bool;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "collaborator user id", linkedHashMapW);
        }
        linkedHashMapW.put("list id", new sz0(this.b));
        linkedHashMapW.put("modal action type", new sz0(this.c.getAnalyticsValue()));
        linkedHashMapW.put("modal type", new sz0(this.d.getAnalyticsValue()));
        Long l = this.e;
        if (l != null) {
            linkedHashMapW.put("num non public items", new jz0(l.longValue()));
        }
        Boolean bool = this.f;
        if (bool != null) {
            linkedHashMapW.put("owned by user", new gc0(bool.booleanValue()));
        }
        gb0Var.b("collab list modal action clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CollabListModalActionClicked : ", sjk.e(new Pair("collaborator_user_id", this.a), new Pair("list_id", this.b), new Pair("modal_action_type", this.c), new Pair("modal_type", this.d), new Pair("num_non_public_items", this.e), new Pair("owned_by_user", this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pu4)) {
            return false;
        }
        pu4 pu4Var = (pu4) obj;
        return Intrinsics.f(this.a, pu4Var.a) && Intrinsics.f(this.b, pu4Var.b) && this.c == pu4Var.c && this.d == pu4Var.d && Intrinsics.f(this.e, pu4Var.e) && Intrinsics.f(this.f, pu4Var.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + fbu.a((str == null ? 0 : str.hashCode()) * 31, 31, this.b)) * 31)) * 31;
        Long l = this.e;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool = this.f;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("CollabListModalActionClickedEvent(collaborator_user_id=", this.a, ", list_id=", this.b, ", modal_action_type=");
        sbW.append(this.c);
        sbW.append(", modal_type=");
        sbW.append(this.d);
        sbW.append(", num_non_public_items=");
        sbW.append(this.e);
        sbW.append(", owned_by_user=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }

    public /* synthetic */ pu4(String str, String str2, ke0 ke0Var, me0 me0Var, Boolean bool, int i) {
        this((i & 1) != 0 ? null : str, str2, ke0Var, me0Var, (Long) null, (i & 32) != 0 ? null : bool);
    }
}
