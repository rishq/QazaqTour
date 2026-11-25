package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pl2 extends ul2 {
    public final mm2 a;

    public pl2(mm2 mm2Var) {
        mm2Var.getClass();
        this.a = mm2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pl2) && Intrinsics.f(this.a, ((pl2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "LaunchThirdPartyAuth(thirdParty=" + this.a + ")";
    }
}
