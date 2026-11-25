package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ou4 implements sy0, xa0 {
    public final String a;
    public final boolean b;

    public ou4(String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("list id", new sz0(this.a));
        linkedHashMapW.put("owned by user", new gc0(this.b));
        gb0Var.b("collab list invite clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CollabListInviteClicked : ", sjk.e(new Pair("list_id", this.a), new Pair("owned_by_user", Boolean.valueOf(this.b)), new Pair("share_location", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ou4)) {
            return false;
        }
        ou4 ou4Var = (ou4) obj;
        return Intrinsics.f(this.a, ou4Var.a) && this.b == ou4Var.b;
    }

    public final int hashCode() {
        return jg3.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "CollabListInviteClickedEvent(list_id=" + this.a + ", owned_by_user=" + this.b + ", share_location=null)";
    }
}
