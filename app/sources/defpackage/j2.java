package defpackage;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CompletionHandlerException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j2 extends u7h implements Continuation, to6 {
    public final CoroutineContext e;

    public j2(CoroutineContext coroutineContext, boolean z, boolean z2) {
        super(z2);
        if (z) {
            P((m7h) coroutineContext.get(hct.j));
        }
        this.e = coroutineContext.plus(this);
    }

    @Override // defpackage.u7h
    public final String B() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // defpackage.u7h
    public final void O(CompletionHandlerException completionHandlerException) {
        si3.E(this.e, completionHandlerException);
    }

    @Override // defpackage.u7h
    public String U() {
        return super.U();
    }

    @Override // defpackage.u7h
    public final void Y(Object obj) {
        if (!(obj instanceof gf5)) {
            g0(obj);
        } else {
            gf5 gf5Var = (gf5) obj;
            f0(gf5Var.a, rp.a.getIntVolatile(gf5Var, gf5.b) == 1);
        }
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.e;
    }

    @Override // defpackage.to6
    public final CoroutineContext getCoroutineContext() {
        return this.e;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thB = gct.b(obj);
        if (thB != null) {
            obj = new gf5(thB, false);
        }
        Object objT = T(obj);
        if (objT == al6.m) {
            return;
        }
        p(objT);
    }

    public void g0(Object obj) {
    }

    public void f0(Throwable th, boolean z) {
    }
}
