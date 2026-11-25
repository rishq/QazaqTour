package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class nfn {
    public final String a;

    public final boolean equals(Object obj) {
        if (obj instanceof nfn) {
            return Intrinsics.f(this.a, ((nfn) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("OAuth2Code(value=", this.a, ")");
    }
}
