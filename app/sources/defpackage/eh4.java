package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class eh4 extends gh4 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(eh4.class, "consumed$volatile");
    private volatile /* synthetic */ int consumed$volatile;
    public final d3s e;
    public final boolean f;

    public /* synthetic */ eh4(d3s d3sVar, boolean z) {
        this(d3sVar, z, h.b, -3, im3.SUSPEND);
    }

    @Override // defpackage.gh4, defpackage.ycd
    public final Object collect(add addVar, Continuation continuation) {
        if (this.c != -3) {
            Object objCollect = super.collect(addVar, continuation);
            return objCollect == vo6.COROUTINE_SUSPENDED ? objCollect : Unit.a;
        }
        boolean z = this.f;
        if (z && g.getAndSet(this, 1) == 1) {
            k530.f("ReceiveChannel.consumeAsFlow can be collected just once");
            return null;
        }
        Object objX = j740.x(addVar, this.e, z, continuation);
        return objX == vo6.COROUTINE_SUSPENDED ? objX : Unit.a;
    }

    @Override // defpackage.gh4
    public final String f() {
        return "channel=" + this.e;
    }

    @Override // defpackage.gh4
    public final Object g(acr acrVar, Continuation continuation) throws Throwable {
        Object objX = j740.x(new dlv(acrVar), this.e, this.f, continuation);
        return objX == vo6.COROUTINE_SUSPENDED ? objX : Unit.a;
    }

    @Override // defpackage.gh4
    public final gh4 h(CoroutineContext coroutineContext, int i, im3 im3Var) {
        return new eh4(this.e, this.f, coroutineContext, i, im3Var);
    }

    @Override // defpackage.gh4
    public final ycd i() {
        return new eh4(this.e, this.f);
    }

    @Override // defpackage.gh4
    public final d3s j(to6 to6Var) {
        if (!this.f || g.getAndSet(this, 1) != 1) {
            return this.c == -3 ? this.e : super.j(to6Var);
        }
        k530.f("ReceiveChannel.consumeAsFlow can be collected just once");
        return null;
    }

    public eh4(d3s d3sVar, boolean z, CoroutineContext coroutineContext, int i, im3 im3Var) {
        super(coroutineContext, i, im3Var);
        this.e = d3sVar;
        this.f = z;
    }
}
