package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pps implements qps {
    public final wq10 a;

    public pps(wq10 wq10Var) {
        this.a = wq10Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof pps) && Intrinsics.f(this.a, ((pps) obj).a);
    }

    public final int hashCode() {
        wq10 wq10Var = this.a;
        if (wq10Var == null) {
            return 0;
        }
        return wq10Var.hashCode();
    }

    public final String toString() {
        return "NotUpgradedToPlus(user=" + this.a + ")";
    }
}
