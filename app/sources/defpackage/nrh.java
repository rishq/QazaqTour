package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class nrh implements txs, ko6 {
    public final CoroutineContext b;
    public final Function2 c;
    public final mj6 d;
    public y1x e;

    public nrh(CoroutineContext coroutineContext, Function2 function2) {
        this.b = coroutineContext;
        this.c = function2;
        this.d = al6.J(coroutineContext.plus(this));
    }

    @Override // defpackage.txs
    public final void d() {
        y1x y1xVar = this.e;
        if (y1xVar != null) {
            cn3.x(y1xVar, "Old job was still running!", null);
        }
        this.e = ln1.f0(this.d, null, null, this.c, 3);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(g gVar) {
        return f.b(this, gVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    public final g getKey() {
        return jo6.b;
    }

    @Override // defpackage.ko6
    public final void handleException(CoroutineContext coroutineContext, Throwable th) throws Throwable {
        am5 am5Var = (am5) coroutineContext.get(am5.c);
        if (am5Var != null) {
            am5Var.k(this, th);
        }
        ko6 ko6Var = (ko6) this.b.get(jo6.b);
        if (ko6Var == null) {
            throw th;
        }
        ko6Var.handleException(coroutineContext, th);
    }

    @Override // defpackage.txs
    public final void i() {
        y1x y1xVar = this.e;
        if (y1xVar != null) {
            y1xVar.u(new z2i());
        }
        this.e = null;
    }

    @Override // defpackage.txs
    public final void k() {
        y1x y1xVar = this.e;
        if (y1xVar != null) {
            y1xVar.u(new z2i());
        }
        this.e = null;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(g gVar) {
        return f.c(this, gVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return f.d(this, coroutineContext);
    }
}
