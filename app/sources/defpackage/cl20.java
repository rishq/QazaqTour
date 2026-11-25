package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cl20 implements d3s, yiv {
    public final bl20 b;
    public final sm3 c;

    public cl20(bl20 bl20Var, sm3 sm3Var) {
        bl20Var.getClass();
        this.b = bl20Var;
        this.c = sm3Var;
    }

    @Override // defpackage.d3s
    public final void a(CancellationException cancellationException) {
        this.c.a(cancellationException);
    }

    public final y1x b(Object obj) {
        return ln1.f0(a930.G(this.b), null, null, new ocz(this, obj, (Continuation) null), 3);
    }

    @Override // defpackage.yiv
    public final boolean close(Throwable th) {
        return this.c.c(th, false);
    }

    @Override // defpackage.yiv
    public final void invokeOnClose(Function1 function1) {
        this.c.invokeOnClose(function1);
    }

    @Override // defpackage.yiv
    public final boolean isClosedForSend() {
        return this.c.isClosedForSend();
    }

    @Override // defpackage.d3s
    public final lm3 iterator() {
        sm3 sm3Var = this.c;
        sm3Var.getClass();
        return new lm3(sm3Var);
    }

    @Override // defpackage.d3s
    public final m930 k() {
        return this.c.k();
    }

    @Override // defpackage.d3s
    public final m930 l() {
        return this.c.l();
    }

    @Override // defpackage.d3s
    public final Object n() {
        return this.c.n();
    }

    @Override // defpackage.d3s
    public final Object receive(Continuation continuation) {
        return this.c.receive(continuation);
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

    public /* synthetic */ cl20(bl20 bl20Var) {
        this(bl20Var, ut3.I(0, null, null, 6));
    }
}
