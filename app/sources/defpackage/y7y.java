package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class y7y implements sy0, xa0 {
    public final String a;
    public final boolean b;
    public final String c;

    public y7y(String str, String str2, boolean z) {
        this.a = str;
        this.b = z;
        this.c = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("activity id", new sz0(this.a));
        linkedHashMapW.put("auto tagged", new gc0(this.b));
        linkedHashMapW.put("has photo", new gc0(true));
        String str = this.c;
        if (str != null) {
            u.C(str, "pet name", linkedHashMapW);
        }
        gb0Var.b("tagalong pet profile created", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TagalongPetProfileCreated : ", sjk.e(new Pair("activity_id", this.a), new Pair("auto_tagged", Boolean.valueOf(this.b)), new Pair("has_photo", Boolean.TRUE), new Pair("pet_name", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y7y)) {
            return false;
        }
        y7y y7yVar = (y7y) obj;
        return this.a.equals(y7yVar.a) && this.b == y7yVar.b && Intrinsics.f(this.c, y7yVar.c);
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, true);
        String str = this.c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return u.p(sh5.r(this.b, "TagalongPetProfileCreatedEvent(activity_id=", this.a, ", auto_tagged=", ", has_photo=true, pet_name="), this.c, ")");
    }
}
