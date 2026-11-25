package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e55 implements sy0, xa0 {
    public final String a;
    public final String b;
    public final qe0 c;

    public e55(String str, String str2, qe0 qe0Var) {
        qe0Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = qe0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "source user id", linkedHashMapW);
        }
        String str2 = this.b;
        if (str2 != null) {
            u.C(str2, "target user id", linkedHashMapW);
        }
        linkedHashMapW.put("variant", new sz0(this.c.getAnalyticsValue()));
        gb0Var.b("community connect action menu cancel selected", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CommunityConnectActionMenuCancelSelected : ", sjk.e(new Pair("source_user_id", this.a), new Pair("target_user_id", this.b), new Pair("variant", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e55)) {
            return false;
        }
        e55 e55Var = (e55) obj;
        return Intrinsics.f(this.a, e55Var.a) && Intrinsics.f(this.b, e55Var.b) && this.c == e55Var.c;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return this.c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("CommunityConnectActionMenuCancelSelectedEvent(source_user_id=", this.a, ", target_user_id=", this.b, ", variant=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
