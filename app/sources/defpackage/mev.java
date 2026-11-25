package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mev extends du8 implements suh, xr9, w0f {
    public ufv r;
    public final diy s;

    public mev(vf1 vf1Var, ioy ioyVar, fqd fqdVar, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function2, ufv ufvVar, e05 e05Var) {
        this.r = ufvVar;
        diy diyVar = new diy(vf1Var, ioyVar, fqdVar, function1, i, z, i2, i3, list, function2, ufvVar, e05Var, null);
        c1(diyVar);
        this.s = diyVar;
        if (this.r == null) {
            throw d6e.x("Do not use SelectionCapableStaticTextModifier unless selectionController != null");
        }
    }

    @Override // defpackage.suh
    public final int A0(ckj ckjVar, znk znkVar, int i) {
        return this.s.A0(ckjVar, znkVar, i);
    }

    @Override // defpackage.suh
    public final int G(ckj ckjVar, znk znkVar, int i) {
        return this.s.G(ckjVar, znkVar, i);
    }

    @Override // defpackage.w0f
    public final void J(w4n w4nVar) {
        ufv ufvVar = this.r;
        if (ufvVar != null) {
            ufvVar.e = lng.c(ufvVar.e, w4nVar, null, 2);
            tgv tgvVar = ufvVar.c;
            long j = ufvVar.b;
            ugv ugvVar = (ugv) tgvVar;
            ugvVar.a = false;
            qfv qfvVar = ugvVar.e;
            if (qfvVar != null) {
                qfvVar.invoke(Long.valueOf(j));
            }
        }
    }

    @Override // defpackage.suh
    public final int O(ckj ckjVar, znk znkVar, int i) {
        return this.s.O(ckjVar, znkVar, i);
    }

    @Override // defpackage.n7l
    public final boolean R0() {
        return false;
    }

    @Override // defpackage.suh
    public final nok c(ook ookVar, znk znkVar, long j) {
        return this.s.c(ookVar, znkVar, j);
    }

    @Override // defpackage.xr9
    public final void f(dvh dvhVar) throws Throwable {
        this.s.f(dvhVar);
    }

    @Override // defpackage.suh
    public final int g(ckj ckjVar, znk znkVar, int i) {
        return this.s.g(ckjVar, znkVar, i);
    }
}
