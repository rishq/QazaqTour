package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yj2 extends zvz {
    public final mm2 j;

    public yj2(mm2 mm2Var) {
        mm2Var.getClass();
        this.j = mm2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof yj2) && Intrinsics.f(this.j, ((yj2) obj).j);
    }

    public final int hashCode() {
        return this.j.hashCode();
    }

    public final String toString() {
        return "ThirdPartyLogin(thirdParty=" + this.j + ")";
    }
}
