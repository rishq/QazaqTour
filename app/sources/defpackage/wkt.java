package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wkt {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final int f;

    public wkt(String str, String str2, String str3, boolean z, boolean z2, int i) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = z2;
        this.f = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wkt)) {
            return false;
        }
        wkt wktVar = (wkt) obj;
        return Intrinsics.f(this.a, wktVar.a) && Intrinsics.f(this.b, wktVar.b) && Intrinsics.f(this.c, wktVar.c) && this.d == wktVar.d && this.e == wktVar.e && this.f == wktVar.f;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return Integer.hashCode(this.f) + jg3.b(jg3.b((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("ReviewItemCommentViewState(displayComment=", this.a, ", displayCommentHtml=", this.b, ", displayReply=");
        hza.j(this.c, ", isTranslatable=", ", isLoading=", sbW, this.d);
        sbW.append(this.e);
        sbW.append(", toggleIcon=");
        sbW.append(this.f);
        sbW.append(")");
        return sbW.toString();
    }
}
