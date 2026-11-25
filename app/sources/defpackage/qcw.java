package defpackage;

import ch.qos.logback.classic.Level;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qcw implements to6, yiv {
    public final /* synthetic */ to6 b;
    public final sm3 c;

    public qcw(to6 to6Var, sm3 sm3Var) {
        to6Var.getClass();
        this.b = to6Var;
        this.c = sm3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(a6h a6hVar, yk6 yk6Var) {
        pcw pcwVar;
        if (yk6Var instanceof pcw) {
            pcwVar = (pcw) yk6Var;
            int i = pcwVar.k;
            if ((i & Level.ALL_INT) != 0) {
                pcwVar.k = i - Level.ALL_INT;
            } else {
                pcwVar = new pcw(this, yk6Var);
            }
        } else {
            pcwVar = new pcw(this, yk6Var);
        }
        Object obj = pcwVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = pcwVar.k;
        byte b = 1;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                CoroutineContext.Element element = this.b.getCoroutineContext().get(hct.j);
                if (element == null) {
                    throw new IllegalStateException("Internal error, context should have a job.");
                }
                pcwVar.h = a6hVar;
                pcwVar.k = 1;
                d74 d74Var = new d74(1, ozg.b(pcwVar));
                d74Var.q();
                ((m7h) element).m(new nrr(d74Var, b));
                if (d74Var.o() == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                a6hVar = pcwVar.h;
                hzg.W(obj);
            }
            a6hVar.invoke();
            return Unit.a;
        } catch (Throwable th) {
            a6hVar.invoke();
            throw th;
        }
    }

    @Override // defpackage.yiv
    public final boolean close(Throwable th) {
        return this.c.c(th, false);
    }

    @Override // defpackage.to6
    public final CoroutineContext getCoroutineContext() {
        return this.b.getCoroutineContext();
    }

    @Override // defpackage.yiv
    public final void invokeOnClose(Function1 function1) {
        this.c.invokeOnClose(function1);
    }

    @Override // defpackage.yiv
    public final boolean isClosedForSend() {
        return this.c.isClosedForSend();
    }

    @Override // defpackage.yiv
    public final Object send(Object obj, Continuation continuation) {
        return this.c.send(obj, continuation);
    }

    @Override // defpackage.yiv
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public final Object mo44trySendJP2dKIU(Object obj) {
        return this.c.mo44trySendJP2dKIU(obj);
    }
}
