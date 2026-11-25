package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rj8 implements xj8 {
    public final hk8 a;

    public rj8(hk8 hk8Var) {
        hk8Var.getClass();
        this.a = hk8Var;
    }

    public final hk8 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rj8) && Intrinsics.f(this.a, ((rj8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DeepLinkingFailure(deeplinkUri=" + this.a + ")";
    }
}
