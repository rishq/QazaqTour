package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x85 implements sy0, xa0 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final long f;

    public x85(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, long j) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("has follow request notification", new gc0(this.a));
        linkedHashMapW.put("has new follower notification", new gc0(this.b));
        linkedHashMapW.put("has unread follow requests", new gc0(this.c));
        linkedHashMapW.put("has unread new followers", new gc0(this.d));
        linkedHashMapW.put("has unread post notifications", new gc0(this.e));
        linkedHashMapW.put("num post notifications", new jz0(this.f));
        gb0Var.b("community notification inbox viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityNotificationInboxViewed : ", sjk.e(new Pair("has_follow_request_notification", Boolean.valueOf(this.a)), new Pair("has_new_follower_notification", Boolean.valueOf(this.b)), new Pair("has_unread_follow_requests", Boolean.valueOf(this.c)), new Pair("has_unread_new_followers", Boolean.valueOf(this.d)), new Pair("has_unread_post_notifications", Boolean.valueOf(this.e)), new Pair("num_post_notifications", Long.valueOf(this.f))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x85)) {
            return false;
        }
        x85 x85Var = (x85) obj;
        return this.a == x85Var.a && this.b == x85Var.b && this.c == x85Var.c && this.d == x85Var.d && this.e == x85Var.e && this.f == x85Var.f;
    }

    public final int hashCode() {
        return Long.hashCode(this.f) + jg3.b(jg3.b(jg3.b(jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("CommunityNotificationInboxViewedEvent(has_follow_request_notification=", this.a, ", has_new_follower_notification=", this.b, ", has_unread_follow_requests=");
        cy3.r(", has_unread_new_followers=", ", has_unread_post_notifications=", sbE, this.c, this.d);
        sbE.append(this.e);
        sbE.append(", num_post_notifications=");
        sbE.append(this.f);
        sbE.append(")");
        return sbE.toString();
    }
}
