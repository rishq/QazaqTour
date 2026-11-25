package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e8y implements sy0, xa0 {
    public final String a;
    public final String b;
    public final su0 c;
    public final String d;

    public e8y(String str, String str2, su0 su0Var, String str3) {
        str.getClass();
        su0Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = su0Var;
        this.d = str3;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("activity id", new sz0(this.a));
        linkedHashMapW.put("invite hash", new sz0(this.b));
        linkedHashMapW.put("recipient join type", new sz0(this.c.getAnalyticsValue()));
        String str = this.d;
        if (str != null) {
            u.C(str, "tagged user id", linkedHashMapW);
        }
        gb0Var.b("tagalong recipient modal viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TagalongRecipientModalViewed : ", sjk.e(new Pair("activity_id", this.a), new Pair("invite_hash", this.b), new Pair("recipient_join_type", this.c), new Pair("tagged_user_id", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e8y)) {
            return false;
        }
        e8y e8yVar = (e8y) obj;
        return Intrinsics.f(this.a, e8yVar.a) && this.b.equals(e8yVar.b) && this.c == e8yVar.c && Intrinsics.f(this.d, e8yVar.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b)) * 31;
        String str = this.d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("TagalongRecipientModalViewedEvent(activity_id=", this.a, ", invite_hash=", this.b, ", recipient_join_type=");
        sbW.append(this.c);
        sbW.append(", tagged_user_id=");
        sbW.append(this.d);
        sbW.append(")");
        return sbW.toString();
    }
}
