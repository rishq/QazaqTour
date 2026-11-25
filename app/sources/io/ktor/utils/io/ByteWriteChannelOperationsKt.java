package io.ktor.utils.io;

import ch.qos.logback.classic.Level;
import com.appsflyer.AppsFlyerProperties;
import defpackage.ahw;
import defpackage.al6;
import defpackage.c2s;
import defpackage.ect;
import defpackage.em3;
import defpackage.fbu;
import defpackage.gct;
import defpackage.hzg;
import defpackage.ir3;
import defpackage.izg;
import defpackage.jzg;
import defpackage.k530;
import defpackage.ln1;
import defpackage.nzr;
import defpackage.obv;
import defpackage.ozg;
import defpackage.p45;
import defpackage.pf8;
import defpackage.qk;
import defpackage.ssw;
import defpackage.to6;
import defpackage.v4e;
import defpackage.vaz;
import defpackage.vo6;
import defpackage.waj;
import defpackage.x23;
import defpackage.y1x;
import defpackage.y3e;
import defpackage.yk6;
import defpackage.zgw;
import io.ktor.utils.io.core.BytePacketBuilderKt;
import io.ktor.utils.io.core.ByteReadPacketKt;
import io.ktor.utils.io.core.StringsKt;
import java.nio.charset.Charset;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000Ñ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\n\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0007*\u0001W\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\u0007\u0010\b\u001a\u001c\u0010\n\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\tH\u0086@¢\u0006\u0004\b\n\u0010\u000b\u001a\u001c\u0010\r\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\fH\u0086@¢\u0006\u0004\b\r\u0010\u000e\u001a\u001c\u0010\u0010\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001c\u0010\u0013\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001c\u0010\u0017\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001c\u0010\u001b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001c\u0010\u001e\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u001dH\u0086@¢\u0006\u0004\b\u001e\u0010\u001f\u001a0\u0010\"\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00152\b\b\u0002\u0010 \u001a\u00020\t2\b\b\u0002\u0010!\u001a\u00020\tH\u0086@¢\u0006\u0004\b\"\u0010#\u001a\u001c\u0010%\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u001a\u001a\u00020$H\u0086@¢\u0006\u0004\b%\u0010&\u001a\u001c\u0010'\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u001dH\u0086@¢\u0006\u0004\b'\u0010\u001f\u001a\u001c\u0010*\u001a\u00020\u0003*\u00020\u00002\u0006\u0010)\u001a\u00020(H\u0086@¢\u0006\u0004\b*\u0010+\u001a\u001c\u0010*\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b*\u0010\u001c\u001a\u001b\u0010.\u001a\u00020\u0003*\u00020\u00002\b\u0010-\u001a\u0004\u0018\u00010,¢\u0006\u0004\b.\u0010/\u001a\u0014\u00101\u001a\u00020\u0003*\u000200H\u0086@¢\u0006\u0004\b1\u00102\u001a\u0015\u00105\u001a\u000603j\u0002`4*\u000200¢\u0006\u0004\b5\u00106\u001a\u001f\u00109\u001a\u00020\u0003*\u0002002\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000307¢\u0006\u0004\b9\u0010:\u001a\u0011\u0010;\u001a\u00020\u0003*\u000200¢\u0006\u0004\b;\u0010<\u001aN\u0010H\u001a\u00020G*\u00020=2\b\b\u0002\u0010?\u001a\u00020>2\b\b\u0002\u0010A\u001a\u00020@2'\u00108\u001a#\b\u0001\u0012\u0004\u0012\u00020C\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030D\u0012\u0006\u0012\u0004\u0018\u00010E0B¢\u0006\u0002\bF¢\u0006\u0004\bH\u0010I\u001aL\u0010H\u001a\u00020G*\u00020=2\b\b\u0002\u0010?\u001a\u00020>2\u0006\u0010K\u001a\u00020J2'\u00108\u001a#\b\u0001\u0012\u0004\u0012\u00020C\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030D\u0012\u0006\u0012\u0004\u0018\u00010E0B¢\u0006\u0002\bF¢\u0006\u0004\bH\u0010L\u001a>\u0010O\u001a\u00020\t*\u00020\u00002\b\b\u0002\u0010M\u001a\u00020\t2\u001e\u00108\u001a\u001a\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0NH\u0086@¢\u0006\u0004\bO\u0010P\u001a\u0014\u0010Q\u001a\u00020\u0003*\u00020\u0000H\u0086@¢\u0006\u0004\bQ\u0010R\u001a/\u0010U\u001a\u00020\u0003\"\u0004\b\u0000\u0010S*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000D\u0012\u0006\u0012\u0004\u0018\u00010E0TH\u0000¢\u0006\u0004\bU\u0010V\"\u0014\u0010X\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010Y\"\u0015\u0010Z\u001a\u00020@*\u0002008F¢\u0006\u0006\u001a\u0004\bZ\u0010[\"\u0015\u0010\\\u001a\u00020@*\u0002008F¢\u0006\u0006\u001a\u0004\b\\\u0010[¨\u0006]"}, d2 = {"Lio/ktor/utils/io/ByteWriteChannel;", "", "value", "", "writeByte", "(Lio/ktor/utils/io/ByteWriteChannel;BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "writeShort", "(Lio/ktor/utils/io/ByteWriteChannel;SLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "writeInt", "(Lio/ktor/utils/io/ByteWriteChannel;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "writeFloat", "(Lio/ktor/utils/io/ByteWriteChannel;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "writeDouble", "(Lio/ktor/utils/io/ByteWriteChannel;DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "writeLong", "(Lio/ktor/utils/io/ByteWriteChannel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "array", "writeByteArray", "(Lio/ktor/utils/io/ByteWriteChannel;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lssw;", "source", "writeSource", "(Lio/ktor/utils/io/ByteWriteChannel;Lssw;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "writeString", "(Lio/ktor/utils/io/ByteWriteChannel;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startIndex", "endIndex", "writeFully", "(Lio/ktor/utils/io/ByteWriteChannel;[BIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lnzr;", "writeBuffer", "(Lio/ktor/utils/io/ByteWriteChannel;Lnzr;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "writeStringUtf8", "Lem3;", "copy", "writePacket", "(Lio/ktor/utils/io/ByteWriteChannel;Lem3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "cause", "close", "(Lio/ktor/utils/io/ByteWriteChannel;Ljava/lang/Throwable;)V", "Lio/ktor/utils/io/ChannelJob;", "join", "(Lio/ktor/utils/io/ChannelJob;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/concurrent/CancellationException;", "Lio/ktor/utils/io/CancellationException;", "getCancellationException", "(Lio/ktor/utils/io/ChannelJob;)Ljava/util/concurrent/CancellationException;", "Lkotlin/Function0;", "block", "invokeOnCompletion", "(Lio/ktor/utils/io/ChannelJob;Lkotlin/jvm/functions/Function0;)V", "cancel", "(Lio/ktor/utils/io/ChannelJob;)V", "Lto6;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "", "autoFlush", "Lkotlin/Function2;", "Lio/ktor/utils/io/WriterScope;", "Lkotlin/coroutines/Continuation;", "", "Lr5c;", "Lio/ktor/utils/io/WriterJob;", "writer", "(Lto6;Lkotlin/coroutines/CoroutineContext;ZLkotlin/jvm/functions/Function2;)Lio/ktor/utils/io/WriterJob;", "Lio/ktor/utils/io/ByteChannel;", AppsFlyerProperties.CHANNEL, "(Lto6;Lkotlin/coroutines/CoroutineContext;Lio/ktor/utils/io/ByteChannel;Lkotlin/jvm/functions/Function2;)Lio/ktor/utils/io/WriterJob;", "desiredSpace", "Lkotlin/Function3;", "write", "(Lio/ktor/utils/io/ByteWriteChannel;ILy3e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitFreeSpace", "(Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R", "Lkotlin/Function1;", "fireAndForget", "(Lkotlin/jvm/functions/Function1;)V", "io/ktor/utils/io/ByteWriteChannelOperationsKt$NO_CALLBACK$1", "NO_CALLBACK", "Lio/ktor/utils/io/ByteWriteChannelOperationsKt$NO_CALLBACK$1;", "isCompleted", "(Lio/ktor/utils/io/ChannelJob;)Z", "isCancelled", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteWriteChannelOperationsKt {
    private static final ByteWriteChannelOperationsKt$NO_CALLBACK$1 NO_CALLBACK = new Continuation<Object>() { // from class: io.ktor.utils.io.ByteWriteChannelOperationsKt$NO_CALLBACK$1
        private final CoroutineContext context = h.b;

        @Override // kotlin.coroutines.Continuation
        public CoroutineContext getContext() {
            return this.context;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object result) {
        }
    };

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteWriteChannelOperationsKt$close$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass1 extends v4e implements Function1<Continuation<? super Unit>, Object> {
        public AnonymousClass1(Object obj) {
            super(1, obj, ByteWriteChannel.class, "flushAndClose", "flushAndClose(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((ByteWriteChannel) this.receiver).flushAndClose(continuation);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteWriteChannelOperationsKt$write$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteWriteChannelOperationsKt", f = "ByteWriteChannelOperations.kt", l = {218}, m = "write")
    public static final class C04851 extends yk6 {
        int I$0;
        int label;
        /* synthetic */ Object result;

        public C04851(Continuation<? super C04851> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteWriteChannelOperationsKt.write(null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteWriteChannelOperationsKt$writePacket$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteWriteChannelOperationsKt", f = "ByteWriteChannelOperations.kt", l = {114}, m = "writePacket")
    public static final class AnonymousClass2 extends yk6 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteWriteChannelOperationsKt.writePacket((ByteWriteChannel) null, (ssw) null, this);
        }
    }

    public static final Object awaitFreeSpace(ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation) {
        Object objFlush = byteWriteChannel.flush(continuation);
        return objFlush == vo6.COROUTINE_SUSPENDED ? objFlush : Unit.a;
    }

    public static final void cancel(ChannelJob channelJob) {
        channelJob.getClass();
        channelJob.getJob().a(null);
    }

    public static final void close(ByteWriteChannel byteWriteChannel, Throwable th) {
        byteWriteChannel.getClass();
        if (th == null) {
            fireAndForget(new AnonymousClass1(byteWriteChannel));
        } else {
            byteWriteChannel.cancel(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <R> void fireAndForget(Function1<? super Continuation<? super R>, ? extends Object> function1) {
        Continuation<Unit> izgVar;
        function1.getClass();
        ByteWriteChannelOperationsKt$NO_CALLBACK$1 byteWriteChannelOperationsKt$NO_CALLBACK$1 = NO_CALLBACK;
        try {
            byteWriteChannelOperationsKt$NO_CALLBACK$1.getClass();
            if (function1 instanceof x23) {
                izgVar = ((x23) function1).create(byteWriteChannelOperationsKt$NO_CALLBACK$1);
            } else {
                CoroutineContext context = byteWriteChannelOperationsKt$NO_CALLBACK$1.getContext();
                izgVar = context == h.b ? new izg(byteWriteChannelOperationsKt$NO_CALLBACK$1, function1) : new jzg(byteWriteChannelOperationsKt$NO_CALLBACK$1, context, function1);
            }
            Continuation continuationB = ozg.b(izgVar);
            ect ectVar = gct.c;
            al6.O0(Unit.a, continuationB);
        } catch (Throwable th) {
            p45.D(th, byteWriteChannelOperationsKt$NO_CALLBACK$1);
            throw null;
        }
    }

    public static final CancellationException getCancellationException(ChannelJob channelJob) {
        channelJob.getClass();
        return channelJob.getJob().f();
    }

    public static final void invokeOnCompletion(ChannelJob channelJob, Function0<Unit> function0) {
        channelJob.getClass();
        function0.getClass();
        channelJob.getJob().m(new qk(function0, (byte) 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeOnCompletion$lambda$0(Function0 function0, Throwable th) {
        function0.invoke();
        return Unit.a;
    }

    public static final boolean isCancelled(ChannelJob channelJob) {
        channelJob.getClass();
        return channelJob.getJob().isCancelled();
    }

    public static final boolean isCompleted(ChannelJob channelJob) {
        channelJob.getClass();
        return channelJob.getJob().isCompleted();
    }

    public static final Object join(ChannelJob channelJob, Continuation<? super Unit> continuation) {
        Object objW = channelJob.getJob().w(continuation);
        return objW == vo6.COROUTINE_SUSPENDED ? objW : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object write(ByteWriteChannel byteWriteChannel, int i, y3e y3eVar, Continuation<? super Integer> continuation) {
        C04851 c04851;
        int i2;
        if (continuation instanceof C04851) {
            c04851 = (C04851) continuation;
            int i3 = c04851.label;
            if ((i3 & Level.ALL_INT) != 0) {
                c04851.label = i3 - Level.ALL_INT;
            } else {
                c04851 = new C04851(continuation);
            }
        } else {
            c04851 = new C04851(continuation);
        }
        Object obj = c04851.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = c04851.label;
        if (i4 == 0) {
            hzg.W(obj);
            int size = BytePacketBuilderKt.getSize(byteWriteChannel.getWriteBuffer());
            em3 buffer = byteWriteChannel.getWriteBuffer().getBuffer();
            obv obvVarF = buffer.f(i);
            byte[] bArr = obvVarF.a;
            int iIntValue = ((Number) y3eVar.invoke(bArr, new Integer(obvVarF.c), new Integer(bArr.length))).intValue();
            if (iIntValue == i) {
                obvVarF.c += iIntValue;
                buffer.d += (long) iIntValue;
            } else {
                if (iIntValue < 0 || iIntValue > obvVarF.a()) {
                    vaz.k(obvVarF.a(), fbu.o(iIntValue, "Invalid number of bytes written: ", ". Should be in 0.."));
                    return null;
                }
                if (iIntValue != 0) {
                    obvVarF.c += iIntValue;
                    buffer.d += (long) iIntValue;
                } else if (waj.U(obvVarF)) {
                    buffer.c();
                }
            }
            int size2 = BytePacketBuilderKt.getSize(byteWriteChannel.getWriteBuffer()) - size;
            c04851.I$0 = size2;
            c04851.label = 1;
            if (ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, c04851) == vo6Var) {
                return vo6Var;
            }
            i2 = size2;
        } else {
            if (i4 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = c04851.I$0;
            hzg.W(obj);
        }
        return new Integer(i2);
    }

    public static /* synthetic */ Object write$default(ByteWriteChannel byteWriteChannel, int i, y3e y3eVar, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        return write(byteWriteChannel, i, y3eVar, continuation);
    }

    public static final Object writeBuffer(ByteWriteChannel byteWriteChannel, nzr nzrVar, Continuation<? super Unit> continuation) {
        nzrVar.getClass();
        Object objWritePacket = writePacket(byteWriteChannel, new c2s(nzrVar), continuation);
        return objWritePacket == vo6.COROUTINE_SUSPENDED ? objWritePacket : Unit.a;
    }

    public static final Object writeByte(ByteWriteChannel byteWriteChannel, byte b, Continuation<? super Unit> continuation) {
        byteWriteChannel.getWriteBuffer().A0(b);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vo6.COROUTINE_SUSPENDED ? objFlushIfNeeded : Unit.a;
    }

    public static final Object writeByteArray(ByteWriteChannel byteWriteChannel, byte[] bArr, Continuation<? super Unit> continuation) {
        byteWriteChannel.getWriteBuffer().write(bArr, 0, bArr.length);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vo6.COROUTINE_SUSPENDED ? objFlushIfNeeded : Unit.a;
    }

    public static final Object writeDouble(ByteWriteChannel byteWriteChannel, double d, Continuation<? super Unit> continuation) {
        zgw writeBuffer = byteWriteChannel.getWriteBuffer();
        int i = ahw.a;
        writeBuffer.getClass();
        writeBuffer.writeLong(Double.doubleToLongBits(d));
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vo6.COROUTINE_SUSPENDED ? objFlushIfNeeded : Unit.a;
    }

    public static final Object writeFloat(ByteWriteChannel byteWriteChannel, float f, Continuation<? super Unit> continuation) {
        zgw writeBuffer = byteWriteChannel.getWriteBuffer();
        int i = ahw.a;
        writeBuffer.getClass();
        writeBuffer.writeInt(Float.floatToIntBits(f));
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vo6.COROUTINE_SUSPENDED ? objFlushIfNeeded : Unit.a;
    }

    public static final Object writeFully(ByteWriteChannel byteWriteChannel, byte[] bArr, int i, int i2, Continuation<? super Unit> continuation) {
        byteWriteChannel.getWriteBuffer().write(bArr, i, i2);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vo6.COROUTINE_SUSPENDED ? objFlushIfNeeded : Unit.a;
    }

    public static /* synthetic */ Object writeFully$default(ByteWriteChannel byteWriteChannel, byte[] bArr, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return writeFully(byteWriteChannel, bArr, i, i2, continuation);
    }

    public static final Object writeInt(ByteWriteChannel byteWriteChannel, int i, Continuation<? super Unit> continuation) {
        byteWriteChannel.getWriteBuffer().writeInt(i);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vo6.COROUTINE_SUSPENDED ? objFlushIfNeeded : Unit.a;
    }

    public static final Object writeLong(ByteWriteChannel byteWriteChannel, long j, Continuation<? super Unit> continuation) {
        byteWriteChannel.getWriteBuffer().writeLong(j);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vo6.COROUTINE_SUSPENDED ? objFlushIfNeeded : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object writePacket(ByteWriteChannel byteWriteChannel, ssw sswVar, Continuation<? super Unit> continuation) {
        AnonymousClass2 anonymousClass2;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            int i = anonymousClass2.label;
            if ((i & Level.ALL_INT) != 0) {
                anonymousClass2.label = i - Level.ALL_INT;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        } else {
            anonymousClass2 = new AnonymousClass2(continuation);
        }
        Object obj = anonymousClass2.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            hzg.W(obj);
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ssw sswVar2 = (ssw) anonymousClass2.L$1;
            ByteWriteChannel byteWriteChannel2 = (ByteWriteChannel) anonymousClass2.L$0;
            hzg.W(obj);
            sswVar = sswVar2;
            byteWriteChannel = byteWriteChannel2;
        }
        while (!sswVar.x0()) {
            byteWriteChannel.getWriteBuffer().A(sswVar, ByteReadPacketKt.getRemaining(sswVar));
            anonymousClass2.L$0 = byteWriteChannel;
            anonymousClass2.L$1 = sswVar;
            anonymousClass2.label = 1;
            if (ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, anonymousClass2) == vo6Var) {
                return vo6Var;
            }
        }
        return Unit.a;
    }

    public static final Object writeShort(ByteWriteChannel byteWriteChannel, short s, Continuation<? super Unit> continuation) {
        byteWriteChannel.getWriteBuffer().s0(s);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vo6.COROUTINE_SUSPENDED ? objFlushIfNeeded : Unit.a;
    }

    public static final Object writeSource(ByteWriteChannel byteWriteChannel, ssw sswVar, Continuation<? super Unit> continuation) {
        Object objWritePacket = writePacket(byteWriteChannel, sswVar, continuation);
        return objWritePacket == vo6.COROUTINE_SUSPENDED ? objWritePacket : Unit.a;
    }

    public static final Object writeString(ByteWriteChannel byteWriteChannel, String str, Continuation<? super Unit> continuation) {
        StringsKt.writeText$default(byteWriteChannel.getWriteBuffer(), str, 0, 0, (Charset) null, 14, (Object) null);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vo6.COROUTINE_SUSPENDED ? objFlushIfNeeded : Unit.a;
    }

    public static final Object writeStringUtf8(ByteWriteChannel byteWriteChannel, String str, Continuation<? super Unit> continuation) {
        StringsKt.writeText$default(byteWriteChannel.getWriteBuffer(), str, 0, 0, (Charset) null, 14, (Object) null);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vo6.COROUTINE_SUSPENDED ? objFlushIfNeeded : Unit.a;
    }

    public static final WriterJob writer(to6 to6Var, CoroutineContext coroutineContext, ByteChannel byteChannel, Function2<? super WriterScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        to6Var.getClass();
        coroutineContext.getClass();
        byteChannel.getClass();
        function2.getClass();
        y1x y1xVarF0 = ln1.f0(to6Var, coroutineContext, null, new ByteWriteChannelOperationsKt$writer$job$1(function2, byteChannel, null), 2);
        y1xVarF0.m(new ir3(byteChannel, (byte) 2));
        return new WriterJob(byteChannel, y1xVarF0);
    }

    public static /* synthetic */ WriterJob writer$default(to6 to6Var, CoroutineContext coroutineContext, boolean z, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = h.b;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return writer(to6Var, coroutineContext, z, (Function2<? super WriterScope, ? super Continuation<? super Unit>, ? extends Object>) function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit writer$lambda$2$lambda$1(ByteChannel byteChannel, Throwable th) {
        if (th != null && !byteChannel.isClosedForWrite()) {
            byteChannel.cancel(th);
        }
        return Unit.a;
    }

    public static /* synthetic */ WriterJob writer$default(to6 to6Var, CoroutineContext coroutineContext, ByteChannel byteChannel, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = h.b;
        }
        return writer(to6Var, coroutineContext, byteChannel, (Function2<? super WriterScope, ? super Continuation<? super Unit>, ? extends Object>) function2);
    }

    public static final WriterJob writer(to6 to6Var, CoroutineContext coroutineContext, boolean z, Function2<? super WriterScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        to6Var.getClass();
        coroutineContext.getClass();
        function2.getClass();
        return writer(to6Var, coroutineContext, new ByteChannel(false, 1, null), function2);
    }

    public static final Object writePacket(ByteWriteChannel byteWriteChannel, em3 em3Var, Continuation<? super Unit> continuation) {
        byteWriteChannel.getWriteBuffer().V(em3Var);
        Object objFlushIfNeeded = ByteWriteChannelKt.flushIfNeeded(byteWriteChannel, continuation);
        return objFlushIfNeeded == vo6.COROUTINE_SUSPENDED ? objFlushIfNeeded : Unit.a;
    }
}
