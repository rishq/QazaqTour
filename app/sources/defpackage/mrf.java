package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mrf implements trf {
    public final hrf a;
    public final wu9 b;

    public mrf(hrf hrfVar, wu9 wu9Var) {
        hrfVar.getClass();
        this.a = hrfVar;
        this.b = wu9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mrf)) {
            return false;
        }
        mrf mrfVar = (mrf) obj;
        return Intrinsics.f(this.a, mrfVar.a) && Intrinsics.f(this.b, mrfVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        wu9 wu9Var = this.b;
        return iHashCode + (wu9Var == null ? 0 : Long.hashCode(wu9Var.b));
    }

    public final String toString() {
        return "AddToCalendar(event=" + this.a + ", estimatedDuration=" + this.b + ")";
    }
}
