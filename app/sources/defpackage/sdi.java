package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sdi {
    private final String href;
    private final String method;
    private final wdi rel;

    public sdi(wdi wdiVar, String str, String str2) {
        wdiVar.getClass();
        str.getClass();
        str2.getClass();
        this.rel = wdiVar;
        this.href = str;
        this.method = str2;
    }

    public static /* synthetic */ sdi copy$default(sdi sdiVar, wdi wdiVar, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            wdiVar = sdiVar.rel;
        }
        if ((i & 2) != 0) {
            str = sdiVar.href;
        }
        if ((i & 4) != 0) {
            str2 = sdiVar.method;
        }
        return sdiVar.copy(wdiVar, str, str2);
    }

    public final wdi component1() {
        return this.rel;
    }

    public final String component2() {
        return this.href;
    }

    public final String component3() {
        return this.method;
    }

    public final sdi copy(wdi wdiVar, String str, String str2) {
        wdiVar.getClass();
        str.getClass();
        str2.getClass();
        return new sdi(wdiVar, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sdi)) {
            return false;
        }
        sdi sdiVar = (sdi) obj;
        return this.rel == sdiVar.rel && Intrinsics.f(this.href, sdiVar.href) && Intrinsics.f(this.method, sdiVar.method);
    }

    public final String getHref() {
        return this.href;
    }

    public final String getMethod() {
        return this.method;
    }

    public final wdi getRel() {
        return this.rel;
    }

    public int hashCode() {
        return this.method.hashCode() + fbu.a(this.rel.hashCode() * 31, 31, this.href);
    }

    public String toString() {
        wdi wdiVar = this.rel;
        String str = this.href;
        String str2 = this.method;
        StringBuilder sb = new StringBuilder("LinkModel(rel=");
        sb.append(wdiVar);
        sb.append(", href=");
        sb.append(str);
        sb.append(", method=");
        return u.p(sb, str2, ")");
    }
}
