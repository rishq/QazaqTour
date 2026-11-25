package io.ktor.utils.io;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.appsflyer.AppsFlyerProperties;
import com.mapbox.maps.MapboxMap;
import defpackage.bs3;
import defpackage.c8j;
import defpackage.d6e;
import defpackage.dls;
import defpackage.em3;
import defpackage.fbu;
import defpackage.hzg;
import defpackage.k530;
import defpackage.obv;
import defpackage.pf8;
import defpackage.vo6;
import defpackage.wg3;
import defpackage.x32;
import defpackage.yk6;
import io.ktor.utils.io.core.BytePacketBuilderExtensions_jvmKt;
import io.ktor.utils.io.core.ByteReadPacketExtensions_jvmKt;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.SelectableChannel;
import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001c\u0010\u0007\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a&\u0010\u0010\u001a\u00020\u000e*\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001c\u0010\u0014\u001a\u00020\u0013*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0014\u0010\b\u001a\u001c\u0010\u0014\u001a\u00020\u0013*\u00020\u00022\u0006\u0010\u0012\u001a\u00020\tH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001c\u0010\u0016\u001a\u00020\u0013*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0016\u0010\b\u001a%\u0010\u0007\u001a\u00020\u0006*\u00020\u00022\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00060\u0017¢\u0006\u0004\b\u0007\u0010\u0019\u001a4\u0010\u001c\u001a\u00020\u0013*\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\u00062\u0014\b\b\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00130\u0017H\u0086H¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Ljava/nio/ByteBuffer;", "content", "Lio/ktor/utils/io/ByteReadChannel;", "ByteReadChannel", "(Ljava/nio/ByteBuffer;)Lio/ktor/utils/io/ByteReadChannel;", "buffer", "", "readAvailable", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/nio/ByteBuffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbs3;", "ByteString", "(Ljava/nio/ByteBuffer;)Lbs3;", "Ljava/nio/channels/WritableByteChannel;", AppsFlyerProperties.CHANNEL, "", MapboxMap.QFE_LIMIT, "copyTo", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/nio/channels/WritableByteChannel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delimiter", "", "skipDelimiter", "(Lio/ktor/utils/io/ByteReadChannel;Lbs3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readFully", "Lkotlin/Function1;", "block", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/jvm/functions/Function1;)I", "min", "consumer", "read", "(Lio/ktor/utils/io/ByteReadChannel;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteReadChannelOperations_jvmKt {

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperations_jvmKt$copyTo$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", f = "ByteReadChannelOperations.jvm.kt", l = {205, 209}, m = "copyTo")
    public static final class AnonymousClass1 extends yk6 {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperations_jvmKt.copyTo(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperations_jvmKt$read$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = SyslogConstants.LOG_LOCAL6)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", f = "ByteReadChannelOperations.jvm.kt", l = {192, 196}, m = "read")
    public static final class C04821 extends yk6 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04821(Continuation<? super C04821> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperations_jvmKt.read(null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperations_jvmKt$readAvailable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", f = "ByteReadChannelOperations.jvm.kt", l = {40}, m = "readAvailable")
    public static final class C04831 extends yk6 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04831(Continuation<? super C04831> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperations_jvmKt.readAvailable(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperations_jvmKt$readFully$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", f = "ByteReadChannelOperations.jvm.kt", l = {125}, m = "readFully")
    public static final class C04841 extends yk6 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04841(Continuation<? super C04841> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperations_jvmKt.readFully(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperations_jvmKt$skipDelimiter$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperations_jvmKt", f = "ByteReadChannelOperations.jvm.kt", l = {114}, m = "skipDelimiter")
    public static final class AnonymousClass2 extends yk6 {
        int I$0;
        int I$1;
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
            return ByteReadChannelOperations_jvmKt.skipDelimiter((ByteReadChannel) null, (bs3) null, this);
        }
    }

    public static final ByteReadChannel ByteReadChannel(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        em3 em3Var = new em3();
        BytePacketBuilderExtensions_jvmKt.writeFully(em3Var, byteBuffer);
        return ByteChannelCtorKt.ByteReadChannel(em3Var);
    }

    public static final bs3 ByteString(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        byte[] bArr = new byte[iRemaining];
        byteBuffer.mark();
        byteBuffer.get(bArr);
        byteBuffer.reset();
        return new bs3(bArr, 0, iRemaining);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:52:0x010c  */
    /* JADX WARN: Code duplicated, block: B:54:0x0114  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00ed -> B:46:0x00f3). Please report as a decompilation issue!!! */
    public static final Object copyTo(ByteReadChannel byteReadChannel, WritableByteChannel writableByteChannel, long j, Continuation<? super Long> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        dls dlsVar;
        Function1 x32Var;
        long j2;
        Throwable closedCause;
        ByteReadChannel byteReadChannel2;
        ByteReadChannel byteReadChannel3;
        Function1 function1;
        long j3;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Level.ALL_INT) != 0) {
                anonymousClass1.label = i - Level.ALL_INT;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass2.label;
        if (i2 != 0) {
            if (i2 == 1) {
                int i3 = anonymousClass2.I$0;
                j2 = anonymousClass2.J$0;
                ByteReadChannel byteReadChannel4 = (ByteReadChannel) anonymousClass2.L$3;
                Function1 function2 = (Function1) anonymousClass2.L$2;
                dls dlsVar2 = (dls) anonymousClass2.L$1;
                ByteReadChannel byteReadChannel5 = (ByteReadChannel) anonymousClass2.L$0;
                hzg.W(obj);
                if (!((Boolean) obj).booleanValue()) {
                    StringBuilder sbO = fbu.o(i3, "Not enough bytes available: required ", " but ");
                    sbO.append(ByteReadChannelOperationsKt.getAvailableForRead(byteReadChannel4));
                    sbO.append(" available");
                    throw new EOFException(sbO.toString());
                }
                ByteReadPacketExtensions_jvmKt.read(byteReadChannel4.getReadBuffer(), function2);
                x32Var = function2;
                dlsVar = dlsVar2;
                byteReadChannel = byteReadChannel5;
            } else {
                if (i2 != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                j3 = anonymousClass2.J$0;
                byteReadChannel3 = (ByteReadChannel) anonymousClass2.L$3;
                function1 = (Function1) anonymousClass2.L$2;
                dlsVar = (dls) anonymousClass2.L$1;
                byteReadChannel2 = (ByteReadChannel) anonymousClass2.L$0;
                hzg.W(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                ByteReadPacketExtensions_jvmKt.read(byteReadChannel3.getReadBuffer(), function1);
            }
            x32Var = function1;
            j2 = j3;
            byteReadChannel = byteReadChannel2;
        } else {
            hzg.W(obj);
            if (j < 0) {
                wg3.l(d6e.i(j, "Limit shouldn't be negative: "));
                return null;
            }
            if ((writableByteChannel instanceof SelectableChannel) && !((SelectableChannel) writableByteChannel).isBlocking()) {
                k530.l("Non-blocking channels are not supported");
                return null;
            }
            if (byteReadChannel.isClosedForRead()) {
                Throwable closedCause2 = byteReadChannel.getClosedCause();
                if (closedCause2 == null) {
                    return new Long(0L);
                }
                throw closedCause2;
            }
            dlsVar = new dls();
            j2 = j;
            x32Var = new x32(j2, (Object) dlsVar, (Object) writableByteChannel, (byte) 3);
        }
        if (dlsVar.b < j2 || byteReadChannel.isClosedForRead()) {
            closedCause = byteReadChannel.getClosedCause();
            if (closedCause == null) {
                return new Long(dlsVar.b);
            }
            throw closedCause;
        }
        anonymousClass2.L$0 = byteReadChannel;
        anonymousClass2.L$1 = dlsVar;
        anonymousClass2.L$2 = x32Var;
        anonymousClass2.L$3 = byteReadChannel;
        anonymousClass2.J$0 = j2;
        anonymousClass2.label = 2;
        Object objAwaitContent$default = ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, anonymousClass2, 1, null);
        if (objAwaitContent$default == vo6Var) {
            return vo6Var;
        }
        byteReadChannel2 = byteReadChannel;
        long j4 = j2;
        byteReadChannel3 = byteReadChannel2;
        function1 = x32Var;
        obj = objAwaitContent$default;
        j3 = j4;
        if (((Boolean) obj).booleanValue()) {
            ByteReadPacketExtensions_jvmKt.read(byteReadChannel3.getReadBuffer(), function1);
        }
        x32Var = function1;
        j2 = j3;
        byteReadChannel = byteReadChannel2;
        if (dlsVar.b < j2) {
        }
        closedCause = byteReadChannel.getClosedCause();
        if (closedCause == null) {
            return new Long(dlsVar.b);
        }
        throw closedCause;
    }

    public static /* synthetic */ Object copyTo$default(ByteReadChannel byteReadChannel, WritableByteChannel writableByteChannel, long j, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            j = Long.MAX_VALUE;
        }
        return copyTo(byteReadChannel, writableByteChannel, j, continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit copyTo$lambda$3(long j, dls dlsVar, WritableByteChannel writableByteChannel, ByteBuffer byteBuffer) throws IOException {
        byteBuffer.getClass();
        long j2 = j - dlsVar.b;
        if (j2 < byteBuffer.remaining()) {
            int iLimit = byteBuffer.limit();
            byteBuffer.limit(byteBuffer.position() + ((int) j2));
            while (byteBuffer.hasRemaining()) {
                writableByteChannel.write(byteBuffer);
            }
            byteBuffer.limit(iLimit);
            dlsVar.b += j2;
        } else {
            long jWrite = 0;
            while (byteBuffer.hasRemaining()) {
                jWrite += (long) writableByteChannel.write(byteBuffer);
            }
            dlsVar.b += jWrite;
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005c, code lost:
    
        if (r9 == r1) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0098, code lost:
    
        if (r9 == r1) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object read(io.ktor.utils.io.ByteReadChannel r6, int r7, kotlin.jvm.functions.Function1<? super java.nio.ByteBuffer, kotlin.Unit> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws java.io.EOFException {
        /*
            boolean r0 = r9 instanceof io.ktor.utils.io.ByteReadChannelOperations_jvmKt.C04821
            if (r0 == 0) goto L13
            r0 = r9
            io.ktor.utils.io.ByteReadChannelOperations_jvmKt$read$1 r0 = (io.ktor.utils.io.ByteReadChannelOperations_jvmKt.C04821) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperations_jvmKt$read$1 r0 = new io.ktor.utils.io.ByteReadChannelOperations_jvmKt$read$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L49
            if (r2 == r5) goto L3a
            if (r2 != r4) goto L34
            java.lang.Object r6 = r0.L$1
            r8 = r6
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.lang.Object r6 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r6 = (io.ktor.utils.io.ByteReadChannel) r6
            defpackage.hzg.W(r9)
            goto L9b
        L34:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L3a:
            int r7 = r0.I$0
            java.lang.Object r6 = r0.L$1
            r8 = r6
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.lang.Object r6 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r6 = (io.ktor.utils.io.ByteReadChannel) r6
            defpackage.hzg.W(r9)
            goto L5f
        L49:
            defpackage.hzg.W(r9)
            if (r7 < 0) goto Lad
            if (r7 <= 0) goto L8d
            r0.L$0 = r6
            r0.L$1 = r8
            r0.I$0 = r7
            r0.label = r5
            java.lang.Object r9 = r6.awaitContent(r7, r0)
            if (r9 != r1) goto L5f
            goto L9a
        L5f:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L6f
            ssw r6 = r6.getReadBuffer()
            io.ktor.utils.io.core.ByteReadPacketExtensions_jvmKt.read(r6, r8)
            goto Laa
        L6f:
            java.io.EOFException r8 = new java.io.EOFException
            java.lang.String r9 = "Not enough bytes available: required "
            java.lang.String r0 = " but "
            java.lang.StringBuilder r7 = defpackage.fbu.o(r7, r9, r0)
            int r6 = io.ktor.utils.io.ByteReadChannelOperationsKt.getAvailableForRead(r6)
            r7.append(r6)
            java.lang.String r6 = " available"
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r8.<init>(r6)
            throw r8
        L8d:
            r0.L$0 = r6
            r0.L$1 = r8
            r0.label = r4
            r7 = 0
            java.lang.Object r9 = io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r6, r7, r0, r5, r3)
            if (r9 != r1) goto L9b
        L9a:
            return r1
        L9b:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r7 = r9.booleanValue()
            if (r7 == 0) goto Laa
            ssw r6 = r6.getReadBuffer()
            io.ktor.utils.io.core.ByteReadPacketExtensions_jvmKt.read(r6, r8)
        Laa:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        Lad:
            java.lang.String r6 = "min should be positive or zero"
            defpackage.k530.l(r6)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperations_jvmKt.read(io.ktor.utils.io.ByteReadChannel, int, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private static final Object read$$forInline(ByteReadChannel byteReadChannel, int i, Function1<? super ByteBuffer, Unit> function1, Continuation<? super Unit> continuation) throws EOFException {
        if (i < 0) {
            k530.l("min should be positive or zero");
            return null;
        }
        if (i > 0) {
            if (!((Boolean) byteReadChannel.awaitContent(i, continuation)).booleanValue()) {
                StringBuilder sbO = fbu.o(i, "Not enough bytes available: required ", " but ");
                sbO.append(ByteReadChannelOperationsKt.getAvailableForRead(byteReadChannel));
                sbO.append(" available");
                throw new EOFException(sbO.toString());
            }
            ByteReadPacketExtensions_jvmKt.read(byteReadChannel.getReadBuffer(), function1);
        } else if (((Boolean) ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, continuation, 1, null)).booleanValue()) {
            ByteReadPacketExtensions_jvmKt.read(byteReadChannel.getReadBuffer(), function1);
        }
        return Unit.a;
    }

    public static Object read$default(ByteReadChannel byteReadChannel, int i, Function1 function1, Continuation continuation, int i2, Object obj) throws EOFException {
        if ((i2 & 1) != 0) {
            i = 1;
        }
        if (i < 0) {
            k530.l("min should be positive or zero");
            return null;
        }
        if (i > 0) {
            if (!((Boolean) byteReadChannel.awaitContent(i, continuation)).booleanValue()) {
                StringBuilder sbO = fbu.o(i, "Not enough bytes available: required ", " but ");
                sbO.append(ByteReadChannelOperationsKt.getAvailableForRead(byteReadChannel));
                sbO.append(" available");
                throw new EOFException(sbO.toString());
            }
            ByteReadPacketExtensions_jvmKt.read(byteReadChannel.getReadBuffer(), function1);
        } else if (((Boolean) ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, continuation, 1, null)).booleanValue()) {
            ByteReadPacketExtensions_jvmKt.read(byteReadChannel.getReadBuffer(), function1);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readAvailable(ByteReadChannel byteReadChannel, ByteBuffer byteBuffer, Continuation<? super Integer> continuation) {
        C04831 c04831;
        if (continuation instanceof C04831) {
            c04831 = (C04831) continuation;
            int i = c04831.label;
            if ((i & Level.ALL_INT) != 0) {
                c04831.label = i - Level.ALL_INT;
            } else {
                c04831 = new C04831(continuation);
            }
        } else {
            c04831 = new C04831(continuation);
        }
        Object obj = c04831.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04831.label;
        if (i2 == 0) {
            hzg.W(obj);
            if (byteReadChannel.isClosedForRead()) {
                return new Integer(-1);
            }
            if (byteReadChannel.getReadBuffer().x0()) {
                c04831.L$0 = byteReadChannel;
                c04831.L$1 = byteBuffer;
                c04831.label = 1;
                if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c04831, 1, null) == vo6Var) {
                    return vo6Var;
                }
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteBuffer = (ByteBuffer) c04831.L$1;
            byteReadChannel = (ByteReadChannel) c04831.L$0;
            hzg.W(obj);
        }
        return byteReadChannel.isClosedForRead() ? new Integer(-1) : new Integer(c8j.Y(byteReadChannel.getReadBuffer(), byteBuffer));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f  */
    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0043 -> B:24:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0053 -> B:23:0x0056). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:19:0x0045
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object readFully(io.ktor.utils.io.ByteReadChannel r6, java.nio.ByteBuffer r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.utils.io.ByteReadChannelOperations_jvmKt.C04841
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.utils.io.ByteReadChannelOperations_jvmKt$readFully$1 r0 = (io.ktor.utils.io.ByteReadChannelOperations_jvmKt.C04841) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperations_jvmKt$readFully$1 r0 = new io.ktor.utils.io.ByteReadChannelOperations_jvmKt$readFully$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L30
            java.lang.Object r6 = r0.L$1
            java.nio.ByteBuffer r6 = (java.nio.ByteBuffer) r6
            java.lang.Object r7 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r7 = (io.ktor.utils.io.ByteReadChannel) r7
            defpackage.hzg.W(r8)
            goto L56
        L30:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L36:
            defpackage.hzg.W(r8)
        L39:
            boolean r8 = r7.hasRemaining()
            if (r8 == 0) goto L61
            int r8 = io.ktor.utils.io.ByteReadChannelOperationsKt.getAvailableForRead(r6)
            if (r8 != 0) goto L59
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            r8 = 0
            java.lang.Object r8 = io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r6, r8, r0, r4, r3)
            if (r8 != r1) goto L53
            return r1
        L53:
            r5 = r7
            r7 = r6
            r6 = r5
        L56:
            r5 = r7
            r7 = r6
            r6 = r5
        L59:
            ssw r8 = r6.getReadBuffer()
            defpackage.c8j.Y(r8, r7)
            goto L39
        L61:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperations_jvmKt.readFully(io.ktor.utils.io.ByteReadChannel, java.nio.ByteBuffer, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0047  */
    /* JADX WARN: Code duplicated, block: B:18:0x0057 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0058  */
    /* JADX WARN: Code duplicated, block: B:22:0x0069  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0058 -> B:20:0x005d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object skipDelimiter(io.ktor.utils.io.ByteReadChannel r8, defpackage.bs3 r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) throws java.io.EOFException {
        /*
            boolean r0 = r10 instanceof io.ktor.utils.io.ByteReadChannelOperations_jvmKt.AnonymousClass2
            if (r0 == 0) goto L13
            r0 = r10
            io.ktor.utils.io.ByteReadChannelOperations_jvmKt$skipDelimiter$2 r0 = (io.ktor.utils.io.ByteReadChannelOperations_jvmKt.AnonymousClass2) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperations_jvmKt$skipDelimiter$2 r0 = new io.ktor.utils.io.ByteReadChannelOperations_jvmKt$skipDelimiter$2
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3a
            if (r2 != r4) goto L34
            int r8 = r0.I$1
            int r9 = r0.I$0
            java.lang.Object r2 = r0.L$1
            bs3 r2 = (defpackage.bs3) r2
            java.lang.Object r5 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r5 = (io.ktor.utils.io.ByteReadChannel) r5
            defpackage.hzg.W(r10)
            goto L5d
        L34:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r3
        L3a:
            defpackage.hzg.W(r10)
            byte[] r10 = r9.b
            int r10 = r10.length
            r2 = 0
            r7 = r9
            r9 = r8
            r8 = r10
            r10 = r7
        L45:
            if (r2 >= r8) goto L75
            r0.L$0 = r9
            r0.L$1 = r10
            r0.I$0 = r2
            r0.I$1 = r8
            r0.label = r4
            java.lang.Object r5 = io.ktor.utils.io.ByteReadChannelOperationsKt.readByte(r9, r0)
            if (r5 != r1) goto L58
            return r1
        L58:
            r7 = r5
            r5 = r9
            r9 = r2
            r2 = r10
            r10 = r7
        L5d:
            java.lang.Number r10 = (java.lang.Number) r10
            byte r10 = r10.byteValue()
            byte r6 = r2.a(r9)
            if (r10 != r6) goto L6f
            int r9 = r9 + 1
            r10 = r2
            r2 = r9
            r9 = r5
            goto L45
        L6f:
            java.lang.String r8 = "Delimiter is not found"
            defpackage.k530.f(r8)
            return r3
        L75:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperations_jvmKt.skipDelimiter(io.ktor.utils.io.ByteReadChannel, bs3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final Object skipDelimiter(ByteReadChannel byteReadChannel, ByteBuffer byteBuffer, Continuation<? super Unit> continuation) throws EOFException {
        Object objSkipDelimiter = skipDelimiter(byteReadChannel, ByteString(byteBuffer), continuation);
        return objSkipDelimiter == vo6.COROUTINE_SUSPENDED ? objSkipDelimiter : Unit.a;
    }

    public static final int readAvailable(ByteReadChannel byteReadChannel, Function1<? super ByteBuffer, Integer> function1) {
        byteReadChannel.getClass();
        function1.getClass();
        if (byteReadChannel.isClosedForRead() || byteReadChannel.getReadBuffer().x0()) {
            return -1;
        }
        em3 buffer = byteReadChannel.getReadBuffer().getBuffer();
        if (!buffer.x0()) {
            obv obvVar = buffer.b;
            obvVar.getClass();
            byte[] bArr = obvVar.a;
            int i = obvVar.b;
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, obvVar.c - i);
            byteBufferWrap.getClass();
            int iIntValue = ((Number) function1.invoke(byteBufferWrap)).intValue();
            if (iIntValue == 0) {
                return iIntValue;
            }
            if (iIntValue >= 0) {
                if (iIntValue <= obvVar.b()) {
                    buffer.skip(iIntValue);
                    return iIntValue;
                }
                k530.f("Returned too many bytes");
                return 0;
            }
            k530.f("Returned negative read bytes count");
            return 0;
        }
        k530.l("Buffer is empty");
        return 0;
    }
}
