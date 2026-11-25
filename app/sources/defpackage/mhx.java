package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mhx implements ohx {
    public final mii a;
    public final it4 b;

    public mhx(mii miiVar, it4 it4Var) {
        it4Var.getClass();
        this.a = miiVar;
        this.b = it4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mhx)) {
            return false;
        }
        mhx mhxVar = (mhx) obj;
        return this.a.equals(mhxVar.a) && Intrinsics.f(this.b, mhxVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Dialog(listIdOrSlug=" + this.a + ", info=" + this.b + ")";
    }
}
