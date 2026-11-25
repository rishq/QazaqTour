package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zo9 implements sy0, xa0 {
    public final String a;
    public final oh0 b;

    public zo9(String str, oh0 oh0Var) {
        str.getClass();
        oh0Var.getClass();
        this.a = str;
        this.b = oh0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("downloads count", new sz0(this.a));
        linkedHashMapW.put("page state", new sz0(this.b.getAnalyticsValue()));
        gb0Var.b("downloads viewed", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("DownloadsViewed : ", sjk.e(new Pair("downloads_count", this.a), new Pair("page_state", this.b)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zo9)) {
            return false;
        }
        zo9 zo9Var = (zo9) obj;
        return Intrinsics.f(this.a, zo9Var.a) && this.b == zo9Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DownloadsViewedEvent(downloads_count=" + this.a + ", page_state=" + this.b + ")";
    }
}
