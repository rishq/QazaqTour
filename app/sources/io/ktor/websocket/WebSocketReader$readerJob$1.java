package io.ktor.websocket;

import defpackage.ct10;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.to6;
import defpackage.vo6;
import io.ktor.utils.io.pool.ObjectPool;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ClosedChannelException;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
@pf8(c = "io.ktor.websocket.WebSocketReader$readerJob$1", f = "WebSocketReader.kt", l = {ct10.UUID_FIELD_NUMBER}, m = "invokeSuspend")
public final class WebSocketReader$readerJob$1 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
    final /* synthetic */ ObjectPool<ByteBuffer> $pool;
    Object L$0;
    int label;
    final /* synthetic */ WebSocketReader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebSocketReader$readerJob$1(ObjectPool<ByteBuffer> objectPool, WebSocketReader webSocketReader, Continuation<? super WebSocketReader$readerJob$1> continuation) {
        super(2, continuation);
        this.$pool = objectPool;
        this.this$0 = webSocketReader;
    }

    @Override // defpackage.x23
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebSocketReader$readerJob$1(this.$pool, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
        return ((WebSocketReader$readerJob$1) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX INFO: Infinite loop detected, blocks: 4, insns: 0 */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        ByteBuffer byteBuffer;
        ProtocolViolationException e;
        FrameTooBigException e2;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i = this.label;
        try {
            if (i == 0) {
                hzg.W(obj);
                ByteBuffer byteBufferBorrow = this.$pool.borrow();
                try {
                    WebSocketReader webSocketReader = this.this$0;
                    this.L$0 = byteBufferBorrow;
                    this.label = 1;
                    if (webSocketReader.readLoop(byteBufferBorrow, this) == vo6Var) {
                        return vo6Var;
                    }
                } catch (FrameTooBigException e3) {
                    byteBuffer = byteBufferBorrow;
                    e2 = e3;
                    this.this$0.queue.close(e2);
                    this.$pool.recycle(byteBuffer);
                    this.this$0.queue.close(null);
                    return Unit.a;
                } catch (ProtocolViolationException e4) {
                    byteBuffer = byteBufferBorrow;
                    e = e4;
                    this.this$0.queue.close(e);
                    this.$pool.recycle(byteBuffer);
                    this.this$0.queue.close(null);
                    return Unit.a;
                } catch (ClosedChannelException | CancellationException unused) {
                } catch (IOException unused2) {
                    byteBuffer = byteBufferBorrow;
                    this.this$0.queue.a(null);
                    this.$pool.recycle(byteBuffer);
                    this.this$0.queue.close(null);
                    return Unit.a;
                } catch (Throwable th2) {
                    th = th2;
                    throw th;
                }
                byteBuffer = byteBufferBorrow;
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                byteBuffer = (ByteBuffer) this.L$0;
                try {
                    hzg.W(obj);
                } catch (FrameTooBigException e5) {
                    e2 = e5;
                    this.this$0.queue.close(e2);
                } catch (ProtocolViolationException e6) {
                    e = e6;
                    this.this$0.queue.close(e);
                } catch (ClosedChannelException | CancellationException unused3) {
                } catch (IOException unused4) {
                    this.this$0.queue.a(null);
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            }
            this.$pool.recycle(byteBuffer);
            this.this$0.queue.close(null);
            return Unit.a;
        } catch (Throwable th4) {
            this.$pool.recycle(vo6Var);
            this.this$0.queue.close(null);
            throw th4;
        }
    }
}
