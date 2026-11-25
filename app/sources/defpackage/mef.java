package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mef {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;

    public mef(int i, long j, String str, String str2, String str3) {
        d6e.y(str, str2, str3);
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mef)) {
            return false;
        }
        mef mefVar = (mef) obj;
        return u9f.a(this.a, mefVar.a) && Intrinsics.f(this.b, mefVar.b) && Intrinsics.f(this.c, mefVar.c) && Intrinsics.f(this.d, mefVar.d) && this.e == mefVar.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + fbu.a(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        String strB = u9f.b(this.a);
        String strB2 = d6e.B("GuideTitleHtmlText(value=", this.b, ")");
        String strB3 = d6e.B("BaseGuidePhotoUrl(value=", this.c, ")");
        StringBuilder sbW = rr4.w("ParkGuide(id=", strB, ", guideTitleHtmlText=", strB2, ", basePhotoUrl=");
        rr4.B(sbW, strB3, ", photoBackgroundFallbackColorHex=", this.d, ", trailCount=");
        return d6e.q(sbW, ")", this.e);
    }
}
