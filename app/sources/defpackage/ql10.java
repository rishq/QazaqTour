package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ql10 implements xm10 {
    public final pl10 a;
    public final nnx b;
    public final bpy c;

    public ql10(pl10 pl10Var, mnx mnxVar, bpy bpyVar) {
        mnxVar.getClass();
        this.a = pl10Var;
        this.b = mnxVar;
        this.c = bpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ql10)) {
            return false;
        }
        ql10 ql10Var = (ql10) obj;
        return this.a.equals(ql10Var.a) && Intrinsics.f(this.b, ql10Var.b) && this.c.equals(ql10Var.c);
    }

    public final int hashCode() {
        return Integer.hashCode(this.c.a) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "AdditionalBenefits(featureList=" + this.a + ", tier=" + this.b + ", title=" + this.c + ")";
    }
}
