package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gr5 {
    public final mys a;
    public final String b;

    public gr5(mys mysVar, String str) {
        this.a = mysVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gr5)) {
            return false;
        }
        gr5 gr5Var = (gr5) obj;
        return Intrinsics.f(this.a, gr5Var.a) && Intrinsics.f(this.b, gr5Var.b);
    }

    public final int hashCode() {
        mys mysVar = this.a;
        int iHashCode = (mysVar == null ? 0 : mysVar.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "ConfigHttpResponse(cfg=" + this.a + ", etag=" + this.b + ")";
    }
}
