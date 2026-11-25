package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class v85 implements sy0, xa0 {
    public final boolean a;

    public v85(boolean z) {
        this.a = z;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("has unseen notifications", new gc0(this.a));
        gb0Var.b("community notification header clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityNotificationHeaderClicked : ", rjk.b(new Pair("has_unseen_notifications", Boolean.valueOf(this.a))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v85) && this.a == ((v85) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return rr4.n("CommunityNotificationHeaderClickedEvent(has_unseen_notifications=", ")", this.a);
    }
}
