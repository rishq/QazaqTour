package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zl00 implements b80 {
    public final vl00 a;

    public zl00(vl00 vl00Var) {
        this.a = vl00Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zl00) && Intrinsics.f(this.a, ((zl00) obj).a);
    }

    public final int hashCode() {
        vl00 vl00Var = this.a;
        if (vl00Var == null) {
            return 0;
        }
        return vl00Var.hashCode();
    }

    public final String toString() {
        return "TrailVisitationsTrailComponent(model=" + this.a + ")";
    }
}
