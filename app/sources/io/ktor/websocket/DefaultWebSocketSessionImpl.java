package io.ktor.websocket;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import defpackage.al6;
import defpackage.ch4;
import defpackage.cn3;
import defpackage.d3s;
import defpackage.dt8;
import defpackage.ea20;
import defpackage.fbu;
import defpackage.fe5;
import defpackage.ge5;
import defpackage.hct;
import defpackage.hzg;
import defpackage.k530;
import defpackage.le5;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.m7h;
import defpackage.n7h;
import defpackage.oo6;
import defpackage.pf8;
import defpackage.pi9;
import defpackage.to6;
import defpackage.u7h;
import defpackage.ut3;
import defpackage.v39;
import defpackage.vo6;
import defpackage.yiv;
import defpackage.yk6;
import defpackage.yo6;
import defpackage.zgw;
import io.ktor.http.ContentType;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.utils.io.core.BytePacketBuilderKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0000\u0018\u0000 e2\u00020\u00012\u00020\u0002:\u0001eB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\r\u001a\u00020\f2\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\fH\u0096@¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\fH\u0082@¢\u0006\u0004\b\u001f\u0010\u0014J&\u0010$\u001a\u00020\f2\b\u0010!\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\"H\u0082@¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010\u0016J\"\u0010.\u001a\u00020\f2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010-\u001a\u00020,H\u0082@¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020,2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b2\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00103R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020 048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020,078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020,078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u00109R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001e\u0010?\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010B\u001a\u00020A8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010ER*\u0010\u0005\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\u00048\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR*\u0010\u0006\u001a\u00020\u00042\u0006\u0010F\u001a\u00020\u00048\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010G\u001a\u0004\bL\u0010I\"\u0004\bM\u0010KR\"\u0010O\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0N8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010V\u001a\b\u0012\u0004\u0012\u00020,0S8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u001a\u0010Y\u001a\b\u0012\u0004\u0012\u00020,0\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bW\u0010XR\u001e\u0010\\\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010[R$\u0010a\u001a\u00020&2\u0006\u0010]\u001a\u00020&8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b^\u0010(\"\u0004\b_\u0010`R$\u0010d\u001a\u00020\u00042\u0006\u0010]\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bb\u0010I\"\u0004\bc\u0010K¨\u0006f"}, d2 = {"Lio/ktor/websocket/DefaultWebSocketSessionImpl;", "Lio/ktor/websocket/DefaultWebSocketSession;", "Lio/ktor/websocket/WebSocketSession;", "raw", "", "pingIntervalMillis", "timeoutMillis", "<init>", "(Lio/ktor/websocket/WebSocketSession;JJ)V", "", "Lio/ktor/websocket/WebSocketExtension;", "negotiatedExtensions", "", "start", "(Ljava/util/List;)V", "", ContentType.Message.TYPE, "goingAway", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flush", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "terminate", "()V", "Lyiv;", "Lio/ktor/websocket/Frame$Ping;", "ponger", "Lm7h;", "runIncomingProcessor", "(Lyiv;)Lm7h;", "runOutgoingProcessor", "()Lm7h;", "outgoingProcessorLoop", "Lio/ktor/websocket/CloseReason;", "reason", "", "exception", "sendCloseSequence", "(Lio/ktor/websocket/CloseReason;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "tryClose", "()Z", "runOrCancelPinger", "Lzgw;", "packet", "Lio/ktor/websocket/Frame;", "frame", "checkMaxFrameSize", "(Lzgw;Lio/ktor/websocket/Frame;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processIncomingExtensions", "(Lio/ktor/websocket/Frame;)Lio/ktor/websocket/Frame;", "processOutgoingExtensions", "Lio/ktor/websocket/WebSocketSession;", "Lfe5;", "closeReasonRef", "Lfe5;", "Lch4;", "filtered", "Lch4;", "outgoingToBeProcessed", "Lle5;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lle5;", "", "_extensions", "Ljava/util/List;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "newValue", "J", "getPingIntervalMillis", "()J", "setPingIntervalMillis", "(J)V", "getTimeoutMillis", "setTimeoutMillis", "Ldt8;", "closeReason", "Ldt8;", "getCloseReason", "()Ldt8;", "Ld3s;", "getIncoming", "()Ld3s;", "incoming", "getOutgoing", "()Lyiv;", "outgoing", "getExtensions", "()Ljava/util/List;", "extensions", "value", "getMasking", "setMasking", "(Z)V", "masking", "getMaxFrameSize", "setMaxFrameSize", "maxFrameSize", "Companion", "ktor-websockets"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DefaultWebSocketSessionImpl implements DefaultWebSocketSession, WebSocketSession {
    private final List<WebSocketExtension<?>> _extensions;
    private final dt8 closeReason;
    private final fe5 closeReasonRef;
    private volatile /* synthetic */ int closed;
    private final le5 context;
    private final CoroutineContext coroutineContext;
    private final ch4 filtered;
    private final ch4 outgoingToBeProcessed;
    private long pingIntervalMillis;
    volatile /* synthetic */ Object pinger;
    private final WebSocketSession raw;
    private volatile /* synthetic */ int started;
    private long timeoutMillis;
    private static final Frame.Pong EmptyPong = new Frame.Pong(new byte[0], NonDisposableHandle.INSTANCE);
    static final /* synthetic */ AtomicReferenceFieldUpdater pinger$FU = AtomicReferenceFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, Object.class, "pinger");
    private static final /* synthetic */ AtomicIntegerFieldUpdater closed$FU = AtomicIntegerFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, "closed");
    private static final /* synthetic */ AtomicIntegerFieldUpdater started$FU = AtomicIntegerFieldUpdater.newUpdater(DefaultWebSocketSessionImpl.class, "started");

    /* JADX INFO: renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$checkMaxFrameSize$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.websocket.DefaultWebSocketSessionImpl", f = "DefaultWebSocketSession.kt", l = {352}, m = "checkMaxFrameSize")
    public static final class AnonymousClass1 extends yk6 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return DefaultWebSocketSessionImpl.this.checkMaxFrameSize(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$outgoingProcessorLoop$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.websocket.DefaultWebSocketSessionImpl", f = "DefaultWebSocketSession.kt", l = {278, 282, 292}, m = "outgoingProcessorLoop")
    public static final class C04901 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04901(Continuation<? super C04901> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return DefaultWebSocketSessionImpl.this.outgoingProcessorLoop(this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$runIncomingProcessor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.websocket.DefaultWebSocketSessionImpl$runIncomingProcessor$1", f = "DefaultWebSocketSession.kt", l = {397, 199, 252, 205, 206, 208, 223, 238, 252, 252, 252, 252}, m = "invokeSuspend")
    public static final class C04911 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        final /* synthetic */ yiv $ponger;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04911(yiv yivVar, Continuation<? super C04911> continuation) {
            super(2, continuation);
            this.$ponger = yivVar;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04911 c04911 = DefaultWebSocketSessionImpl.this.new C04911(this.$ponger, continuation);
            c04911.L$0 = obj;
            return c04911;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((C04911) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:41:0x016f  */
        /* JADX WARN: Code duplicated, block: B:44:0x0182 A[Catch: all -> 0x0046, TryCatch #2 {all -> 0x0046, blocks: (B:9:0x0041, B:109:0x03af, B:42:0x017a, B:44:0x0182, B:46:0x0192, B:47:0x01ae, B:49:0x01b2, B:51:0x01bc, B:53:0x01ca, B:54:0x01ce, B:57:0x01ec, B:71:0x0238, B:73:0x023c, B:75:0x0242, B:78:0x025d, B:79:0x0261, B:81:0x0265, B:84:0x0280, B:85:0x0284, B:110:0x03b3, B:14:0x006a, B:22:0x00bf, B:25:0x00e4, B:30:0x0100, B:33:0x0125), top: B:157:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:46:0x0192 A[Catch: all -> 0x0046, TryCatch #2 {all -> 0x0046, blocks: (B:9:0x0041, B:109:0x03af, B:42:0x017a, B:44:0x0182, B:46:0x0192, B:47:0x01ae, B:49:0x01b2, B:51:0x01bc, B:53:0x01ca, B:54:0x01ce, B:57:0x01ec, B:71:0x0238, B:73:0x023c, B:75:0x0242, B:78:0x025d, B:79:0x0261, B:81:0x0265, B:84:0x0280, B:85:0x0284, B:110:0x03b3, B:14:0x006a, B:22:0x00bf, B:25:0x00e4, B:30:0x0100, B:33:0x0125), top: B:157:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:49:0x01b2 A[Catch: all -> 0x0046, TryCatch #2 {all -> 0x0046, blocks: (B:9:0x0041, B:109:0x03af, B:42:0x017a, B:44:0x0182, B:46:0x0192, B:47:0x01ae, B:49:0x01b2, B:51:0x01bc, B:53:0x01ca, B:54:0x01ce, B:57:0x01ec, B:71:0x0238, B:73:0x023c, B:75:0x0242, B:78:0x025d, B:79:0x0261, B:81:0x0265, B:84:0x0280, B:85:0x0284, B:110:0x03b3, B:14:0x006a, B:22:0x00bf, B:25:0x00e4, B:30:0x0100, B:33:0x0125), top: B:157:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:51:0x01bc A[Catch: all -> 0x0046, TryCatch #2 {all -> 0x0046, blocks: (B:9:0x0041, B:109:0x03af, B:42:0x017a, B:44:0x0182, B:46:0x0192, B:47:0x01ae, B:49:0x01b2, B:51:0x01bc, B:53:0x01ca, B:54:0x01ce, B:57:0x01ec, B:71:0x0238, B:73:0x023c, B:75:0x0242, B:78:0x025d, B:79:0x0261, B:81:0x0265, B:84:0x0280, B:85:0x0284, B:110:0x03b3, B:14:0x006a, B:22:0x00bf, B:25:0x00e4, B:30:0x0100, B:33:0x0125), top: B:157:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:53:0x01ca A[Catch: all -> 0x0046, TryCatch #2 {all -> 0x0046, blocks: (B:9:0x0041, B:109:0x03af, B:42:0x017a, B:44:0x0182, B:46:0x0192, B:47:0x01ae, B:49:0x01b2, B:51:0x01bc, B:53:0x01ca, B:54:0x01ce, B:57:0x01ec, B:71:0x0238, B:73:0x023c, B:75:0x0242, B:78:0x025d, B:79:0x0261, B:81:0x0265, B:84:0x0280, B:85:0x0284, B:110:0x03b3, B:14:0x006a, B:22:0x00bf, B:25:0x00e4, B:30:0x0100, B:33:0x0125), top: B:157:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:56:0x01ea  */
        /* JADX WARN: Code duplicated, block: B:57:0x01ec A[Catch: all -> 0x0046, PHI: r6 r9 r10
  0x01ec: PHI (r6v24 d3s) = (r6v8 d3s), (r6v26 d3s), (r6v26 d3s) binds: [B:30:0x0100, B:50:0x01ba, B:55:0x01e8] A[DONT_GENERATE, DONT_INLINE]
  0x01ec: PHI (r9v23 zks) = (r9v7 zks), (r9v24 zks), (r9v24 zks) binds: [B:30:0x0100, B:50:0x01ba, B:55:0x01e8] A[DONT_GENERATE, DONT_INLINE]
  0x01ec: PHI (r10v24 els) = (r10v7 els), (r10v25 els), (r10v25 els) binds: [B:30:0x0100, B:50:0x01ba, B:55:0x01e8] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #2 {all -> 0x0046, blocks: (B:9:0x0041, B:109:0x03af, B:42:0x017a, B:44:0x0182, B:46:0x0192, B:47:0x01ae, B:49:0x01b2, B:51:0x01bc, B:53:0x01ca, B:54:0x01ce, B:57:0x01ec, B:71:0x0238, B:73:0x023c, B:75:0x0242, B:78:0x025d, B:79:0x0261, B:81:0x0265, B:84:0x0280, B:85:0x0284, B:110:0x03b3, B:14:0x006a, B:22:0x00bf, B:25:0x00e4, B:30:0x0100, B:33:0x0125), top: B:157:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:61:0x01ff  */
        /* JADX WARN: Code duplicated, block: B:64:0x020f  */
        /* JADX WARN: Code duplicated, block: B:70:0x0237  */
        /* JADX WARN: Code duplicated, block: B:79:0x0261 A[Catch: all -> 0x0046, TryCatch #2 {all -> 0x0046, blocks: (B:9:0x0041, B:109:0x03af, B:42:0x017a, B:44:0x0182, B:46:0x0192, B:47:0x01ae, B:49:0x01b2, B:51:0x01bc, B:53:0x01ca, B:54:0x01ce, B:57:0x01ec, B:71:0x0238, B:73:0x023c, B:75:0x0242, B:78:0x025d, B:79:0x0261, B:81:0x0265, B:84:0x0280, B:85:0x0284, B:110:0x03b3, B:14:0x006a, B:22:0x00bf, B:25:0x00e4, B:30:0x0100, B:33:0x0125), top: B:157:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:81:0x0265 A[Catch: all -> 0x0046, TryCatch #2 {all -> 0x0046, blocks: (B:9:0x0041, B:109:0x03af, B:42:0x017a, B:44:0x0182, B:46:0x0192, B:47:0x01ae, B:49:0x01b2, B:51:0x01bc, B:53:0x01ca, B:54:0x01ce, B:57:0x01ec, B:71:0x0238, B:73:0x023c, B:75:0x0242, B:78:0x025d, B:79:0x0261, B:81:0x0265, B:84:0x0280, B:85:0x0284, B:110:0x03b3, B:14:0x006a, B:22:0x00bf, B:25:0x00e4, B:30:0x0100, B:33:0x0125), top: B:157:0x000a }] */
        /* JADX WARN: Code duplicated, block: B:83:0x027e  */
        /* JADX WARN: Code duplicated, block: B:84:0x0280 A[Catch: all -> 0x0046, TryCatch #2 {all -> 0x0046, blocks: (B:9:0x0041, B:109:0x03af, B:42:0x017a, B:44:0x0182, B:46:0x0192, B:47:0x01ae, B:49:0x01b2, B:51:0x01bc, B:53:0x01ca, B:54:0x01ce, B:57:0x01ec, B:71:0x0238, B:73:0x023c, B:75:0x0242, B:78:0x025d, B:79:0x0261, B:81:0x0265, B:84:0x0280, B:85:0x0284, B:110:0x03b3, B:14:0x006a, B:22:0x00bf, B:25:0x00e4, B:30:0x0100, B:33:0x0125), top: B:157:0x000a }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x0310 -> B:104:0x0318). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x03a7 -> B:109:0x03af). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x0240 -> B:104:0x0318). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.x23
        public final java.lang.Object invokeSuspend(java.lang.Object r30) {
            /*
                Method dump skipped, instruction units count: 1276
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.DefaultWebSocketSessionImpl.C04911.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1", f = "DefaultWebSocketSession.kt", l = {262, 273, 273, 273, 266, 273, 273, 270, 273, 273}, m = "invokeSuspend")
    public static final class C04921 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C04921(Continuation<? super C04921> continuation) {
            super(2, continuation);
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DefaultWebSocketSessionImpl.this.new C04921(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((C04921) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0060, code lost:
        
            if (r10 == r1) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x009c, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close$default(r11, null, r10, 1, null) == r1) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x00b6, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close$default(r11, null, r10, 1, null) == r1) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00ea, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close$default(r10, null, r7, 1, null) == r1) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x0126, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close$default(r10, null, r7, 1, null) == r1) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x013f, code lost:
        
            if (io.ktor.websocket.WebSocketSessionKt.close$default(r10, null, r7, 1, null) == r1) goto L56;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r10v0, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r10v1 */
        /* JADX WARN: Type inference failed for: r10v16, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1] */
        /* JADX WARN: Type inference failed for: r10v18, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r10v2, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r10v21 */
        /* JADX WARN: Type inference failed for: r10v29, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r10v3 */
        /* JADX WARN: Type inference failed for: r10v31, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r10v34 */
        /* JADX WARN: Type inference failed for: r10v35 */
        /* JADX WARN: Type inference failed for: r10v9 */
        /* JADX WARN: Type inference failed for: r7v0 */
        /* JADX WARN: Type inference failed for: r7v1, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r7v10 */
        /* JADX WARN: Type inference failed for: r7v2, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r7v3 */
        /* JADX WARN: Type inference failed for: r7v4, types: [kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r7v5, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r7v6 */
        /* JADX WARN: Type inference failed for: r7v7, types: [io.ktor.websocket.DefaultWebSocketSessionImpl$runOutgoingProcessor$1, kotlin.coroutines.Continuation] */
        /* JADX WARN: Type inference failed for: r7v8 */
        /* JADX WARN: Type inference failed for: r7v9 */
        @Override // defpackage.x23
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 352
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.DefaultWebSocketSessionImpl.C04921.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.DefaultWebSocketSessionImpl$sendCloseSequence$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.websocket.DefaultWebSocketSessionImpl", f = "DefaultWebSocketSession.kt", l = {306}, m = "sendCloseSequence")
    public static final class C04931 extends yk6 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04931(Continuation<? super C04931> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return DefaultWebSocketSessionImpl.this.sendCloseSequence(null, null, this);
        }
    }

    public DefaultWebSocketSessionImpl(WebSocketSession webSocketSession, long j, long j2) {
        webSocketSession.getClass();
        this.raw = webSocketSession;
        this.pinger = null;
        ge5 ge5VarD = cn3.d();
        this.closeReasonRef = ge5VarD;
        this.filtered = ut3.I(8, null, null, 6);
        this.outgoingToBeProcessed = ut3.I(UtilsKt.getOUTGOING_CHANNEL_CAPACITY(), null, null, 6);
        this.closed = 0;
        n7h n7hVar = new n7h((m7h) webSocketSession.getCoroutineContext().get(hct.j));
        this.context = n7hVar;
        this._extensions = new ArrayList();
        this.started = 0;
        this.coroutineContext = webSocketSession.getCoroutineContext().plus(n7hVar).plus(new oo6("ws-default"));
        this.pingIntervalMillis = j;
        this.timeoutMillis = j2;
        this.closeReason = ge5VarD;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object checkMaxFrameSize(zgw zgwVar, Frame frame, Continuation<? super Unit> continuation) throws FrameTooBigException {
        AnonymousClass1 anonymousClass1;
        int i;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Level.ALL_INT) != 0) {
                anonymousClass1.label = i2 - Level.ALL_INT;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            hzg.W(obj);
            int length = frame.getData().length + (zgwVar != null ? BytePacketBuilderKt.getSize(zgwVar) : 0);
            if (length <= getMaxFrameSize()) {
                return Unit.a;
            }
            if (zgwVar != null) {
                zgwVar.close();
            }
            CloseReason.Codes codes = CloseReason.Codes.TOO_BIG;
            StringBuilder sbO = fbu.o(length, "Frame is too big: ", ". Max size is ");
            sbO.append(getMaxFrameSize());
            CloseReason closeReason = new CloseReason(codes, sbO.toString());
            anonymousClass1.I$0 = length;
            anonymousClass1.label = 1;
            if (WebSocketSessionKt.close(this, closeReason, anonymousClass1) == vo6Var) {
                return vo6Var;
            }
            i = length;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = anonymousClass1.I$0;
            hzg.W(obj);
        }
        throw new FrameTooBigException(i);
    }

    public static /* synthetic */ Object goingAway$default(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, String str, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "Server is going down";
        }
        return defaultWebSocketSessionImpl.goingAway(str, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:27:0x006a  */
    /* JADX WARN: Code duplicated, block: B:29:0x007a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00ca -> B:14:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object outgoingProcessorLoop(kotlin.coroutines.Continuation<? super kotlin.Unit> r14) {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.DefaultWebSocketSessionImpl.outgoingProcessorLoop(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Frame processIncomingExtensions(Frame frame) {
        Iterator<T> it = getExtensions().iterator();
        while (it.hasNext()) {
            frame = ((WebSocketExtension) it.next()).processIncomingFrame(frame);
        }
        return frame;
    }

    private final Frame processOutgoingExtensions(Frame frame) {
        Iterator<T> it = getExtensions().iterator();
        while (it.hasNext()) {
            frame = ((WebSocketExtension) it.next()).processOutgoingFrame(frame);
        }
        return frame;
    }

    private final m7h runIncomingProcessor(yiv ponger) {
        return ln1.f0(this, DefaultWebSocketSessionKt.IncomingProcessorCoroutineName.plus(pi9.c), null, new C04911(ponger, null), 2);
    }

    private final void runOrCancelPinger() {
        DefaultWebSocketSessionImpl defaultWebSocketSessionImpl;
        yiv yivVarPinger;
        long pingIntervalMillis = getPingIntervalMillis();
        if (this.closed == 0 && pingIntervalMillis > 0) {
            defaultWebSocketSessionImpl = this;
            yivVarPinger = PingPongKt.pinger(defaultWebSocketSessionImpl, this.raw.getOutgoing(), pingIntervalMillis, getTimeoutMillis(), new DefaultWebSocketSessionImpl$runOrCancelPinger$newPinger$1(this, null));
        } else {
            defaultWebSocketSessionImpl = this;
            yivVarPinger = null;
        }
        yiv yivVar = (yiv) pinger$FU.getAndSet(defaultWebSocketSessionImpl, yivVarPinger);
        if (yivVar != null) {
            yivVar.close(null);
        }
        if (yivVarPinger != null) {
            yivVarPinger.mo44trySendJP2dKIU(EmptyPong);
        }
        if (defaultWebSocketSessionImpl.closed == 0 || yivVarPinger == null) {
            return;
        }
        defaultWebSocketSessionImpl.runOrCancelPinger();
    }

    private final m7h runOutgoingProcessor() {
        return ln1.e0(this, DefaultWebSocketSessionKt.OutgoingProcessorCoroutineName.plus(pi9.c), yo6.UNDISPATCHED, new C04921(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object sendCloseSequence(CloseReason closeReason, Throwable th, Continuation<? super Unit> continuation) {
        C04931 c04931;
        if (continuation instanceof C04931) {
            c04931 = (C04931) continuation;
            int i = c04931.label;
            if ((i & Level.ALL_INT) != 0) {
                c04931.label = i - Level.ALL_INT;
            } else {
                c04931 = new C04931(continuation);
            }
        } else {
            c04931 = new C04931(continuation);
        }
        Object obj = c04931.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04931.label;
        try {
            if (i2 == 0) {
                hzg.W(obj);
                if (!tryClose()) {
                    return Unit.a;
                }
                Logger logger = DefaultWebSocketSessionKt.getLOGGER();
                if (LoggerJvmKt.isTraceEnabled(logger)) {
                    logger.trace("Sending Close Sequence for session " + this + " with reason " + closeReason + " and exception " + th);
                }
                ((n7h) this.context).f0();
                if (closeReason == null) {
                    closeReason = new CloseReason(CloseReason.Codes.NORMAL, "");
                }
                runOrCancelPinger();
                if (closeReason.getCode() != CloseReason.Codes.CLOSED_ABNORMALLY.getCode()) {
                    yiv outgoing = this.raw.getOutgoing();
                    Frame.Close close = new Frame.Close(closeReason);
                    c04931.L$0 = th;
                    c04931.L$1 = closeReason;
                    c04931.label = 1;
                    if (outgoing.send(close, c04931) == vo6Var) {
                        return vo6Var;
                    }
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                closeReason = (CloseReason) c04931.L$1;
                th = (Throwable) c04931.L$0;
                hzg.W(obj);
            }
            ((ge5) this.closeReasonRef).S(closeReason);
            if (th != null) {
                this.outgoingToBeProcessed.close(th);
                this.filtered.close(th);
            }
            return Unit.a;
        } catch (Throwable th2) {
            ((ge5) this.closeReasonRef).S(closeReason);
            if (th != null) {
                this.outgoingToBeProcessed.close(th);
                this.filtered.close(th);
            }
            throw th2;
        }
    }

    public static /* synthetic */ Object sendCloseSequence$default(DefaultWebSocketSessionImpl defaultWebSocketSessionImpl, CloseReason closeReason, Throwable th, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        return defaultWebSocketSessionImpl.sendCloseSequence(closeReason, th, continuation);
    }

    private final boolean tryClose() {
        return closed$FU.compareAndSet(this, 0, 1);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public Object flush(Continuation<? super Unit> continuation) {
        Object objFlush = this.raw.flush(continuation);
        return objFlush == vo6.COROUTINE_SUSPENDED ? objFlush : Unit.a;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public dt8 getCloseReason() {
        return this.closeReason;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession, io.ktor.websocket.WebSocketSession, defpackage.to6
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public List<WebSocketExtension<?>> getExtensions() {
        return this._extensions;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public d3s getIncoming() {
        return this.filtered;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public boolean getMasking() {
        return this.raw.getMasking();
    }

    @Override // io.ktor.websocket.WebSocketSession
    public long getMaxFrameSize() {
        return this.raw.getMaxFrameSize();
    }

    @Override // io.ktor.websocket.WebSocketSession
    public yiv getOutgoing() {
        return this.outgoingToBeProcessed;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public long getPingIntervalMillis() {
        return this.pingIntervalMillis;
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public long getTimeoutMillis() {
        return this.timeoutMillis;
    }

    public final Object goingAway(String str, Continuation<? super Unit> continuation) {
        Object objSendCloseSequence$default = sendCloseSequence$default(this, new CloseReason(CloseReason.Codes.GOING_AWAY, str), null, continuation, 2, null);
        return objSendCloseSequence$default == vo6.COROUTINE_SUSPENDED ? objSendCloseSequence$default : Unit.a;
    }

    @Override // io.ktor.websocket.WebSocketSession
    public Object send(Frame frame, Continuation<? super Unit> continuation) {
        return DefaultWebSocketSession.DefaultImpls.send(this, frame, continuation);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMasking(boolean z) {
        this.raw.setMasking(z);
    }

    @Override // io.ktor.websocket.WebSocketSession
    public void setMaxFrameSize(long j) {
        this.raw.setMaxFrameSize(j);
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void setPingIntervalMillis(long j) {
        this.pingIntervalMillis = j;
        runOrCancelPinger();
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void setTimeoutMillis(long j) {
        this.timeoutMillis = j;
        runOrCancelPinger();
    }

    @Override // io.ktor.websocket.DefaultWebSocketSession
    public void start(List<? extends WebSocketExtension<?>> negotiatedExtensions) {
        negotiatedExtensions.getClass();
        if (!started$FU.compareAndSet(this, 0, 1)) {
            ea20.h("WebSocket session ", this, " is already started.");
            return;
        }
        Logger logger = DefaultWebSocketSessionKt.getLOGGER();
        if (LoggerJvmKt.isTraceEnabled(logger)) {
            logger.trace("Starting default WebSocketSession(" + this + ") with negotiated extensions: " + CollectionsKt.b0(negotiatedExtensions, null, null, null, null, 63));
        }
        this._extensions.addAll(negotiatedExtensions);
        runOrCancelPinger();
        runIncomingProcessor(PingPongKt.ponger(this, getOutgoing()));
        runOutgoingProcessor();
    }

    @Override // io.ktor.websocket.WebSocketSession
    @v39
    public void terminate() {
        ((u7h) this.context).a(null);
        al6.Z(this.raw, null);
    }
}
