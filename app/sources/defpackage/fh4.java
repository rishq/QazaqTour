package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.JobCancellationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class fh4 extends j2 implements ch4 {
    public final sm3 f;

    public fh4(CoroutineContext coroutineContext, sm3 sm3Var, boolean z, boolean z2) {
        super(coroutineContext, z, z2);
        this.f = sm3Var;
    }

    @Override // defpackage.u7h, defpackage.m7h
    public final void a(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(B(), null, this);
        }
        u(cancellationException);
    }

    @Override // defpackage.u7h, defpackage.yiv
    public boolean close(Throwable th) {
        return this.f.c(th, false);
    }

    @Override // defpackage.d3s
    public final Object d(lwx lwxVar) {
        sm3 sm3Var = this.f;
        sm3Var.getClass();
        Object objC = sm3.C(sm3Var, lwxVar);
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        return objC;
    }

    @Override // defpackage.yiv
    public final void invokeOnClose(Function1 function1) {
        this.f.invokeOnClose(function1);
    }

    @Override // defpackage.yiv
    public final boolean isClosedForSend() {
        return this.f.isClosedForSend();
    }

    @Override // defpackage.d3s
    public final boolean isEmpty() {
        return this.f.isEmpty();
    }

    @Override // defpackage.d3s
    public final lm3 iterator() {
        sm3 sm3Var = this.f;
        sm3Var.getClass();
        return new lm3(sm3Var);
    }

    @Override // defpackage.d3s
    public final m930 k() {
        return this.f.k();
    }

    @Override // defpackage.d3s
    public final m930 l() {
        return this.f.l();
    }

    @Override // defpackage.d3s
    public final Object n() {
        return this.f.n();
    }

    @Override // defpackage.d3s
    public final Object receive(Continuation continuation) {
        return this.f.receive(continuation);
    }

    @Override // defpackage.yiv
    public Object send(Object obj, Continuation continuation) {
        return this.f.send(obj, continuation);
    }

    @Override // defpackage.yiv
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public Object mo44trySendJP2dKIU(Object obj) {
        return this.f.mo44trySendJP2dKIU(obj);
    }

    @Override // defpackage.u7h
    public final void u(CancellationException cancellationException) {
        this.f.c(cancellationException, true);
        t(cancellationException);
    }
}
