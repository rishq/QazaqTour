package defpackage;

import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o9f implements sy0, xa0 {
    public final long a;
    public final String b;
    public final String c;

    public o9f(long j, String str, String str2) {
        str2.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    @Override // defpackage.xa0
    public final void b(gb0 gb0Var) {
        LinkedHashMap linkedHashMapW = u.w(gb0Var);
        linkedHashMapW.put("content section index", new jz0(this.a));
        linkedHashMapW.put("content section title source", new sz0(this.b));
        linkedHashMapW.put("guide id", new sz0(this.c));
        gb0Var.b("guide content section opened", linkedHashMapW);
    }

    @Override // defpackage.sy0
    public final String c() {
        return fbu.l("GuideContentSectionOpened : ", sjk.e(new Pair("content_section_index", Long.valueOf(this.a)), new Pair("content_section_title_source", this.b), new Pair("guide_id", this.c)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o9f)) {
            return false;
        }
        o9f o9fVar = (o9f) obj;
        return this.a == o9fVar.a && this.b.equals(o9fVar.b) && Intrinsics.f(this.c, o9fVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return u.q(rr4.s(this.a, "GuideContentSectionOpenedEvent(content_section_index=", ", content_section_title_source=", this.b), ", guide_id=", this.c, ")");
    }
}
