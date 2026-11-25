package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jc00 implements b80 {
    public final ec00 a;
    public final kpc b;

    public jc00(ec00 ec00Var, kpc kpcVar) {
        ec00Var.getClass();
        kpcVar.getClass();
        this.a = ec00Var;
        this.b = kpcVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jc00)) {
            return false;
        }
        jc00 jc00Var = (jc00) obj;
        return Intrinsics.f(this.a, jc00Var.a) && Intrinsics.f(this.b, jc00Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TrailPageApiModelTrailComponent(model=" + this.a + ", detailLevel=" + this.b + ")";
    }
}
