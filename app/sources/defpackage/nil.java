package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DispatchException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nil implements c74, hq20 {
    public final d74 b;
    public final /* synthetic */ oil c;

    public nil(oil oilVar, d74 d74Var) {
        this.c = oilVar;
        this.b = d74Var;
    }

    @Override // defpackage.hq20
    public final void b(nbv nbvVar, int i) {
        this.b.b(nbvVar, i);
    }

    @Override // defpackage.c74
    public final boolean cancel(Throwable th) {
        return this.b.cancel(th);
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.b.f;
    }

    @Override // defpackage.c74
    public final void i(Function1 function1) {
        this.b.i(function1);
    }

    @Override // defpackage.c74
    public final boolean isCancelled() {
        return this.b.p() instanceof i74;
    }

    @Override // defpackage.c74
    public final pq8 r(Object obj, y3e y3eVar) {
        oil oilVar = this.c;
        pqg pqgVar = new pqg(oilVar, this);
        pq8 pq8VarE = this.b.E((Unit) obj, pqgVar);
        if (pq8VarE != null) {
            oil.j.set(oilVar, null);
        }
        return pq8VarE;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        this.b.resumeWith(obj);
    }

    @Override // defpackage.c74
    public final void v(Object obj, y3e y3eVar) throws DispatchException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = oil.j;
        oil oilVar = this.c;
        atomicReferenceFieldUpdater.set(oilVar, null);
        qyj qyjVar = new qyj(oilVar, this);
        d74 d74Var = this.b;
        d74Var.B(d74Var.d, new km3((Object) qyjVar, (byte) 1), (Unit) obj);
    }

    @Override // defpackage.c74
    public final void x(Object obj) throws DispatchException {
        this.b.x(obj);
    }
}
