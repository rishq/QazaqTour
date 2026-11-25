package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y34 extends f44 {
    public final ooj a;

    public y34(ooj oojVar) {
        this.a = oojVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof y34) && Intrinsics.f(this.a, ((y34) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Manual(cameraMode=" + this.a + ")";
    }

    public /* synthetic */ y34() {
        this(moj.b);
    }
}
