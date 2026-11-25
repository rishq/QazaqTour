package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class d8y implements sy0, xa0 {
    public final String a;
    public final qu0 b;

    public d8y(String str, qu0 qu0Var) {
        qu0Var.getClass();
        this.a = str;
        this.b = qu0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "activity id", linkedHashMapW);
        }
        linkedHashMapW.put("tagalong cta", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("tagalong post activity drawer button tapped", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TagalongPostActivityDrawerButtonTapped : ", sjk.e(new Pair("activity_id", this.a), new Pair("tagalong_cta", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d8y)) {
            return false;
        }
        d8y d8yVar = (d8y) obj;
        return Intrinsics.f(this.a, d8yVar.a) && this.b == d8yVar.b;
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "TagalongPostActivityDrawerButtonTappedEvent(activity_id=" + this.a + ", tagalong_cta=" + this.b + ")";
    }
}
