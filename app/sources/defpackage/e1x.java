package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e1x {
    public final q1x a;
    public final v1x b;

    static {
        new e1x(o1x.a, null);
    }

    public e1x(q1x q1xVar, v1x v1xVar) {
        this.a = q1xVar;
        this.b = v1xVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1x)) {
            return false;
        }
        e1x e1xVar = (e1x) obj;
        return this.a.equals(e1xVar.a) && Intrinsics.f(this.b, e1xVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        v1x v1xVar = this.b;
        return iHashCode + (v1xVar == null ? 0 : v1xVar.hashCode());
    }

    public final String toString() {
        return "StampShareItemViewState(stampLayout=" + this.a + ", stats=" + this.b + ")";
    }
}
