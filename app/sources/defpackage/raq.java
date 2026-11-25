package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class raq implements sy0, xa0 {
    public final am0 a;
    public final String b;
    public final Long c;
    public final Long d;

    public raq(am0 am0Var, String str, Long l, Long l2) {
        this.a = am0Var;
        this.b = str;
        this.c = l;
        this.d = l2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        am0 am0Var = this.a;
        if (am0Var != null) {
            linkedHashMapW.put("navigated from", new sz0(am0Var.getAnalyticsValue()));
        }
        String str = this.b;
        if (str != null) {
            u.C(str, "page slug", linkedHashMapW);
        }
        Long l = this.c;
        if (l != null) {
            linkedHashMapW.put("photo count", new jz0(l.longValue()));
        }
        Long l2 = this.d;
        if (l2 != null) {
            linkedHashMapW.put("trail count", new jz0(l2.longValue()));
        }
        gb0Var.b("photo story opened", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("PhotoStoryOpened : ", sjk.e(new Pair("navigated_from", this.a), new Pair("page_slug", this.b), new Pair("photo_count", this.c), new Pair("trail_count", this.d)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof raq)) {
            return false;
        }
        raq raqVar = (raq) obj;
        return this.a == raqVar.a && Intrinsics.f(this.b, raqVar.b) && Intrinsics.f(this.c, raqVar.c) && Intrinsics.f(this.d, raqVar.d);
    }

    public final int hashCode() {
        am0 am0Var = this.a;
        int iHashCode = (am0Var == null ? 0 : am0Var.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.c;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.d;
        return iHashCode3 + (l2 != null ? l2.hashCode() : 0);
    }

    public final String toString() {
        return "PhotoStoryOpenedEvent(navigated_from=" + this.a + ", page_slug=" + this.b + ", photo_count=" + this.c + ", trail_count=" + this.d + ")";
    }
}
