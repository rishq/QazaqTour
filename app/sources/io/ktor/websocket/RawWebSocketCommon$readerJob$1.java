package io.ktor.websocket;

import defpackage.lwx;
import defpackage.pf8;
import defpackage.to6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)V"}, k = 3, mv = {2, 1, 0})
@pf8(c = "io.ktor.websocket.RawWebSocketCommon$readerJob$1", f = "RawWebSocketCommon.kt", l = {98, 102, 105, 109}, m = "invokeSuspend")
public final class RawWebSocketCommon$readerJob$1 extends lwx implements Function2<to6, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ RawWebSocketCommon this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RawWebSocketCommon$readerJob$1(RawWebSocketCommon rawWebSocketCommon, Continuation<? super RawWebSocketCommon$readerJob$1> continuation) {
        super(2, continuation);
        this.this$0 = rawWebSocketCommon;
    }

    @Override // defpackage.x23
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RawWebSocketCommon$readerJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(to6 to6Var, Continuation<? super Unit> continuation) {
        return ((RawWebSocketCommon$readerJob$1) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0043 A[Catch: all -> 0x0032, CancellationException -> 0x0034, ProtocolViolationException -> 0x0036, FrameTooBigException -> 0x0039, EOFException | ClosedReceiveChannelException -> 0x0099, EOFException | ClosedReceiveChannelException -> 0x0099, TRY_ENTER, TryCatch #1 {EOFException | ClosedReceiveChannelException -> 0x0099, blocks: (B:18:0x002e, B:30:0x0043, B:30:0x0043, B:33:0x005f, B:33:0x005f, B:35:0x006b, B:35:0x006b, B:39:0x007d, B:39:0x007d, B:38:0x0075, B:38:0x0075, B:40:0x0080, B:40:0x0080, B:27:0x003c), top: B:63:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f A[Catch: all -> 0x0032, CancellationException -> 0x0034, ProtocolViolationException -> 0x0036, FrameTooBigException -> 0x0039, EOFException | ClosedReceiveChannelException -> 0x0099, EOFException | ClosedReceiveChannelException -> 0x0099, PHI: r10
  0x005f: PHI (r10v10 java.lang.Object) = (r10v15 java.lang.Object), (r10v0 java.lang.Object) binds: [B:31:0x005b, B:27:0x003c] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {EOFException | ClosedReceiveChannelException -> 0x0099, blocks: (B:18:0x002e, B:30:0x0043, B:30:0x0043, B:33:0x005f, B:33:0x005f, B:35:0x006b, B:35:0x006b, B:39:0x007d, B:39:0x007d, B:38:0x0075, B:38:0x0075, B:40:0x0080, B:40:0x0080, B:27:0x003c), top: B:63:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x006b A[Catch: all -> 0x0032, CancellationException -> 0x0034, ProtocolViolationException -> 0x0036, FrameTooBigException -> 0x0039, EOFException | ClosedReceiveChannelException -> 0x0099, EOFException | ClosedReceiveChannelException -> 0x0099, TryCatch #1 {EOFException | ClosedReceiveChannelException -> 0x0099, blocks: (B:18:0x002e, B:30:0x0043, B:30:0x0043, B:33:0x005f, B:33:0x005f, B:35:0x006b, B:35:0x006b, B:39:0x007d, B:39:0x007d, B:38:0x0075, B:38:0x0075, B:40:0x0080, B:40:0x0080, B:27:0x003c), top: B:63:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0073  */
    /* JADX WARN: Code duplicated, block: B:38:0x0075 A[Catch: all -> 0x0032, CancellationException -> 0x0034, ProtocolViolationException -> 0x0036, FrameTooBigException -> 0x0039, EOFException | ClosedReceiveChannelException -> 0x0099, EOFException | ClosedReceiveChannelException -> 0x0099, TryCatch #1 {EOFException | ClosedReceiveChannelException -> 0x0099, blocks: (B:18:0x002e, B:30:0x0043, B:30:0x0043, B:33:0x005f, B:33:0x005f, B:35:0x006b, B:35:0x006b, B:39:0x007d, B:39:0x007d, B:38:0x0075, B:38:0x0075, B:40:0x0080, B:40:0x0080, B:27:0x003c), top: B:63:0x0009 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x008c -> B:30:0x0043). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.x23
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.RawWebSocketCommon$readerJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
