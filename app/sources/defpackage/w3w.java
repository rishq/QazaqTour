package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w3w {
    private final String displayText;
    private final String imageUrl;
    private final String pageUrl;

    public w3w(String str, String str2, String str3) {
        d6e.y(str, str2, str3);
        this.displayText = str;
        this.pageUrl = str2;
        this.imageUrl = str3;
    }

    public static /* synthetic */ w3w copy$default(w3w w3wVar, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = w3wVar.displayText;
        }
        if ((i & 2) != 0) {
            str2 = w3wVar.pageUrl;
        }
        if ((i & 4) != 0) {
            str3 = w3wVar.imageUrl;
        }
        return w3wVar.copy(str, str2, str3);
    }

    public final String component1() {
        return this.displayText;
    }

    public final String component2() {
        return this.pageUrl;
    }

    public final String component3() {
        return this.imageUrl;
    }

    public final w3w copy(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new w3w(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w3w)) {
            return false;
        }
        w3w w3wVar = (w3w) obj;
        return Intrinsics.f(this.displayText, w3wVar.displayText) && Intrinsics.f(this.pageUrl, w3wVar.pageUrl) && Intrinsics.f(this.imageUrl, w3wVar.imageUrl);
    }

    public final String getDisplayText() {
        return this.displayText;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getPageUrl() {
        return this.pageUrl;
    }

    public int hashCode() {
        return this.imageUrl.hashCode() + fbu.a(this.displayText.hashCode() * 31, 31, this.pageUrl);
    }

    public String toString() {
        String str = this.displayText;
        String str2 = this.pageUrl;
        return u.p(rr4.w("ShareableLink(displayText=", str, ", pageUrl=", str2, ", imageUrl="), this.imageUrl, ")");
    }
}
