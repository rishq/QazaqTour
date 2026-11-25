package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xzl extends f0m {
    public final ggz b;

    public xzl(ggz ggzVar) {
        ggzVar.getClass();
        this.b = ggzVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xzl) && Intrinsics.f(this.b, ((xzl) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "UpdateSelectedActivity(trailAttribute=" + this.b + ")";
    }
}
