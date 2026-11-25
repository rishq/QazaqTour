package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u85 implements sy0, xa0 {
    public final boolean a;
    public final long b;
    public final String c;
    public final ef0 d;

    public u85(boolean z, long j, String str, ef0 ef0Var) {
        str.getClass();
        ef0Var.getClass();
        this.a = z;
        this.b = j;
        this.c = str;
        this.d = ef0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("is unread", new gc0(this.a));
        linkedHashMapW.put("item position", new jz0(this.b));
        linkedHashMapW.put("notification created at timestamp", new sz0(this.c));
        linkedHashMapW.put("notification type", new sz0(this.d.getAnalyticsValue()));
        gb0Var.b("community notification clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityNotificationClicked : ", sjk.e(new Pair("is_unread", Boolean.valueOf(this.a)), new Pair("item_position", Long.valueOf(this.b)), new Pair("notification_created_at_timestamp", this.c), new Pair("notification_type", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u85)) {
            return false;
        }
        u85 u85Var = (u85) obj;
        return this.a == u85Var.a && this.b == u85Var.b && Intrinsics.f(this.c, u85Var.c) && this.d == u85Var.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(u.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        return "CommunityNotificationClickedEvent(is_unread=" + this.a + ", item_position=" + this.b + ", notification_created_at_timestamp=" + this.c + ", notification_type=" + this.d + ")";
    }
}
