package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xh6 implements sy0, xa0 {
    public final String a;
    public final ar0 b;
    public final String c;
    public final cr0 d;

    public xh6(String str, ar0 ar0Var, String str2, cr0 cr0Var) {
        ar0Var.getClass();
        str2.getClass();
        cr0Var.getClass();
        this.a = str;
        this.b = ar0Var;
        this.c = str2;
        this.d = cr0Var;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "content id", linkedHashMapW);
        }
        linkedHashMapW.put("content type", new sz0(this.b.getAnalyticsValue()));
        linkedHashMapW.put("owner id", new sz0(this.c));
        linkedHashMapW.put("report location", new sz0(this.d.getAnalyticsValue()));
        gb0Var.b("content reported", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("ContentReported : ", sjk.e(new Pair("block_user", null), new Pair("content_id", this.a), new Pair("content_type", this.b), new Pair("other_text_reason", null), new Pair("owner_id", this.c), new Pair("report_location", this.d), new Pair("report_reason", null)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xh6)) {
            return false;
        }
        xh6 xh6Var = (xh6) obj;
        return Intrinsics.f(this.a, xh6Var.a) && this.b == xh6Var.b && Intrinsics.f(this.c, xh6Var.c) && this.d == xh6Var.d;
    }

    public final int hashCode() {
        String str = this.a;
        return (this.d.hashCode() + fbu.a((this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 961, 31, this.c)) * 31;
    }

    public final String toString() {
        return "ContentReportedEvent(block_user=null, content_id=" + this.a + ", content_type=" + this.b + ", other_text_reason=null, owner_id=" + this.c + ", report_location=" + this.d + ", report_reason=null)";
    }
}
