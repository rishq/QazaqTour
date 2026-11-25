package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class fmh extends emh implements xfh {
    public final xvh d = myh.a(f2i.PUBLICATION, new a6h(this, 12));

    @Override // defpackage.emh
    public final mkh E() {
        return H().g.c;
    }

    @Override // defpackage.eos, defpackage.dos
    public final List a() {
        return H().a();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof fmh) && Intrinsics.f(H(), ((fmh) obj).H());
    }

    @Override // defpackage.aeh
    public final String getName() {
        return u.o(new StringBuilder("<get-"), H().g.b, '>');
    }

    @Override // defpackage.aeh
    public final List getParameters() {
        return H().getParameters();
    }

    @Override // defpackage.aeh
    public final fgh getReturnType() {
        return H().getReturnType();
    }

    public final int hashCode() {
        return H().hashCode();
    }

    public final String toString() {
        return "getter of " + H();
    }

    @Override // defpackage.dos
    public final yw3 v() {
        return (yw3) this.d.getValue();
    }
}
