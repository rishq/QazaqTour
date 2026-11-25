package defpackage;

import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class n9f implements sy0, xa0 {
    public final String a;
    public final Long b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public n9f(String str, Long l, String str2, String str3, String str4, String str5) {
        str3.getClass();
        str5.getClass();
        this.a = str;
        this.b = l;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        String str = this.a;
        if (str != null) {
            u.C(str, "click text", linkedHashMapW);
        }
        Long l = this.b;
        if (l != null) {
            linkedHashMapW.put("content section index", new jz0(l.longValue()));
        }
        String str2 = this.c;
        if (str2 != null) {
            u.C(str2, "content section title source", linkedHashMapW);
        }
        linkedHashMapW.put("guide id", new sz0(this.d));
        String str3 = this.e;
        if (str3 != null) {
            u.C(str3, "section type", linkedHashMapW);
        }
        linkedHashMapW.put(RtspHeaders.Values.URL, new sz0(this.f));
        gb0Var.b("guide content section link clicked", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("GuideContentSectionLinkClicked : ", sjk.e(new Pair("click_text", this.a), new Pair("content_section_index", this.b), new Pair("content_section_title_source", this.c), new Pair("guide_id", this.d), new Pair("section_type", this.e), new Pair(RtspHeaders.Values.URL, this.f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n9f)) {
            return false;
        }
        n9f n9fVar = (n9f) obj;
        return Intrinsics.f(this.a, n9fVar.a) && Intrinsics.f(this.b, n9fVar.b) && Intrinsics.f(this.c, n9fVar.c) && Intrinsics.f(this.d, n9fVar.d) && Intrinsics.f(this.e, n9fVar.e) && Intrinsics.f(this.f, n9fVar.f);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.c;
        int iA = fbu.a((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.d);
        String str3 = this.e;
        return this.f.hashCode() + ((iA + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbH = hza.h("GuideContentSectionLinkClickedEvent(click_text=", this.a, ", content_section_index=", this.b, ", content_section_title_source=");
        rr4.B(sbH, this.c, ", guide_id=", this.d, ", section_type=");
        return rr4.r(sbH, this.e, ", url=", this.f, ")");
    }
}
