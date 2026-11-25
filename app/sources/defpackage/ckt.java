package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ckt {
    public final rrt a;
    public final boolean b;

    public /* synthetic */ ckt(rrt rrtVar, int i) {
        this((i & 1) != 0 ? null : rrtVar, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ckt)) {
            return false;
        }
        ckt cktVar = (ckt) obj;
        return Intrinsics.f(this.a, cktVar.a) && this.b == cktVar.b;
    }

    public final int hashCode() {
        rrt rrtVar = this.a;
        return Boolean.hashCode(this.b) + ((rrtVar == null ? 0 : rrtVar.hashCode()) * 31);
    }

    public final String toString() {
        return "ReviewHelpfulState(votes=" + this.a + ", isUpdating=" + this.b + ")";
    }

    public ckt(rrt rrtVar, boolean z) {
        this.a = rrtVar;
        this.b = z;
    }
}
