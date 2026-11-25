package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class gjn extends qgn {
    public final qgn b;
    public final AtomicReference c;
    public final yin d;
    public final djn e;

    public gjn(djn djnVar, qgn qgnVar, AtomicReference atomicReference, yin yinVar) {
        this.e = djnVar;
        this.b = qgnVar;
        this.c = atomicReference;
        this.d = yinVar;
    }

    public static gjn J(qgn qgnVar) {
        ga6 ga6Var = new ga6();
        AtomicReference atomicReference = new AtomicReference();
        return new gjn(new djn(atomicReference, ga6Var), qgnVar, atomicReference, ga6Var);
    }

    @Override // defpackage.qgn
    public final void D(mzn mznVar) {
        this.e.b(mznVar);
    }
}
