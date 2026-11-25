package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mdr implements sy0, xa0 {
    public final Boolean a;
    public final Long b;

    public mdr(Boolean bool, Long l) {
        this.a = bool;
        this.b = l;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("owned by user", new gc0(this.a.booleanValue()));
        linkedHashMapW.put("profile user id", new jz0(this.b.longValue()));
        gb0Var.b("profile overflow menu selected", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ProfileOverflowMenuSelected : ", sjk.e(new Pair("owned_by_user", this.a), new Pair("profile_user_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mdr)) {
            return false;
        }
        mdr mdrVar = (mdr) obj;
        return this.a.equals(mdrVar.a) && this.b.equals(mdrVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ProfileOverflowMenuSelectedEvent(owned_by_user=" + this.a + ", profile_user_id=" + this.b + ")";
    }
}
