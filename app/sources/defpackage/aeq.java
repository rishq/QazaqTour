package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aeq implements ceq {
    public final wdq a;

    public aeq(wdq wdqVar) {
        this.a = wdqVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof aeq) && Intrinsics.f(this.a, ((aeq) obj).a);
    }

    public final int hashCode() {
        wdq wdqVar = this.a;
        if (wdqVar == null) {
            return 0;
        }
        return wdqVar.hashCode();
    }

    public final String toString() {
        return "Loading(cachedPlanCard=" + this.a + ")";
    }
}
