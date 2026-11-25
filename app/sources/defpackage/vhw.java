package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vhw {
    public final y3e a;

    public final boolean equals(Object obj) {
        if (obj instanceof vhw) {
            return Intrinsics.f(this.a, ((vhw) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SizedImageDebugAction(action=" + this.a + ")";
    }
}
