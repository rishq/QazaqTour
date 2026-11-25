package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class klc {
    private final String href;
    private final String method;
    private final String payload;
    private final llc rel;

    public klc(String str, String str2, llc llcVar, String str3) {
        str.getClass();
        str2.getClass();
        llcVar.getClass();
        this.href = str;
        this.method = str2;
        this.rel = llcVar;
        this.payload = str3;
    }

    public static /* synthetic */ klc copy$default(klc klcVar, String str, String str2, llc llcVar, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = klcVar.href;
        }
        if ((i & 2) != 0) {
            str2 = klcVar.method;
        }
        if ((i & 4) != 0) {
            llcVar = klcVar.rel;
        }
        if ((i & 8) != 0) {
            str3 = klcVar.payload;
        }
        return klcVar.copy(str, str2, llcVar, str3);
    }

    public final String component1() {
        return this.href;
    }

    public final String component2() {
        return this.method;
    }

    public final llc component3() {
        return this.rel;
    }

    public final String component4() {
        return this.payload;
    }

    public final klc copy(String str, String str2, llc llcVar, String str3) {
        str.getClass();
        str2.getClass();
        llcVar.getClass();
        return new klc(str, str2, llcVar, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof klc)) {
            return false;
        }
        klc klcVar = (klc) obj;
        return Intrinsics.f(this.href, klcVar.href) && Intrinsics.f(this.method, klcVar.method) && this.rel == klcVar.rel && Intrinsics.f(this.payload, klcVar.payload);
    }

    public final String getHref() {
        return this.href;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getPayload() {
        return this.payload;
    }

    public final llc getRel() {
        return this.rel;
    }

    public int hashCode() {
        int iHashCode = (this.rel.hashCode() + fbu.a(this.href.hashCode() * 31, 31, this.method)) * 31;
        String str = this.payload;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.href;
        String str2 = this.method;
        llc llcVar = this.rel;
        String str3 = this.payload;
        StringBuilder sbW = rr4.w("FeedItemReactionLink(href=", str, ", method=", str2, ", rel=");
        sbW.append(llcVar);
        sbW.append(", payload=");
        sbW.append(str3);
        sbW.append(")");
        return sbW.toString();
    }
}
