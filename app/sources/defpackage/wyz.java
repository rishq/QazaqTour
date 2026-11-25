package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wyz implements sy0, xa0 {
    public final am0 a;
    public final String b;
    public final kw0 c;
    public final long d;

    public wyz(am0 am0Var, String str, kw0 kw0Var, long j, int i) {
        am0Var = (i & 1) != 0 ? null : am0Var;
        kw0Var = (i & 8) != 0 ? null : kw0Var;
        str.getClass();
        this.a = am0Var;
        this.b = str;
        this.c = kw0Var;
        this.d = j;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        am0 am0Var = this.a;
        if (am0Var != null) {
            linkedHashMapW.put("navigated from", new sz0(am0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("photo id", new sz0(this.b));
        kw0 kw0Var = this.c;
        if (kw0Var != null) {
            linkedHashMapW.put("source", new sz0(kw0Var.getAnalyticsValue()));
        }
        linkedHashMapW.put("trail id", new jz0(this.d));
        gb0Var.b("trail details photo viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("TrailDetailsPhotoViewed : ", sjk.e(new Pair("navigated_from", this.a), new Pair("photo_id", this.b), new Pair("review_id", null), new Pair("source", this.c), new Pair("trail_id", Long.valueOf(this.d))));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wyz)) {
            return false;
        }
        wyz wyzVar = (wyz) obj;
        return this.a == wyzVar.a && Intrinsics.f(this.b, wyzVar.b) && this.c == wyzVar.c && this.d == wyzVar.d;
    }

    public final int hashCode() {
        am0 am0Var = this.a;
        int iA = fbu.a((am0Var == null ? 0 : am0Var.hashCode()) * 31, 961, this.b);
        kw0 kw0Var = this.c;
        return Long.hashCode(this.d) + ((iA + (kw0Var != null ? kw0Var.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "TrailDetailsPhotoViewedEvent(navigated_from=" + this.a + ", photo_id=" + this.b + ", review_id=null, source=" + this.c + ", trail_id=" + this.d + ")";
    }
}
