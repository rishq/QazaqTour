package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ndr implements sy0, xa0 {
    public final Boolean a;
    public final Long b;

    public ndr(Boolean bool, Long l) {
        this.a = bool;
        this.b = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("owned by user", new gc0(this.a.booleanValue()));
        linkedHashMapW.put("profile user id", new jz0(this.b.longValue()));
        gb0Var.b("profile overflow menu share selected", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ProfileOverflowMenuShareSelected : ", sjk.e(new Pair("owned_by_user", this.a), new Pair("profile_user_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ndr)) {
            return false;
        }
        ndr ndrVar = (ndr) obj;
        return this.a.equals(ndrVar.a) && this.b.equals(ndrVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ProfileOverflowMenuShareSelectedEvent(owned_by_user=" + this.a + ", profile_user_id=" + this.b + ")";
    }
}
