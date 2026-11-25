package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class g2l {
    public final long a;
    public final String b;
    public final yap c;
    public final String d;
    public final boolean e;

    public g2l(long j, String str, yap yapVar, String str2, boolean z) {
        this.a = j;
        this.b = str;
        this.c = yapVar;
        this.d = str2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof g2l) {
            g2l g2lVar = (g2l) obj;
            if (this.a == g2lVar.a && this.b.equals(g2lVar.b) && this.c.equals(g2lVar.c) && Intrinsics.f(this.d, g2lVar.d) && this.e == g2lVar.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + fbu.a(Long.hashCode(this.a) * 31, 31, this.b)) * 31;
        String str = this.d;
        return Boolean.hashCode(this.e) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Metadata(id=", pjf.W(this.a), ", slug=", d6e.B("Slug(value=", this.b, ")"), ", parkDownloadInfo=");
        sbW.append(this.c);
        sbW.append(", shortName=");
        sbW.append(this.d);
        sbW.append(", showDownloadOption=");
        return u.m(")", sbW, this.e);
    }
}
