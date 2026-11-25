package io.ktor.websocket;

import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.to6;
import defpackage.vo6;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
@pf8(c = "io.ktor.websocket.WebSocketWriter$writeLoopJob$1", f = "WebSocketWriter.kt", l = {44}, m = "invokeSuspend")
public final class WebSocketWriter$writeLoopJob$1 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ WebSocketWriter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSocketWriter$writeLoopJob$1(WebSocketWriter webSocketWriter, Continuation<? super WebSocketWriter$writeLoopJob$1> continuation) {
        super(2, continuation);
        this.this$0 = webSocketWriter;
    }

    @Override // defpackage.x23
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebSocketWriter$writeLoopJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
        return ((WebSocketWriter$writeLoopJob$1) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        ObjectPool objectPool;
        Object obj2;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            hzg.W(obj);
            ObjectPool<ByteBuffer> pool = this.this$0.getPool();
            WebSocketWriter webSocketWriter = this.this$0;
            ByteBuffer byteBufferBorrow = pool.borrow();
            try {
                this.L$0 = pool;
                this.L$1 = byteBufferBorrow;
                this.label = 1;
                if (webSocketWriter.writeLoop(byteBufferBorrow, this) == vo6Var) {
                    return vo6Var;
                }
                objectPool = pool;
                obj2 = byteBufferBorrow;
            } catch (Throwable th2) {
                th = th2;
                objectPool = pool;
                obj2 = byteBufferBorrow;
                objectPool.recycle(obj2);
                throw th;
            }
        } else {
            if (i != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj2 = this.L$1;
            objectPool = (ObjectPool) this.L$0;
            try {
                hzg.W(obj);
            } catch (Throwable th3) {
                th = th3;
                objectPool.recycle(obj2);
                throw th;
            }
        }
        Unit unit = Unit.a;
        objectPool.recycle(obj2);
        return Unit.a;
    }
}
