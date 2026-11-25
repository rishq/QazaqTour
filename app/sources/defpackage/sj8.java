package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sj8 implements xj8 {
    public final hk8 a;

    public sj8(hk8 hk8Var) {
        hk8Var.getClass();
        this.a = hk8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof sj8) && Intrinsics.f(this.a, ((sj8) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "DeepLinkingIgnored(deeplinkUri=" + this.a + ")";
    }
}
