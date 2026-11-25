package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z1n implements c2n {
    public final d2n a;

    public z1n(d2n d2nVar) {
        this.a = d2nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z1n) && Intrinsics.f(this.a, ((z1n) obj).a);
    }

    public final int hashCode() {
        d2n d2nVar = this.a;
        if (d2nVar == null) {
            return 0;
        }
        return d2nVar.hashCode();
    }

    public final String toString() {
        return "TaskFailed(failure=" + this.a + ")";
    }
}
