package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c8y implements sy0, xa0 {
    public final String a;
    public final String b;

    public c8y(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        u.C(this.a, "activity id", linkedHashMapW);
        String str = this.b;
        if (str != null) {
            u.C(str, "pet id", linkedHashMapW);
        }
        gb0Var.b("tagalong pet untagged", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TagalongPetUntagged : ", sjk.e(new Pair("activity_id", this.a), new Pair("pet_id", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c8y)) {
            return false;
        }
        c8y c8yVar = (c8y) obj;
        return this.a.equals(c8yVar.a) && Intrinsics.f(this.b, c8yVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return u.k("TagalongPetUntaggedEvent(activity_id=", this.a, ", pet_id=", this.b, ")");
    }
}
