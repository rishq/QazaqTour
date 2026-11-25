package io.ktor.websocket;

import defpackage.ch4;
import defpackage.cn3;
import defpackage.ct10;
import defpackage.egn;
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
import defpackage.sm3;
import defpackage.to6;
import defpackage.u7h;
import defpackage.ut3;
import defpackage.vo6;
import defpackage.yiv;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.f;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a[\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00070\u00012\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\"\u0010\u0010\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000bH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\"\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, d2 = {"Lto6;", "Lyiv;", "Lio/ktor/websocket/Frame$Pong;", "outgoing", "Lio/ktor/websocket/Frame$Ping;", "ponger", "(Lto6;Lyiv;)Lyiv;", "Lio/ktor/websocket/Frame;", "", "periodMillis", "timeoutMillis", "Lkotlin/Function2;", "Lio/ktor/websocket/CloseReason;", "Lkotlin/coroutines/Continuation;", "", "", "onTimeout", "pinger", "(Lto6;Lyiv;JJLkotlin/jvm/functions/Function2;)Lyiv;", "Loo6;", "PongerCoroutineName", "Loo6;", "PingerCoroutineName", "ktor-websockets"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class PingPongKt {
    private static final oo6 PongerCoroutineName = new oo6("ws-ponger");
    private static final oo6 PingerCoroutineName = new oo6("ws-pinger");

    /* JADX INFO: renamed from: io.ktor.websocket.PingPongKt$pinger$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.websocket.PingPongKt$pinger$1", f = "PingPong.kt", l = {66, 75, 97}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        final /* synthetic */ ch4 $channel;
        final /* synthetic */ Function2<CloseReason, Continuation<? super Unit>, Object> $onTimeout;
        final /* synthetic */ yiv $outgoing;
        final /* synthetic */ long $periodMillis;
        final /* synthetic */ long $timeoutMillis;
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: io.ktor.websocket.PingPongKt$pinger$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
        @pf8(c = "io.ktor.websocket.PingPongKt$pinger$1$1", f = "PingPong.kt", l = {68}, m = "invokeSuspend")
        public static final class C00531 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
            final /* synthetic */ ch4 $channel;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00531(ch4 ch4Var, Continuation<? super C00531> continuation) {
                super(2, continuation);
                this.$channel = ch4Var;
            }

            @Override // defpackage.x23
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00531(this.$channel, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
                return ((C00531) create(to6Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // defpackage.x23
            public final Object invokeSuspend(Object obj) {
                ch4 ch4Var;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0 && i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                do {
                    ch4Var = this.$channel;
                    this.label = 1;
                } while (ch4Var.receive(this) != vo6Var);
                return vo6Var;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(long j, long j2, Function2<? super CloseReason, ? super Continuation<? super Unit>, ? extends Object> function2, ch4 ch4Var, yiv yivVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$periodMillis = j;
            this.$timeoutMillis = j2;
            this.$onTimeout = function2;
            this.$channel = ch4Var;
            this.$outgoing = yivVar;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$periodMillis, this.$timeoutMillis, this.$onTimeout, this.$channel, this.$outgoing, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0082  */
        /* JADX WARN: Code duplicated, block: B:21:0x0083  */
        /* JADX WARN: Code duplicated, block: B:24:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:25:0x00b9 A[Catch: ClosedByteChannelException | CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e0, ClosedByteChannelException | CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e0, ClosedByteChannelException | CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e0, ClosedByteChannelException | CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e0, PHI: r1 r6 r13
  0x00b9: PHI (r1v7 byte[]) = (r1v5 byte[]), (r1v13 byte[]) binds: [B:23:0x00b6, B:12:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x00b9: PHI (r6v12 cxr) = (r6v8 cxr), (r6v16 cxr) binds: [B:23:0x00b6, B:12:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x00b9: PHI (r13v7 java.lang.Object) = (r13v5 java.lang.Object), (r13v0 java.lang.Object) binds: [B:23:0x00b6, B:12:0x0023] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {ClosedByteChannelException | CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e0, blocks: (B:7:0x0010, B:12:0x0023, B:12:0x0023, B:12:0x0023, B:12:0x0023, B:25:0x00b9, B:25:0x00b9, B:25:0x00b9, B:25:0x00b9, B:27:0x00bd, B:27:0x00bd, B:27:0x00bd, B:27:0x00bd, B:18:0x006d, B:18:0x006d, B:18:0x006d, B:18:0x006d, B:22:0x0084, B:22:0x0084, B:22:0x0084, B:22:0x0084, B:15:0x0030, B:15:0x0030, B:15:0x0030, B:15:0x0030), top: B:34:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:27:0x00bd A[Catch: ClosedByteChannelException | CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e0, ClosedByteChannelException | CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e0, ClosedByteChannelException | CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e0, ClosedByteChannelException | CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e0, TRY_LEAVE, TryCatch #0 {ClosedByteChannelException | CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e0, blocks: (B:7:0x0010, B:12:0x0023, B:12:0x0023, B:12:0x0023, B:12:0x0023, B:25:0x00b9, B:25:0x00b9, B:25:0x00b9, B:25:0x00b9, B:27:0x00bd, B:27:0x00bd, B:27:0x00bd, B:27:0x00bd, B:18:0x006d, B:18:0x006d, B:18:0x006d, B:18:0x006d, B:22:0x0084, B:22:0x0084, B:22:0x0084, B:22:0x0084, B:15:0x0030, B:15:0x0030, B:15:0x0030, B:15:0x0030), top: B:34:0x0008 }] */
        /* JADX WARN: Code duplicated, block: B:30:0x00de  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00b6 -> B:25:0x00b9). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.x23
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instruction units count: 227
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.PingPongKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.websocket.PingPongKt$ponger$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.websocket.PingPongKt$ponger$1", f = "PingPong.kt", l = {119, ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER}, m = "invokeSuspend")
    public static final class C04941 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
        final /* synthetic */ ch4 $channel;
        final /* synthetic */ yiv $outgoing;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04941(ch4 ch4Var, yiv yivVar, Continuation<? super C04941> continuation) {
            super(2, continuation);
            this.$channel = ch4Var;
            this.$outgoing = yivVar;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C04941(this.$channel, this.$outgoing, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
            return ((C04941) create(to6Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x004f  */
        /* JADX WARN: Code duplicated, block: B:22:0x0050  */
        /* JADX WARN: Code duplicated, block: B:25:0x005b A[Catch: all -> 0x001e, TryCatch #2 {all -> 0x001e, blocks: (B:7:0x0019, B:19:0x0041, B:23:0x0053, B:25:0x005b, B:28:0x0082, B:14:0x0032, B:18:0x003d), top: B:40:0x0007, outer: #1 }] */
        /* JADX WARN: Code duplicated, block: B:28:0x0082 A[Catch: all -> 0x001e, TRY_LEAVE, TryCatch #2 {all -> 0x001e, blocks: (B:7:0x0019, B:19:0x0041, B:23:0x0053, B:25:0x005b, B:28:0x0082, B:14:0x0032, B:18:0x003d), top: B:40:0x0007, outer: #1 }] */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
        
            if (r6.send(r7, r10) == r0) goto L27;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x007f -> B:8:0x001c). Please report as a decompilation issue!!! */
        @Override // defpackage.x23
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
                int r1 = r10.label
                r2 = 1
                r3 = 0
                r4 = 2
                if (r1 == 0) goto L36
                if (r1 == r2) goto L26
                if (r1 != r4) goto L20
                java.lang.Object r1 = r10.L$2
                lm3 r1 = (defpackage.lm3) r1
                java.lang.Object r5 = r10.L$1
                d3s r5 = (defpackage.d3s) r5
                java.lang.Object r6 = r10.L$0
                yiv r6 = (defpackage.yiv) r6
                defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L1e
            L1c:
                r11 = r6
                goto L41
            L1e:
                r10 = move-exception
                goto L88
            L20:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.k530.f(r10)
                return r3
            L26:
                java.lang.Object r1 = r10.L$2
                lm3 r1 = (defpackage.lm3) r1
                java.lang.Object r5 = r10.L$1
                d3s r5 = (defpackage.d3s) r5
                java.lang.Object r6 = r10.L$0
                yiv r6 = (defpackage.yiv) r6
                defpackage.hzg.W(r11)     // Catch: java.lang.Throwable -> L1e
                goto L53
            L36:
                defpackage.hzg.W(r11)
                ch4 r5 = r10.$channel     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8e
                yiv r11 = r10.$outgoing     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8e
                lm3 r1 = r5.iterator()     // Catch: java.lang.Throwable -> L1e
            L41:
                r10.L$0 = r11     // Catch: java.lang.Throwable -> L1e
                r10.L$1 = r5     // Catch: java.lang.Throwable -> L1e
                r10.L$2 = r1     // Catch: java.lang.Throwable -> L1e
                r10.label = r2     // Catch: java.lang.Throwable -> L1e
                java.lang.Object r6 = r1.a(r10)     // Catch: java.lang.Throwable -> L1e
                if (r6 != r0) goto L50
                goto L81
            L50:
                r9 = r6
                r6 = r11
                r11 = r9
            L53:
                java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1e
                boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1e
                if (r11 == 0) goto L82
                java.lang.Object r11 = r1.c()     // Catch: java.lang.Throwable -> L1e
                io.ktor.websocket.Frame$Ping r11 = (io.ktor.websocket.Frame.Ping) r11     // Catch: java.lang.Throwable -> L1e
                org.slf4j.Logger r7 = io.ktor.websocket.DefaultWebSocketSessionKt.getLOGGER()     // Catch: java.lang.Throwable -> L1e
                java.lang.String r8 = "Received ping message, sending pong message"
                r7.trace(r8)     // Catch: java.lang.Throwable -> L1e
                io.ktor.websocket.Frame$Pong r7 = new io.ktor.websocket.Frame$Pong     // Catch: java.lang.Throwable -> L1e
                byte[] r11 = r11.getData()     // Catch: java.lang.Throwable -> L1e
                r7.<init>(r11, r3, r4, r3)     // Catch: java.lang.Throwable -> L1e
                r10.L$0 = r6     // Catch: java.lang.Throwable -> L1e
                r10.L$1 = r5     // Catch: java.lang.Throwable -> L1e
                r10.L$2 = r1     // Catch: java.lang.Throwable -> L1e
                r10.label = r4     // Catch: java.lang.Throwable -> L1e
                java.lang.Object r11 = r6.send(r7, r10)     // Catch: java.lang.Throwable -> L1e
                if (r11 != r0) goto L1c
            L81:
                return r0
            L82:
                kotlin.Unit r10 = kotlin.Unit.a     // Catch: java.lang.Throwable -> L1e
                r5.a(r3)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8e
                goto L8e
            L88:
                throw r10     // Catch: java.lang.Throwable -> L89
            L89:
                r11 = move-exception
                defpackage.jq6.p(r5, r10)     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8e
                throw r11     // Catch: kotlinx.coroutines.channels.ClosedSendChannelException -> L8e
            L8e:
                kotlin.Unit r10 = kotlin.Unit.a
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.PingPongKt.C04941.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final yiv pinger(to6 to6Var, yiv yivVar, long j, long j2, Function2<? super CloseReason, ? super Continuation<? super Unit>, ? extends Object> function2) {
        to6Var.getClass();
        yivVar.getClass();
        function2.getClass();
        n7h n7hVarH = cn3.h();
        sm3 sm3VarI = ut3.I(Integer.MAX_VALUE, null, null, 6);
        ln1.f0(to6Var, f.d(n7hVarH, PingerCoroutineName), null, new AnonymousClass1(j, j2, function2, sm3VarI, yivVar, null), 2);
        CoroutineContext.Element element = to6Var.getCoroutineContext().get(hct.j);
        element.getClass();
        ((m7h) element).m(new egn((Object) n7hVarH, (byte) 21));
        return sm3VarI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit pinger$lambda$0(le5 le5Var, Throwable th) {
        ((u7h) le5Var).a(null);
        return Unit.a;
    }

    public static final yiv ponger(to6 to6Var, yiv yivVar) {
        to6Var.getClass();
        yivVar.getClass();
        sm3 sm3VarI = ut3.I(5, null, null, 6);
        ln1.f0(to6Var, PongerCoroutineName, null, new C04941(sm3VarI, yivVar, null), 2);
        return sm3VarI;
    }
}
