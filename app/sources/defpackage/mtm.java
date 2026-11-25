package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mtm extends ul2 {
    public final h40 a;

    public mtm(h40 h40Var) {
        h40Var.getClass();
        this.a = h40Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mtm) && Intrinsics.f(this.a, ((mtm) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ShareCustomRouteAfterPrivacyUpdate(identity=" + this.a + ")";
    }
}
