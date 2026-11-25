package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mfi implements sy0, xa0 {
    public final Long a;
    public final String b;
    public final ek0 c;

    public mfi(Long l, String str, ek0 ek0Var) {
        this.a = l;
        this.b = str;
        this.c = ek0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("index", new jz0(this.a.longValue()));
        String str = this.b;
        if (str != null) {
            u.C(str, "list id", linkedHashMapW);
        }
        ek0 ek0Var = this.c;
        if (ek0Var != null) {
            linkedHashMapW.put("notification type", new sz0(ek0Var.getAnalyticsValue()));
        }
        gb0Var.b("list detail notification dismissed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ListDetailNotificationDismissed : ", sjk.e(new Pair("index", this.a), new Pair("list_id", this.b), new Pair("notification_type", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mfi)) {
            return false;
        }
        mfi mfiVar = (mfi) obj;
        return this.a.equals(mfiVar.a) && Intrinsics.f(this.b, mfiVar.b) && this.c == mfiVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ek0 ek0Var = this.c;
        return iHashCode2 + (ek0Var != null ? ek0Var.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbG = hza.g("ListDetailNotificationDismissedEvent(index=", this.a, ", list_id=", this.b, ", notification_type=");
        sbG.append(this.c);
        sbG.append(")");
        return sbG.toString();
    }
}
