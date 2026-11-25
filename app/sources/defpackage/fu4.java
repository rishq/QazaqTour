package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fu4 implements sy0, xa0 {
    public final String a;
    public final long b;
    public final boolean c;

    public fu4(String str, long j, boolean z) {
        str.getClass();
        this.a = str;
        this.b = j;
        this.c = z;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("list id", new sz0(this.a));
        linkedHashMapW.put("num collaborators", new jz0(this.b));
        linkedHashMapW.put("owned by user", new gc0(this.c));
        gb0Var.b("collab list collaborators viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("CollabListCollaboratorsViewed : ", sjk.e(new Pair("list_id", this.a), new Pair("num_collaborators", Long.valueOf(this.b)), new Pair("owned_by_user", Boolean.valueOf(this.c))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fu4)) {
            return false;
        }
        fu4 fu4Var = (fu4) obj;
        return Intrinsics.f(this.a, fu4Var.a) && this.b == fu4Var.b && this.c == fu4Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + u.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return coi.m(u.t(this.b, "CollabListCollaboratorsViewedEvent(list_id=", this.a, ", num_collaborators="), ", owned_by_user=", this.c, ")");
    }
}
