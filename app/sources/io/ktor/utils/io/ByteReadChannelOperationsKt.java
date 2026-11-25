package io.ktor.utils.io;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.appsflyer.AppsFlyerProperties;
import com.mapbox.maps.MapboxMap;
import defpackage.a4e;
import defpackage.bs3;
import defpackage.cls;
import defpackage.ct10;
import defpackage.d6e;
import defpackage.d8j;
import defpackage.em3;
import defpackage.hzg;
import defpackage.ir3;
import defpackage.k530;
import defpackage.ln1;
import defpackage.lwx;
import defpackage.m7h;
import defpackage.o41;
import defpackage.obv;
import defpackage.pf8;
import defpackage.ssw;
import defpackage.to6;
import defpackage.vo6;
import defpackage.wg3;
import defpackage.y1x;
import defpackage.yk6;
import defpackage.zgw;
import io.ktor.utils.io.core.BuffersKt;
import io.ktor.utils.io.core.BytePacketBuilderKt;
import io.ktor.utils.io.core.ByteReadPacketKt;
import io.ktor.utils.io.core.InputKt;
import java.io.EOFException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0015\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0014\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0014\u0010\u0007\u001a\u00020\u0006*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0014\u0010\t\u001a\u00020\b*\u00020\u0000H\u0086@¢\u0006\u0004\b\t\u0010\u0003\u001a\u0014\u0010\u000b\u001a\u00020\n*\u00020\u0000H\u0086@¢\u0006\u0004\b\u000b\u0010\u0003\u001a\u0014\u0010\r\u001a\u00020\f*\u00020\u0000H\u0086@¢\u0006\u0004\b\r\u0010\u0003\u001a\u0014\u0010\u000f\u001a\u00020\u000e*\u00020\u0000H\u0086@¢\u0006\u0004\b\u000f\u0010\u0003\u001a\u0014\u0010\u0011\u001a\u00020\u0010*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0011\u0010\u0003\u001a\u001c\u0010\u0014\u001a\u00020\u0013*\u00020\u00002\u0006\u0010\u0012\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0014\u0010\u0017\u001a\u00020\u0016*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0017\u0010\u0003\u001a\u001c\u0010\u0017\u001a\u00020\u0016*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u0017\u0010\u0015\u001a\u001c\u0010\u001b\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b\u001b\u0010\u001c\u001a \u0010\u001e\u001a\u0004\u0018\u00010\u001d*\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u001e\u0010\u0015\u001a\u001c\u0010\u001f\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0086@¢\u0006\u0004\b\u001f\u0010\u001c\u001a$\u0010\u001f\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u001f\u0010!\u001a\u001c\u0010#\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\"\u001a\u00020\nH\u0086@¢\u0006\u0004\b#\u0010\u0015\u001a\u0014\u0010%\u001a\u00020$*\u00020\u0000H\u0086@¢\u0006\u0004\b%\u0010\u0003\u001a\u001c\u0010%\u001a\u00020$*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b%\u0010&\u001a0\u0010*\u001a\u00020\n*\u00020\u00002\u0006\u0010'\u001a\u00020\u00042\b\b\u0002\u0010(\u001a\u00020\n2\b\b\u0002\u0010)\u001a\u00020\nH\u0086@¢\u0006\u0004\b*\u0010+\u001a-\u0010*\u001a\u00020\n*\u00020\u00002\u0006\u0010,\u001a\u00020\n2\u0012\u0010.\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\n0-¢\u0006\u0004\b*\u0010/\u001aN\u0010:\u001a\u000209*\u0002002\b\b\u0002\u00102\u001a\u0002012\b\b\u0002\u00103\u001a\u00020\u00012'\u0010.\u001a#\b\u0001\u0012\u0004\u0012\u000205\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001306\u0012\u0006\u0012\u0004\u0018\u00010704¢\u0006\u0002\b8¢\u0006\u0004\b:\u0010;\u001aJ\u0010:\u001a\u000209*\u0002002\u0006\u00102\u001a\u0002012\u0006\u0010\u001a\u001a\u00020<2'\u0010.\u001a#\b\u0001\u0012\u0004\u0012\u000205\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001306\u0012\u0006\u0012\u0004\u0018\u00010704¢\u0006\u0002\b8¢\u0006\u0004\b:\u0010=\u001a\u001c\u0010?\u001a\u00020$*\u00020\u00002\u0006\u0010>\u001a\u00020\nH\u0086@¢\u0006\u0004\b?\u0010\u0015\u001a\u001c\u0010A\u001a\u00020\u0013*\u00020\u00002\u0006\u0010@\u001a\u00020\u000eH\u0086@¢\u0006\u0004\bA\u0010&\u001a\u001e\u0010B\u001a\u00020\u000e*\u00020\u00002\b\b\u0002\u0010\u0018\u001a\u00020\u000eH\u0086@¢\u0006\u0004\bB\u0010&\u001a*\u0010F\u001a\u00020\u0001*\u00020\u00002\n\u0010E\u001a\u00060Cj\u0002`D2\b\b\u0002\u0010\u0018\u001a\u00020\nH\u0086@¢\u0006\u0004\bF\u0010G\u001a4\u0010F\u001a\u00020\u0001*\u00020\u00002\n\u0010E\u001a\u00060Cj\u0002`D2\b\b\u0002\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010I\u001a\u00020HH\u0087@¢\u0006\u0004\bJ\u0010K\u001aF\u0010M\u001a\u00020\n*\u00020\u000020\b\u0004\u0010.\u001a*\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n06\u0012\u0006\u0012\u0004\u0018\u0001070LH\u0086H¢\u0006\u0004\bM\u0010N\u001a0\u0010Q\u001a\u00020\u0013*\u00020\u00002\u0006\u0010E\u001a\u00020\u00042\b\b\u0002\u0010O\u001a\u00020\n2\b\b\u0002\u0010P\u001a\u00020\nH\u0086@¢\u0006\u0004\bQ\u0010+\u001a\u0013\u0010R\u001a\u00020\u0013*\u00020\u0000H\u0007¢\u0006\u0004\bR\u0010S\u001a\u0013\u0010R\u001a\u00020\u0013*\u00020\u0019H\u0007¢\u0006\u0004\bR\u0010T\u001a\u0013\u0010R\u001a\u00020\u0013*\u00020<H\u0007¢\u0006\u0004\bR\u0010U\u001a8\u0010Z\u001a\u00020\u000e*\u00020\u00002\u0006\u0010W\u001a\u00020V2\u0006\u0010X\u001a\u00020\u00192\b\b\u0002\u0010 \u001a\u00020\u000e2\b\b\u0002\u0010Y\u001a\u00020\u0001H\u0086@¢\u0006\u0004\bZ\u0010[\u001a\u001c\u0010]\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\\\u001a\u00020VH\u0086@¢\u0006\u0004\b]\u0010^\u001a\u001e\u0010_\u001a\u0004\u0018\u00010V*\u00020\u00002\u0006\u0010\"\u001a\u00020\nH\u0086@¢\u0006\u0004\b_\u0010\u0015\"\u0014\u0010`\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b`\u0010a\"\u0014\u0010b\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\bb\u0010a\"\u001b\u0010f\u001a\u00020\n*\u00020\u00198F¢\u0006\f\u0012\u0004\be\u0010T\u001a\u0004\bc\u0010d\"\u001b\u0010j\u001a\u00020\n*\u00020\u00008F¢\u0006\f\u0012\u0004\bi\u0010S\u001a\u0004\bg\u0010h¨\u0006k"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "", "exhausted", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "toByteArray", "", "readByte", "", "readShort", "", "readInt", "", "readFloat", "", "readLong", "", "readDouble", "numberOfBytes", "", "awaitUntilReadable", "(Lio/ktor/utils/io/ByteReadChannel;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lem3;", "readBuffer", "max", "Lio/ktor/utils/io/ByteWriteChannel;", AppsFlyerProperties.CHANNEL, "copyAndClose", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "readUTF8Line", "copyTo", MapboxMap.QFE_LIMIT, "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/utils/io/ByteWriteChannel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "count", "readByteArray", "Lssw;", "readRemaining", "(Lio/ktor/utils/io/ByteReadChannel;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buffer", MapboxMap.QFE_OFFSET, "length", "readAvailable", "(Lio/ktor/utils/io/ByteReadChannel;[BIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "min", "Lkotlin/Function1;", "block", "(Lio/ktor/utils/io/ByteReadChannel;ILkotlin/jvm/functions/Function1;)I", "Lto6;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "autoFlush", "Lkotlin/Function2;", "Lio/ktor/utils/io/ReaderScope;", "Lkotlin/coroutines/Continuation;", "", "Lr5c;", "Lio/ktor/utils/io/ReaderJob;", "reader", "(Lto6;Lkotlin/coroutines/CoroutineContext;ZLkotlin/jvm/functions/Function2;)Lio/ktor/utils/io/ReaderJob;", "Lio/ktor/utils/io/ByteChannel;", "(Lto6;Lkotlin/coroutines/CoroutineContext;Lio/ktor/utils/io/ByteChannel;Lkotlin/jvm/functions/Function2;)Lio/ktor/utils/io/ReaderJob;", "packet", "readPacket", "value", "discardExact", "discard", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "out", "readUTF8LineTo", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/Appendable;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/LineEndingMode;", "lineEnding", "readUTF8LineTo-RRvyBJ8", "(Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/Appendable;IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function4;", "read", "(Lio/ktor/utils/io/ByteReadChannel;La4e;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "start", "end", "readFully", "rethrowCloseCauseIfNeeded", "(Lio/ktor/utils/io/ByteReadChannel;)V", "(Lio/ktor/utils/io/ByteWriteChannel;)V", "(Lio/ktor/utils/io/ByteChannel;)V", "Lbs3;", "matchString", "writeChannel", "ignoreMissing", "readUntil", "(Lio/ktor/utils/io/ByteReadChannel;Lbs3;Lio/ktor/utils/io/ByteWriteChannel;JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "byteString", "skipIfFound", "(Lio/ktor/utils/io/ByteReadChannel;Lbs3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "peek", "CR", "B", "LF", "getAvailableForWrite", "(Lio/ktor/utils/io/ByteWriteChannel;)I", "getAvailableForWrite$annotations", "availableForWrite", "getAvailableForRead", "(Lio/ktor/utils/io/ByteReadChannel;)I", "getAvailableForRead$annotations", "availableForRead", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteReadChannelOperationsKt {
    private static final byte CR = 13;
    private static final byte LF = 10;

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$awaitUntilReadable$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {91}, m = "awaitUntilReadable")
    public static final class AnonymousClass1 extends yk6 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.awaitUntilReadable(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$copyAndClose$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {131, 132, 141, 141}, m = "copyAndClose")
    public static final class C04571 extends yk6 {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04571(Continuation<? super C04571> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.copyAndClose(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$copyTo$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {170, 171, 178, 178}, m = "copyTo")
    public static final class C04581 extends yk6 {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04581(Continuation<? super C04581> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.copyTo(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$copyTo$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {189, 193, 200, 200}, m = "copyTo")
    public static final class AnonymousClass2 extends yk6 {
        long J$0;
        long J$1;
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
            return ByteReadChannelOperationsKt.copyTo(null, null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$discard$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {376}, m = "discard")
    public static final class C04591 extends yk6 {
        long J$0;
        long J$1;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04591(Continuation<? super C04591> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.discard(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$discardExact$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {368}, m = "discardExact")
    public static final class C04601 extends yk6 {
        long J$0;
        int label;
        /* synthetic */ Object result;

        public C04601(Continuation<? super C04601> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.discardExact(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$exhausted$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER}, m = "exhausted")
    public static final class C04611 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04611(Continuation<? super C04611> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.exhausted(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$peek$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {601}, m = "peek")
    public static final class C04621 extends yk6 {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04621(Continuation<? super C04621> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.peek(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$read$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = SyslogConstants.LOG_LOCAL6)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {482, 487}, m = "read")
    public static final class C04631 extends yk6 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C04631(Continuation<? super C04631> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.read(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readAvailable$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {258}, m = "readAvailable")
    public static final class C04641 extends yk6 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04641(Continuation<? super C04641> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.readAvailable(null, null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readBuffer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {101}, m = "readBuffer")
    public static final class C04651 extends yk6 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04651(Continuation<? super C04651> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.readBuffer(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readBuffer$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {115}, m = "readBuffer")
    public static final class AnonymousClass3 extends yk6 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.readBuffer(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readByte$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {44}, m = "readByte")
    public static final class C04661 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04661(Continuation<? super C04661> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.readByte(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readByteArray$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {208}, m = "readByteArray")
    public static final class C04671 extends yk6 {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C04671(Continuation<? super C04671> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.readByteArray(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readDouble$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {86}, m = "readDouble")
    public static final class C04681 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04681(Continuation<? super C04681> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.readDouble(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readFloat$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {69}, m = "readFloat")
    public static final class C04691 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04691(Continuation<? super C04691> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.readFloat(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {516}, m = "readFully")
    public static final class C04701 extends yk6 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04701(Continuation<? super C04701> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.readFully(null, null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readInt$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {58}, m = "readInt")
    public static final class C04711 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04711(Continuation<? super C04711> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.readInt(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readLong$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {75}, m = "readLong")
    public static final class C04721 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04721(Continuation<? super C04721> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.readLong(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {351}, m = "readPacket")
    public static final class C04731 extends yk6 {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04731(Continuation<? super C04731> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.readPacket(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readRemaining$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {218}, m = "readRemaining")
    public static final class C04741 extends yk6 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04741(Continuation<? super C04741> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.readRemaining(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readRemaining$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {238}, m = "readRemaining")
    public static final class C04752 extends yk6 {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04752(Continuation<? super C04752> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.readRemaining(null, 0L, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readShort$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {52}, m = "readShort")
    public static final class C04761 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04761(Continuation<? super C04761> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.readShort(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readUTF8Line$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {SyslogConstants.LOG_LOCAL4}, m = "readUTF8Line")
    public static final class C04771 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04771(Continuation<? super C04771> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.readUTF8Line(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$readUTF8LineTo$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {429, 444, 468}, m = "readUTF8LineTo-RRvyBJ8")
    public static final class C04782 extends yk6 {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C04782(Continuation<? super C04782> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.m524readUTF8LineToRRvyBJ8(null, null, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$reader$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt$reader$1", f = "ByteReadChannelOperations.kt", l = {336}, m = "invokeSuspend")
    public static final class C04791 extends lwx implements Function1<Continuation<? super Unit>, Object> {
        final /* synthetic */ m7h $job;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C04791(m7h m7hVar, Continuation<? super C04791> continuation) {
            super(1, continuation);
            this.$job = m7hVar;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new C04791(this.$job, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C04791) create(continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                m7h m7hVar = this.$job;
                this.label = 1;
                if (m7hVar.w(this) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {581, 582}, m = "skipIfFound")
    public static final class C04801 extends yk6 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C04801(Continuation<? super C04801> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.skipIfFound(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.utils.io.ByteReadChannelOperationsKt$toByteArray$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.utils.io.ByteReadChannelOperationsKt", f = "ByteReadChannelOperations.kt", l = {ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER}, m = "toByteArray")
    public static final class C04811 extends yk6 {
        int label;
        /* synthetic */ Object result;

        public C04811(Continuation<? super C04811> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ByteReadChannelOperationsKt.toByteArray(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object awaitUntilReadable(ByteReadChannel byteReadChannel, int i, Continuation<? super Unit> continuation) throws EOFException {
        AnonymousClass1 anonymousClass1;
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
        Object objAwaitContent = anonymousClass1.result;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            hzg.W(objAwaitContent);
            anonymousClass1.label = 1;
            objAwaitContent = byteReadChannel.awaitContent(i, anonymousClass1);
            if (objAwaitContent == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objAwaitContent);
        }
        if (((Boolean) objAwaitContent).booleanValue()) {
            return Unit.a;
        }
        throw new EOFException("Not enough data available");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0075 A[Catch: all -> 0x00a5, TRY_LEAVE, TryCatch #0 {all -> 0x00a5, blocks: (B:27:0x006f, B:29:0x0075, B:38:0x00ab, B:46:0x00c7), top: B:55:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ab A[Catch: all -> 0x00a5, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00a5, blocks: (B:27:0x006f, B:29:0x0075, B:38:0x00ab, B:46:0x00c7), top: B:55:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7 A[Catch: all -> 0x00a5, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x00a5, blocks: (B:27:0x006f, B:29:0x0075, B:38:0x00ab, B:46:0x00c7), top: B:55:0x006f }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a2, code lost:
    
        if (r0 == r2) goto L52;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [io.ktor.utils.io.ByteReadChannel] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r14v20 */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v6, types: [io.ktor.utils.io.ByteReadChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v7, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [io.ktor.utils.io.ByteReadChannel] */
    /* JADX WARN: Type inference failed for: r3v4, types: [io.ktor.utils.io.ByteReadChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a2 -> B:20:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object copyAndClose(io.ktor.utils.io.ByteReadChannel r14, io.ktor.utils.io.ByteWriteChannel r15, kotlin.coroutines.Continuation<? super java.lang.Long> r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.copyAndClose(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00da  */
    /* JADX WARN: Code duplicated, block: B:46:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a0, code lost:
    
        if (io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r1, 0, r13, r7, null) == r2) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d5, code lost:
    
        if (r0 == r2) goto L54;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00d5 -> B:20:0x0056). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object copyTo(io.ktor.utils.io.ByteReadChannel r17, io.ktor.utils.io.ByteWriteChannel r18, long r19, kotlin.coroutines.Continuation<? super java.lang.Long> r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.copyTo(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004a -> B:26:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005c -> B:25:0x005f). Please report as a decompilation issue!!! */
    public static final Object discard(ByteReadChannel byteReadChannel, long j, Continuation<? super Long> continuation) {
        C04591 c04591;
        long j2;
        ByteReadChannel byteReadChannel2;
        long j3;
        if (continuation instanceof C04591) {
            c04591 = (C04591) continuation;
            int i = c04591.label;
            if ((i & Level.ALL_INT) != 0) {
                c04591.label = i - Level.ALL_INT;
            } else {
                c04591 = new C04591(continuation);
            }
        } else {
            c04591 = new C04591(continuation);
        }
        Object obj = c04591.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04591.label;
        if (i2 == 0) {
            hzg.W(obj);
            j2 = j;
            if (j > 0 || byteReadChannel.isClosedForRead()) {
                return new Long(j2 - j);
            }
            if (getAvailableForRead(byteReadChannel) == 0) {
                c04591.L$0 = byteReadChannel;
                c04591.J$0 = j2;
                c04591.J$1 = j;
                c04591.label = 1;
                if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c04591, 1, null) == vo6Var) {
                    return vo6Var;
                }
                byteReadChannel2 = byteReadChannel;
                j3 = j;
            }
            long jMin = Math.min(j, ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()));
            ByteReadPacketKt.discard(byteReadChannel.getReadBuffer(), jMin);
            j -= jMin;
            if (j > 0) {
            }
            return new Long(j2 - j);
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j3 = c04591.J$1;
        j2 = c04591.J$0;
        byteReadChannel2 = (ByteReadChannel) c04591.L$0;
        hzg.W(obj);
        long j4 = j3;
        byteReadChannel = byteReadChannel2;
        j = j4;
        long jMin2 = Math.min(j, ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()));
        ByteReadPacketKt.discard(byteReadChannel.getReadBuffer(), jMin2);
        j -= jMin2;
        if (j > 0) {
        }
        return new Long(j2 - j);
    }

    public static /* synthetic */ Object discard$default(ByteReadChannel byteReadChannel, long j, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            j = Long.MAX_VALUE;
        }
        return discard(byteReadChannel, j, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object discardExact(ByteReadChannel byteReadChannel, long j, Continuation<? super Unit> continuation) throws EOFException {
        C04601 c04601;
        if (continuation instanceof C04601) {
            c04601 = (C04601) continuation;
            int i = c04601.label;
            if ((i & Level.ALL_INT) != 0) {
                c04601.label = i - Level.ALL_INT;
            } else {
                c04601 = new C04601(continuation);
            }
        } else {
            c04601 = new C04601(continuation);
        }
        Object objDiscard = c04601.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04601.label;
        if (i2 == 0) {
            hzg.W(objDiscard);
            c04601.J$0 = j;
            c04601.label = 1;
            objDiscard = discard(byteReadChannel, j, c04601);
            if (objDiscard == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = c04601.J$0;
            hzg.W(objDiscard);
        }
        if (((Number) objDiscard).longValue() >= j) {
            return Unit.a;
        }
        throw new EOFException(d6e.j(j, "Unable to discard ", " bytes"));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object exhausted(ByteReadChannel byteReadChannel, Continuation<? super Boolean> continuation) {
        C04611 c04611;
        if (continuation instanceof C04611) {
            c04611 = (C04611) continuation;
            int i = c04611.label;
            if ((i & Level.ALL_INT) != 0) {
                c04611.label = i - Level.ALL_INT;
            } else {
                c04611 = new C04611(continuation);
            }
        } else {
            c04611 = new C04611(continuation);
        }
        Object obj = c04611.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04611.label;
        if (i2 == 0) {
            hzg.W(obj);
            if (byteReadChannel.getReadBuffer().x0()) {
                c04611.L$0 = byteReadChannel;
                c04611.label = 1;
                if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c04611, 1, null) == vo6Var) {
                    return vo6Var;
                }
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) c04611.L$0;
            hzg.W(obj);
        }
        return Boolean.valueOf(byteReadChannel.getReadBuffer().x0());
    }

    public static final int getAvailableForRead(ByteReadChannel byteReadChannel) {
        byteReadChannel.getClass();
        return (int) byteReadChannel.getReadBuffer().getBuffer().d;
    }

    public static final int getAvailableForWrite(ByteWriteChannel byteWriteChannel) {
        byteWriteChannel.getClass();
        return ByteChannelKt.CHANNEL_MAX_SIZE - BytePacketBuilderKt.getSize(byteWriteChannel.getWriteBuffer());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object peek(ByteReadChannel byteReadChannel, int i, Continuation<? super bs3> continuation) {
        C04621 c04621;
        if (continuation instanceof C04621) {
            c04621 = (C04621) continuation;
            int i2 = c04621.label;
            if ((i2 & Level.ALL_INT) != 0) {
                c04621.label = i2 - Level.ALL_INT;
            } else {
                c04621 = new C04621(continuation);
            }
        } else {
            c04621 = new C04621(continuation);
        }
        Object objAwaitContent = c04621.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = c04621.label;
        if (i3 == 0) {
            hzg.W(objAwaitContent);
            if (!byteReadChannel.isClosedForRead()) {
                c04621.L$0 = byteReadChannel;
                c04621.I$0 = i;
                c04621.label = 1;
                objAwaitContent = byteReadChannel.awaitContent(i, c04621);
                if (objAwaitContent == vo6Var) {
                    return vo6Var;
                }
            }
            return null;
        }
        if (i3 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = c04621.I$0;
        byteReadChannel = (ByteReadChannel) c04621.L$0;
        hzg.W(objAwaitContent);
        if (((Boolean) objAwaitContent).booleanValue()) {
            return new bs3(d8j.O(byteReadChannel.getReadBuffer().peek(), i));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00da  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object read(ByteReadChannel byteReadChannel, a4e a4eVar, Continuation<? super Integer> continuation) {
        C04631 c04631;
        em3 em3Var;
        cls clsVar;
        cls clsVar2;
        obv obvVar;
        int i;
        if (continuation instanceof C04631) {
            c04631 = (C04631) continuation;
            int i2 = c04631.label;
            if ((i2 & Level.ALL_INT) != 0) {
                c04631.label = i2 - Level.ALL_INT;
            } else {
                c04631 = new C04631(continuation);
            }
        } else {
            c04631 = new C04631(continuation);
        }
        Object obj = c04631.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = c04631.label;
        if (i3 == 0) {
            hzg.W(obj);
            if (byteReadChannel.isClosedForRead()) {
                return new Integer(-1);
            }
            if (byteReadChannel.getReadBuffer().x0()) {
                c04631.L$0 = byteReadChannel;
                c04631.L$1 = a4eVar;
                c04631.label = 1;
                if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c04631, 1, null) != vo6Var) {
                }
            }
            return vo6Var;
        }
        if (i3 == 1) {
            a4eVar = (a4e) c04631.L$1;
            byteReadChannel = (ByteReadChannel) c04631.L$0;
            hzg.W(obj);
        } else {
            if (i3 != 2) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            clsVar = (cls) c04631.L$3;
            obvVar = (obv) c04631.L$2;
            em3Var = (em3) c04631.L$1;
            clsVar2 = (cls) c04631.L$0;
            hzg.W(obj);
        }
        clsVar.b = ((Number) obj).intValue();
        i = clsVar2.b;
        if (i != 0) {
            if (i >= 0) {
                k530.f("Returned negative read bytes count");
                return null;
            }
            if (i <= obvVar.b()) {
                k530.f("Returned too many bytes");
                return null;
            }
            em3Var.skip(i);
        }
        return new Integer(clsVar2.b);
        if (byteReadChannel.isClosedForRead()) {
            return new Integer(-1);
        }
        cls clsVar3 = new cls();
        em3 buffer = byteReadChannel.getReadBuffer().getBuffer();
        if (buffer.x0()) {
            k530.l("Buffer is empty");
            return null;
        }
        obv obvVar2 = buffer.b;
        obvVar2.getClass();
        byte[] bArr = obvVar2.a;
        int i4 = obvVar2.b;
        int i5 = obvVar2.c;
        Integer num = new Integer(i4);
        Integer num2 = new Integer(i5);
        c04631.L$0 = clsVar3;
        c04631.L$1 = buffer;
        c04631.L$2 = obvVar2;
        c04631.L$3 = clsVar3;
        c04631.label = 2;
        Object objInvoke = a4eVar.invoke(bArr, num, num2, c04631);
        if (objInvoke != vo6Var) {
            em3Var = buffer;
            clsVar = clsVar3;
            clsVar2 = clsVar;
            obj = objInvoke;
            obvVar = obvVar2;
            clsVar.b = ((Number) obj).intValue();
            i = clsVar2.b;
            if (i != 0) {
                if (i >= 0) {
                    k530.f("Returned negative read bytes count");
                    return null;
                }
                if (i <= obvVar.b()) {
                    k530.f("Returned too many bytes");
                    return null;
                }
                em3Var.skip(i);
            }
            return new Integer(clsVar2.b);
        }
        return vo6Var;
    }

    private static final Object read$$forInline(ByteReadChannel byteReadChannel, a4e a4eVar, Continuation<? super Integer> continuation) {
        if (!byteReadChannel.isClosedForRead()) {
            if (byteReadChannel.getReadBuffer().x0()) {
                ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, continuation, 1, null);
            }
            if (!byteReadChannel.isClosedForRead()) {
                cls clsVar = new cls();
                em3 buffer = byteReadChannel.getReadBuffer().getBuffer();
                if (buffer.x0()) {
                    k530.l("Buffer is empty");
                    return null;
                }
                obv obvVar = buffer.b;
                obvVar.getClass();
                int iIntValue = ((Number) a4eVar.invoke(obvVar.a, Integer.valueOf(obvVar.b), Integer.valueOf(obvVar.c), null)).intValue();
                clsVar.b = iIntValue;
                if (iIntValue != 0) {
                    if (iIntValue < 0) {
                        k530.f("Returned negative read bytes count");
                        return null;
                    }
                    if (iIntValue > obvVar.b()) {
                        k530.f("Returned too many bytes");
                        return null;
                    }
                    buffer.skip(iIntValue);
                }
                return Integer.valueOf(clsVar.b);
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readAvailable(ByteReadChannel byteReadChannel, byte[] bArr, int i, int i2, Continuation<? super Integer> continuation) {
        C04641 c04641;
        if (continuation instanceof C04641) {
            c04641 = (C04641) continuation;
            int i3 = c04641.label;
            if ((i3 & Level.ALL_INT) != 0) {
                c04641.label = i3 - Level.ALL_INT;
            } else {
                c04641 = new C04641(continuation);
            }
        } else {
            c04641 = new C04641(continuation);
        }
        Object obj = c04641.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = c04641.label;
        if (i4 == 0) {
            hzg.W(obj);
            if (byteReadChannel.isClosedForRead()) {
                return new Integer(-1);
            }
            if (byteReadChannel.getReadBuffer().x0()) {
                c04641.L$0 = byteReadChannel;
                c04641.L$1 = bArr;
                c04641.I$0 = i;
                c04641.I$1 = i2;
                c04641.label = 1;
                if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c04641, 1, null) == vo6Var) {
                    return vo6Var;
                }
            }
        } else {
            if (i4 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = c04641.I$1;
            i = c04641.I$0;
            bArr = (byte[]) c04641.L$1;
            byteReadChannel = (ByteReadChannel) c04641.L$0;
            hzg.W(obj);
        }
        return byteReadChannel.isClosedForRead() ? new Integer(-1) : new Integer(InputKt.readAvailable(byteReadChannel.getReadBuffer(), bArr, i, i2));
    }

    public static /* synthetic */ Object readAvailable$default(ByteReadChannel byteReadChannel, byte[] bArr, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length - i;
        }
        return readAvailable(byteReadChannel, bArr, i, i2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0042  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0050 -> B:25:0x0068). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0062 -> B:24:0x0065). Please report as a decompilation issue!!! */
    public static final Object readBuffer(ByteReadChannel byteReadChannel, int i, Continuation<? super em3> continuation) {
        AnonymousClass3 anonymousClass3;
        em3 em3Var;
        ByteReadChannel byteReadChannel2;
        int i2;
        em3 em3Var2;
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            int i3 = anonymousClass3.label;
            if ((i3 & Level.ALL_INT) != 0) {
                anonymousClass3.label = i3 - Level.ALL_INT;
            } else {
                anonymousClass3 = new AnonymousClass3(continuation);
            }
        } else {
            anonymousClass3 = new AnonymousClass3(continuation);
        }
        Object obj = anonymousClass3.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i4 = anonymousClass3.label;
        if (i4 == 0) {
            hzg.W(obj);
            em3Var = new em3();
            if (i > 0 || byteReadChannel.isClosedForRead()) {
                return em3Var;
            }
            if (byteReadChannel.getReadBuffer().x0()) {
                anonymousClass3.L$0 = byteReadChannel;
                anonymousClass3.L$1 = em3Var;
                anonymousClass3.I$0 = i;
                anonymousClass3.label = 1;
                if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, anonymousClass3, 1, null) == vo6Var) {
                    return vo6Var;
                }
                byteReadChannel2 = byteReadChannel;
                i2 = i;
                em3Var2 = em3Var;
            }
            long jMin = Math.min(i, ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()));
            byteReadChannel.getReadBuffer().O0(em3Var, jMin);
            i -= (int) jMin;
            if (i > 0) {
            }
            return em3Var;
        }
        if (i4 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = anonymousClass3.I$0;
        em3Var2 = (em3) anonymousClass3.L$1;
        byteReadChannel2 = (ByteReadChannel) anonymousClass3.L$0;
        hzg.W(obj);
        em3Var = em3Var2;
        i = i2;
        byteReadChannel = byteReadChannel2;
        long jMin2 = Math.min(i, ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer()));
        byteReadChannel.getReadBuffer().O0(em3Var, jMin2);
        i -= (int) jMin2;
        if (i > 0) {
        }
        return em3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readByte(ByteReadChannel byteReadChannel, Continuation<? super Byte> continuation) throws EOFException {
        C04661 c04661;
        ssw readBuffer;
        ssw sswVar;
        if (continuation instanceof C04661) {
            c04661 = (C04661) continuation;
            int i = c04661.label;
            if ((i & Level.ALL_INT) != 0) {
                c04661.label = i - Level.ALL_INT;
            } else {
                c04661 = new C04661(continuation);
            }
        } else {
            c04661 = new C04661(continuation);
        }
        Object obj = c04661.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04661.label;
        if (i2 == 0) {
            hzg.W(obj);
            readBuffer = byteReadChannel.getReadBuffer();
            if (readBuffer.x0()) {
                c04661.L$0 = readBuffer;
                c04661.label = 1;
                Object objAwaitContent$default = ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c04661, 1, null);
                if (objAwaitContent$default == vo6Var) {
                    return vo6Var;
                }
                obj = objAwaitContent$default;
                sswVar = readBuffer;
            }
            return Byte.valueOf(readBuffer.readByte());
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        sswVar = (ssw) c04661.L$0;
        hzg.W(obj);
        if (!((Boolean) obj).booleanValue()) {
            throw new EOFException("Not enough data available");
        }
        readBuffer = sswVar;
        return Byte.valueOf(readBuffer.readByte());
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0068 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0069  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0069 -> B:12:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object readByteArray(io.ktor.utils.io.ByteReadChannel r6, int r7, kotlin.coroutines.Continuation<? super byte[]> r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.utils.io.ByteReadChannelOperationsKt.C04671
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.utils.io.ByteReadChannelOperationsKt$readByteArray$1 r0 = (io.ktor.utils.io.ByteReadChannelOperationsKt.C04671) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperationsKt$readByteArray$1 r0 = new io.ktor.utils.io.ByteReadChannelOperationsKt$readByteArray$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L3a
            int r6 = r0.I$0
            java.lang.Object r7 = r0.L$2
            zgw r7 = (defpackage.zgw) r7
            java.lang.Object r2 = r0.L$1
            em3 r2 = (defpackage.em3) r2
            java.lang.Object r4 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r4 = (io.ktor.utils.io.ByteReadChannel) r4
            defpackage.hzg.W(r8)
            r5 = r0
            r0 = r6
            r6 = r4
        L37:
            r4 = r2
            r2 = r5
            goto L6d
        L3a:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            r6 = 0
            return r6
        L41:
            defpackage.hzg.W(r8)
            em3 r8 = new em3
            r8.<init>()
            r2 = r8
            r8 = r7
            r7 = r2
        L4c:
            int r4 = io.ktor.utils.io.core.BytePacketBuilderKt.getSize(r7)
            if (r4 >= r8) goto L76
            int r4 = io.ktor.utils.io.core.BytePacketBuilderKt.getSize(r7)
            int r4 = r8 - r4
            r0.L$0 = r6
            r0.L$1 = r2
            r0.L$2 = r7
            r0.I$0 = r8
            r0.label = r3
            java.lang.Object r4 = readPacket(r6, r4, r0)
            if (r4 != r1) goto L69
            return r1
        L69:
            r5 = r0
            r0 = r8
            r8 = r4
            goto L37
        L6d:
            ssw r8 = (defpackage.ssw) r8
            io.ktor.utils.io.core.BytePacketBuilderKt.writePacket(r7, r8)
            r8 = r0
            r0 = r2
            r2 = r4
            goto L4c
        L76:
            byte[] r6 = defpackage.d8j.N(r2)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.readByteArray(io.ktor.utils.io.ByteReadChannel, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readDouble(ByteReadChannel byteReadChannel, Continuation<? super Double> continuation) {
        C04681 c04681;
        if (continuation instanceof C04681) {
            c04681 = (C04681) continuation;
            int i = c04681.label;
            if ((i & Level.ALL_INT) != 0) {
                c04681.label = i - Level.ALL_INT;
            } else {
                c04681 = new C04681(continuation);
            }
        } else {
            c04681 = new C04681(continuation);
        }
        Object obj = c04681.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04681.label;
        if (i2 == 0) {
            hzg.W(obj);
            c04681.L$0 = byteReadChannel;
            c04681.label = 1;
            if (awaitUntilReadable(byteReadChannel, 8, c04681) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) c04681.L$0;
            hzg.W(obj);
        }
        ssw readBuffer = byteReadChannel.getReadBuffer();
        readBuffer.getClass();
        return new Double(Double.longBitsToDouble(readBuffer.readLong()));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readFloat(ByteReadChannel byteReadChannel, Continuation<? super Float> continuation) {
        C04691 c04691;
        if (continuation instanceof C04691) {
            c04691 = (C04691) continuation;
            int i = c04691.label;
            if ((i & Level.ALL_INT) != 0) {
                c04691.label = i - Level.ALL_INT;
            } else {
                c04691 = new C04691(continuation);
            }
        } else {
            c04691 = new C04691(continuation);
        }
        Object obj = c04691.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04691.label;
        if (i2 == 0) {
            hzg.W(obj);
            c04691.L$0 = byteReadChannel;
            c04691.label = 1;
            if (awaitUntilReadable(byteReadChannel, 4, c04691) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) c04691.L$0;
            hzg.W(obj);
        }
        ssw readBuffer = byteReadChannel.getReadBuffer();
        readBuffer.getClass();
        return new Float(Float.intBitsToFloat(readBuffer.readInt()));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:26:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:31:0x007c  */
    /* JADX WARN: Code duplicated, block: B:34:0x009b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0058 -> B:29:0x0076). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x006c -> B:28:0x0071). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object readFully(io.ktor.utils.io.ByteReadChannel r9, byte[] r10, int r11, int r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) {
        /*
            boolean r0 = r13 instanceof io.ktor.utils.io.ByteReadChannelOperationsKt.C04701
            if (r0 == 0) goto L13
            r0 = r13
            io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1 r0 = (io.ktor.utils.io.ByteReadChannelOperationsKt.C04701) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1 r0 = new io.ktor.utils.io.ByteReadChannelOperationsKt$readFully$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            java.lang.String r4 = "Channel is already closed"
            r5 = 1
            if (r2 == 0) goto L3c
            if (r2 != r5) goto L36
            int r9 = r0.I$1
            int r10 = r0.I$0
            java.lang.Object r11 = r0.L$1
            byte[] r11 = (byte[]) r11
            java.lang.Object r12 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r12 = (io.ktor.utils.io.ByteReadChannel) r12
            defpackage.hzg.W(r13)
            goto L71
        L36:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r9)
            return r3
        L3c:
            defpackage.hzg.W(r13)
            if (r12 <= r11) goto L4e
            boolean r13 = r9.isClosedForRead()
            if (r13 != 0) goto L48
            goto L4e
        L48:
            java.io.EOFException r9 = new java.io.EOFException
            r9.<init>(r4)
            throw r9
        L4e:
            if (r11 >= r12) goto L9b
            ssw r13 = r9.getReadBuffer()
            boolean r13 = r13.x0()
            if (r13 == 0) goto L76
            r0.L$0 = r9
            r0.L$1 = r10
            r0.I$0 = r12
            r0.I$1 = r11
            r0.label = r5
            r13 = 0
            java.lang.Object r13 = io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r9, r13, r0, r5, r3)
            if (r13 != r1) goto L6c
            return r1
        L6c:
            r8 = r12
            r12 = r9
            r9 = r11
            r11 = r10
            r10 = r8
        L71:
            r8 = r11
            r11 = r9
            r9 = r12
            r12 = r10
            r10 = r8
        L76:
            boolean r13 = r9.isClosedForRead()
            if (r13 != 0) goto L95
            int r13 = r12 - r11
            ssw r2 = r9.getReadBuffer()
            long r6 = io.ktor.utils.io.core.ByteReadPacketKt.getRemaining(r2)
            int r2 = (int) r6
            int r13 = java.lang.Math.min(r13, r2)
            ssw r2 = r9.getReadBuffer()
            int r13 = r13 + r11
            defpackage.d8j.Q(r2, r10, r11, r13)
            r11 = r13
            goto L4e
        L95:
            java.io.EOFException r9 = new java.io.EOFException
            r9.<init>(r4)
            throw r9
        L9b:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.readFully(io.ktor.utils.io.ByteReadChannel, byte[], int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object readFully$default(ByteReadChannel byteReadChannel, byte[] bArr, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        return readFully(byteReadChannel, bArr, i, i2, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readInt(ByteReadChannel byteReadChannel, Continuation<? super Integer> continuation) {
        C04711 c04711;
        if (continuation instanceof C04711) {
            c04711 = (C04711) continuation;
            int i = c04711.label;
            if ((i & Level.ALL_INT) != 0) {
                c04711.label = i - Level.ALL_INT;
            } else {
                c04711 = new C04711(continuation);
            }
        } else {
            c04711 = new C04711(continuation);
        }
        Object obj = c04711.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04711.label;
        if (i2 == 0) {
            hzg.W(obj);
            c04711.L$0 = byteReadChannel;
            c04711.label = 1;
            if (awaitUntilReadable(byteReadChannel, 4, c04711) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) c04711.L$0;
            hzg.W(obj);
        }
        return new Integer(byteReadChannel.getReadBuffer().readInt());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readLong(ByteReadChannel byteReadChannel, Continuation<? super Long> continuation) {
        C04721 c04721;
        if (continuation instanceof C04721) {
            c04721 = (C04721) continuation;
            int i = c04721.label;
            if ((i & Level.ALL_INT) != 0) {
                c04721.label = i - Level.ALL_INT;
            } else {
                c04721 = new C04721(continuation);
            }
        } else {
            c04721 = new C04721(continuation);
        }
        Object obj = c04721.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04721.label;
        if (i2 == 0) {
            hzg.W(obj);
            c04721.L$0 = byteReadChannel;
            c04721.label = 1;
            if (awaitUntilReadable(byteReadChannel, 8, c04721) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) c04721.L$0;
            hzg.W(obj);
        }
        return new Long(byteReadChannel.getReadBuffer().readLong());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004a  */
    /* JADX WARN: Code duplicated, block: B:19:0x0054  */
    /* JADX WARN: Code duplicated, block: B:21:0x0063 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068 A[PHI: r12 r13 r14
  0x0068: PHI (r12v5 io.ktor.utils.io.ByteReadChannel) = (r12v3 io.ktor.utils.io.ByteReadChannel), (r12v7 io.ktor.utils.io.ByteReadChannel) binds: [B:18:0x0052, B:23:0x0066] A[DONT_GENERATE, DONT_INLINE]
  0x0068: PHI (r13v6 em3) = (r13v5 em3), (r13v7 em3) binds: [B:18:0x0052, B:23:0x0066] A[DONT_GENERATE, DONT_INLINE]
  0x0068: PHI (r14v7 int) = (r14v6 int), (r14v8 int) binds: [B:18:0x0052, B:23:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    /* JADX WARN: Code duplicated, block: B:29:0x008a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0052 -> B:24:0x0068). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0064 -> B:23:0x0066). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object readPacket(io.ktor.utils.io.ByteReadChannel r12, int r13, kotlin.coroutines.Continuation<? super defpackage.ssw> r14) throws java.io.EOFException {
        /*
            boolean r0 = r14 instanceof io.ktor.utils.io.ByteReadChannelOperationsKt.C04731
            if (r0 == 0) goto L13
            r0 = r14
            io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1 r0 = (io.ktor.utils.io.ByteReadChannelOperationsKt.C04731) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1 r0 = new io.ktor.utils.io.ByteReadChannelOperationsKt$readPacket$1
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.result
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L32
            int r12 = r0.I$0
            java.lang.Object r13 = r0.L$1
            em3 r13 = (defpackage.em3) r13
            java.lang.Object r2 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r2 = (io.ktor.utils.io.ByteReadChannel) r2
            defpackage.hzg.W(r14)
            goto L66
        L32:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r12)
            return r3
        L38:
            defpackage.hzg.W(r14)
            em3 r14 = new em3
            r14.<init>()
            r11 = r14
            r14 = r13
            r13 = r11
        L43:
            long r5 = r13.d
            long r7 = (long) r14
            int r2 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r2 >= 0) goto L96
            ssw r2 = r12.getReadBuffer()
            boolean r2 = r2.x0()
            if (r2 == 0) goto L68
            r0.L$0 = r12
            r0.L$1 = r13
            r0.I$0 = r14
            r0.label = r4
            r2 = 0
            java.lang.Object r2 = io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r12, r2, r0, r4, r3)
            if (r2 != r1) goto L64
            return r1
        L64:
            r2 = r12
            r12 = r14
        L66:
            r14 = r12
            r12 = r2
        L68:
            boolean r2 = r12.isClosedForRead()
            if (r2 != 0) goto L96
            ssw r2 = r12.getReadBuffer()
            long r5 = io.ktor.utils.io.core.ByteReadPacketKt.getRemaining(r2)
            long r7 = (long) r14
            long r9 = r13.d
            long r9 = r7 - r9
            int r2 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r2 <= 0) goto L8a
            ssw r2 = r12.getReadBuffer()
            long r5 = r13.d
            long r7 = r7 - r5
            r2.O0(r13, r7)
            goto L43
        L8a:
            ssw r2 = r12.getReadBuffer()
            long r5 = r2.K(r13)
            defpackage.o41.f(r5)
            goto L43
        L96:
            long r0 = r13.d
            long r2 = (long) r14
            int r12 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r12 < 0) goto L9e
            return r13
        L9e:
            java.io.EOFException r12 = new java.io.EOFException
            java.lang.String r0 = "Not enough data available, required "
            java.lang.String r1 = " bytes but only "
            java.lang.StringBuilder r14 = defpackage.fbu.o(r14, r0, r1)
            long r0 = r13.d
            java.lang.String r13 = " available"
            java.lang.String r13 = defpackage.d6e.r(r14, r13, r0)
            r12.<init>(r13)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.readPacket(io.ktor.utils.io.ByteReadChannel, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readRemaining(ByteReadChannel byteReadChannel, long j, Continuation<? super ssw> continuation) {
        C04752 c04752;
        zgw zgwVarBytePacketBuilder;
        if (continuation instanceof C04752) {
            c04752 = (C04752) continuation;
            int i = c04752.label;
            if ((i & Level.ALL_INT) != 0) {
                c04752.label = i - Level.ALL_INT;
            } else {
                c04752 = new C04752(continuation);
            }
        } else {
            c04752 = new C04752(continuation);
        }
        Object obj = c04752.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04752.label;
        if (i2 == 0) {
            hzg.W(obj);
            zgwVarBytePacketBuilder = BytePacketBuilderKt.BytePacketBuilder();
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            long j2 = c04752.J$0;
            zgw zgwVar = (zgw) c04752.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) c04752.L$0;
            hzg.W(obj);
            zgwVarBytePacketBuilder = zgwVar;
            j = j2;
            byteReadChannel = byteReadChannel2;
        }
        while (!byteReadChannel.isClosedForRead()) {
            long remaining = 0;
            if (j <= 0) {
                break;
            }
            if (j >= ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer())) {
                remaining = j - ByteReadPacketKt.getRemaining(byteReadChannel.getReadBuffer());
                o41.f(byteReadChannel.getReadBuffer().K(zgwVarBytePacketBuilder));
            } else {
                byteReadChannel.getReadBuffer().O0(zgwVarBytePacketBuilder, j);
            }
            c04752.L$0 = byteReadChannel;
            c04752.L$1 = zgwVarBytePacketBuilder;
            c04752.J$0 = remaining;
            c04752.label = 1;
            if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c04752, 1, null) == vo6Var) {
                return vo6Var;
            }
            j = remaining;
        }
        return zgwVarBytePacketBuilder.getBuffer();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readShort(ByteReadChannel byteReadChannel, Continuation<? super Short> continuation) {
        C04761 c04761;
        if (continuation instanceof C04761) {
            c04761 = (C04761) continuation;
            int i = c04761.label;
            if ((i & Level.ALL_INT) != 0) {
                c04761.label = i - Level.ALL_INT;
            } else {
                c04761 = new C04761(continuation);
            }
        } else {
            c04761 = new C04761(continuation);
        }
        Object obj = c04761.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04761.label;
        if (i2 == 0) {
            hzg.W(obj);
            c04761.L$0 = byteReadChannel;
            c04761.label = 1;
            if (awaitUntilReadable(byteReadChannel, 2, c04761) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byteReadChannel = (ByteReadChannel) c04761.L$0;
            hzg.W(obj);
        }
        return new Short(byteReadChannel.getReadBuffer().readShort());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readUTF8Line(ByteReadChannel byteReadChannel, int i, Continuation<? super String> continuation) {
        C04771 c04771;
        StringBuilder sb;
        if (continuation instanceof C04771) {
            c04771 = (C04771) continuation;
            int i2 = c04771.label;
            if ((i2 & Level.ALL_INT) != 0) {
                c04771.label = i2 - Level.ALL_INT;
            } else {
                c04771 = new C04771(continuation);
            }
        } else {
            c04771 = new C04771(continuation);
        }
        Object obj = c04771.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = c04771.label;
        if (i3 == 0) {
            hzg.W(obj);
            StringBuilder sb2 = new StringBuilder();
            c04771.L$0 = sb2;
            c04771.label = 1;
            Object uTF8LineTo = readUTF8LineTo(byteReadChannel, sb2, i, c04771);
            if (uTF8LineTo == vo6Var) {
                return vo6Var;
            }
            obj = uTF8LineTo;
            sb = sb2;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sb = (StringBuilder) c04771.L$0;
            hzg.W(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            return sb.toString();
        }
        return null;
    }

    public static /* synthetic */ Object readUTF8Line$default(ByteReadChannel byteReadChannel, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readUTF8Line(byteReadChannel, i, continuation);
    }

    public static final Object readUTF8LineTo(ByteReadChannel byteReadChannel, Appendable appendable, int i, Continuation<? super Boolean> continuation) {
        return m524readUTF8LineToRRvyBJ8(byteReadChannel, appendable, i, LineEndingMode.INSTANCE.m535getAnyf0jXZW8(), continuation);
    }

    public static /* synthetic */ Object readUTF8LineTo$default(ByteReadChannel byteReadChannel, Appendable appendable, int i, Continuation continuation, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        return readUTF8LineTo(byteReadChannel, appendable, i, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ce A[Catch: all -> 0x004e, LOOP:0: B:37:0x00ce->B:63:0x0184, LOOP_START, TryCatch #1 {all -> 0x004e, blocks: (B:14:0x0047, B:35:0x00c8, B:37:0x00ce, B:39:0x00d8, B:41:0x00e4, B:43:0x00ee, B:48:0x0108, B:50:0x0116, B:53:0x0134, B:55:0x0154, B:54:0x014b, B:51:0x0120, B:59:0x0168, B:63:0x0184, B:64:0x0189, B:66:0x0190, B:70:0x01ae, B:71:0x01c9, B:72:0x01ca, B:76:0x01d5, B:78:0x01db, B:21:0x006d), top: B:87:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00d8 A[Catch: all -> 0x004e, TryCatch #1 {all -> 0x004e, blocks: (B:14:0x0047, B:35:0x00c8, B:37:0x00ce, B:39:0x00d8, B:41:0x00e4, B:43:0x00ee, B:48:0x0108, B:50:0x0116, B:53:0x0134, B:55:0x0154, B:54:0x014b, B:51:0x0120, B:59:0x0168, B:63:0x0184, B:64:0x0189, B:66:0x0190, B:70:0x01ae, B:71:0x01c9, B:72:0x01ca, B:76:0x01d5, B:78:0x01db, B:21:0x006d), top: B:87:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ee A[Catch: all -> 0x004e, TryCatch #1 {all -> 0x004e, blocks: (B:14:0x0047, B:35:0x00c8, B:37:0x00ce, B:39:0x00d8, B:41:0x00e4, B:43:0x00ee, B:48:0x0108, B:50:0x0116, B:53:0x0134, B:55:0x0154, B:54:0x014b, B:51:0x0120, B:59:0x0168, B:63:0x0184, B:64:0x0189, B:66:0x0190, B:70:0x01ae, B:71:0x01c9, B:72:0x01ca, B:76:0x01d5, B:78:0x01db, B:21:0x006d), top: B:87:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0100  */
    /* JADX WARN: Code duplicated, block: B:46:0x0102  */
    /* JADX WARN: Code duplicated, block: B:50:0x0116 A[Catch: all -> 0x004e, TryCatch #1 {all -> 0x004e, blocks: (B:14:0x0047, B:35:0x00c8, B:37:0x00ce, B:39:0x00d8, B:41:0x00e4, B:43:0x00ee, B:48:0x0108, B:50:0x0116, B:53:0x0134, B:55:0x0154, B:54:0x014b, B:51:0x0120, B:59:0x0168, B:63:0x0184, B:64:0x0189, B:66:0x0190, B:70:0x01ae, B:71:0x01c9, B:72:0x01ca, B:76:0x01d5, B:78:0x01db, B:21:0x006d), top: B:87:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0120 A[Catch: all -> 0x004e, TryCatch #1 {all -> 0x004e, blocks: (B:14:0x0047, B:35:0x00c8, B:37:0x00ce, B:39:0x00d8, B:41:0x00e4, B:43:0x00ee, B:48:0x0108, B:50:0x0116, B:53:0x0134, B:55:0x0154, B:54:0x014b, B:51:0x0120, B:59:0x0168, B:63:0x0184, B:64:0x0189, B:66:0x0190, B:70:0x01ae, B:71:0x01c9, B:72:0x01ca, B:76:0x01d5, B:78:0x01db, B:21:0x006d), top: B:87:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0134 A[Catch: all -> 0x004e, TryCatch #1 {all -> 0x004e, blocks: (B:14:0x0047, B:35:0x00c8, B:37:0x00ce, B:39:0x00d8, B:41:0x00e4, B:43:0x00ee, B:48:0x0108, B:50:0x0116, B:53:0x0134, B:55:0x0154, B:54:0x014b, B:51:0x0120, B:59:0x0168, B:63:0x0184, B:64:0x0189, B:66:0x0190, B:70:0x01ae, B:71:0x01c9, B:72:0x01ca, B:76:0x01d5, B:78:0x01db, B:21:0x006d), top: B:87:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x014b A[Catch: all -> 0x004e, TryCatch #1 {all -> 0x004e, blocks: (B:14:0x0047, B:35:0x00c8, B:37:0x00ce, B:39:0x00d8, B:41:0x00e4, B:43:0x00ee, B:48:0x0108, B:50:0x0116, B:53:0x0134, B:55:0x0154, B:54:0x014b, B:51:0x0120, B:59:0x0168, B:63:0x0184, B:64:0x0189, B:66:0x0190, B:70:0x01ae, B:71:0x01c9, B:72:0x01ca, B:76:0x01d5, B:78:0x01db, B:21:0x006d), top: B:87:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0166 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0183  */
    /* JADX WARN: Code duplicated, block: B:66:0x0190 A[Catch: all -> 0x004e, TryCatch #1 {all -> 0x004e, blocks: (B:14:0x0047, B:35:0x00c8, B:37:0x00ce, B:39:0x00d8, B:41:0x00e4, B:43:0x00ee, B:48:0x0108, B:50:0x0116, B:53:0x0134, B:55:0x0154, B:54:0x014b, B:51:0x0120, B:59:0x0168, B:63:0x0184, B:64:0x0189, B:66:0x0190, B:70:0x01ae, B:71:0x01c9, B:72:0x01ca, B:76:0x01d5, B:78:0x01db, B:21:0x006d), top: B:87:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01ae A[Catch: all -> 0x004e, TryCatch #1 {all -> 0x004e, blocks: (B:14:0x0047, B:35:0x00c8, B:37:0x00ce, B:39:0x00d8, B:41:0x00e4, B:43:0x00ee, B:48:0x0108, B:50:0x0116, B:53:0x0134, B:55:0x0154, B:54:0x014b, B:51:0x0120, B:59:0x0168, B:63:0x0184, B:64:0x0189, B:66:0x0190, B:70:0x01ae, B:71:0x01c9, B:72:0x01ca, B:76:0x01d5, B:78:0x01db, B:21:0x006d), top: B:87:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01ca A[Catch: all -> 0x004e, TryCatch #1 {all -> 0x004e, blocks: (B:14:0x0047, B:35:0x00c8, B:37:0x00ce, B:39:0x00d8, B:41:0x00e4, B:43:0x00ee, B:48:0x0108, B:50:0x0116, B:53:0x0134, B:55:0x0154, B:54:0x014b, B:51:0x0120, B:59:0x0168, B:63:0x0184, B:64:0x0189, B:66:0x0190, B:70:0x01ae, B:71:0x01c9, B:72:0x01ca, B:76:0x01d5, B:78:0x01db, B:21:0x006d), top: B:87:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01db A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #1 {all -> 0x004e, blocks: (B:14:0x0047, B:35:0x00c8, B:37:0x00ce, B:39:0x00d8, B:41:0x00e4, B:43:0x00ee, B:48:0x0108, B:50:0x0116, B:53:0x0134, B:55:0x0154, B:54:0x014b, B:51:0x0120, B:59:0x0168, B:63:0x0184, B:64:0x0189, B:66:0x0190, B:70:0x01ae, B:71:0x01c9, B:72:0x01ca, B:76:0x01d5, B:78:0x01db, B:21:0x006d), top: B:87:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:88:0x0189 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00aa, code lost:
    
        if (io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r0, 0, r2, 1, null) == r3) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01a5, code lost:
    
        if (io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r6, 0, r2, 1, null) == r3) goto L68;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x01ae, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x01eb: INVOKE (r14 I:java.lang.AutoCloseable), (r1 I:java.lang.Throwable) STATIC call: sm30.p(java.lang.AutoCloseable, java.lang.Throwable):void A[MD:(java.lang.AutoCloseable, java.lang.Throwable):void (m)] (LINE:492), block:B:83:0x01eb */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x01a5 -> B:69:0x01a8). Please report as a decompilation issue!!! */
    @io.ktor.utils.io.InternalAPI
    /* JADX INFO: renamed from: readUTF8LineTo-RRvyBJ8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m524readUTF8LineToRRvyBJ8(io.ktor.utils.io.ByteReadChannel r18, java.lang.Appendable r19, int r20, int r21, kotlin.coroutines.Continuation<? super java.lang.Boolean> r22) {
        /*
            Method dump skipped, instruction units count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.m524readUTF8LineToRRvyBJ8(io.ktor.utils.io.ByteReadChannel, java.lang.Appendable, int, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: readUTF8LineTo-RRvyBJ8$default, reason: not valid java name */
    public static /* synthetic */ Object m525readUTF8LineToRRvyBJ8$default(ByteReadChannel byteReadChannel, Appendable appendable, int i, int i2, Continuation continuation, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = Integer.MAX_VALUE;
        }
        if ((i3 & 4) != 0) {
            i2 = LineEndingMode.INSTANCE.m535getAnyf0jXZW8();
        }
        return m524readUTF8LineToRRvyBJ8(byteReadChannel, appendable, i, i2, continuation);
    }

    private static final void readUTF8LineTo_RRvyBJ8$checkLineEndingAllowed(int i, int i2) throws IOException {
        if (LineEndingMode.m528containslTjpP64(i, i2)) {
            return;
        }
        StringBuilder sb = new StringBuilder("Unexpected line ending ");
        sb.append((Object) LineEndingMode.m533toStringimpl(i2));
        String strM533toStringimpl = LineEndingMode.m533toStringimpl(i);
        sb.append(", while expected ");
        sb.append((Object) strM533toStringimpl);
        throw new IOException(sb.toString());
    }

    public static final Object readUntil(ByteReadChannel byteReadChannel, bs3 bs3Var, ByteWriteChannel byteWriteChannel, long j, boolean z, Continuation<? super Long> continuation) {
        return new ByteChannelScanner(byteReadChannel, bs3Var, byteWriteChannel, j).findNext$ktor_io(z, continuation);
    }

    public static /* synthetic */ Object readUntil$default(ByteReadChannel byteReadChannel, bs3 bs3Var, ByteWriteChannel byteWriteChannel, long j, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            j = Long.MAX_VALUE;
        }
        long j2 = j;
        if ((i & 8) != 0) {
            z = false;
        }
        return readUntil(byteReadChannel, bs3Var, byteWriteChannel, j2, z, continuation);
    }

    public static final ReaderJob reader(to6 to6Var, CoroutineContext coroutineContext, ByteChannel byteChannel, Function2<? super ReaderScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        to6Var.getClass();
        coroutineContext.getClass();
        byteChannel.getClass();
        function2.getClass();
        y1x y1xVarF0 = ln1.f0(to6Var, coroutineContext, null, new ByteReadChannelOperationsKt$reader$job$1(function2, byteChannel, null), 2);
        y1xVarF0.m(new ir3(byteChannel, (byte) 1));
        return new ReaderJob(CloseHookByteWriteChannelKt.onClose(byteChannel, new C04791(y1xVarF0, null)), y1xVarF0);
    }

    public static /* synthetic */ ReaderJob reader$default(to6 to6Var, CoroutineContext coroutineContext, boolean z, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = h.b;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        return reader(to6Var, coroutineContext, z, (Function2<? super ReaderScope, ? super Continuation<? super Unit>, ? extends Object>) function2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit reader$lambda$6$lambda$5(ByteChannel byteChannel, Throwable th) {
        if (th != null && !byteChannel.isClosedForRead()) {
            byteChannel.cancel(th);
        }
        return Unit.a;
    }

    @InternalAPI
    public static final void rethrowCloseCauseIfNeeded(ByteReadChannel byteReadChannel) throws Throwable {
        byteReadChannel.getClass();
        Throwable closedCause = byteReadChannel.getClosedCause();
        if (closedCause != null) {
            throw closedCause;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
    
        if (discard(r6, r7, r0) == r1) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object skipIfFound(io.ktor.utils.io.ByteReadChannel r6, defpackage.bs3 r7, kotlin.coroutines.Continuation<? super java.lang.Boolean> r8) {
        /*
            boolean r0 = r8 instanceof io.ktor.utils.io.ByteReadChannelOperationsKt.C04801
            if (r0 == 0) goto L13
            r0 = r8
            io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1 r0 = (io.ktor.utils.io.ByteReadChannelOperationsKt.C04801) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1 r0 = new io.ktor.utils.io.ByteReadChannelOperationsKt$skipIfFound$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3e
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            defpackage.hzg.W(r8)
            goto L68
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L31:
            java.lang.Object r6 = r0.L$1
            r7 = r6
            bs3 r7 = (defpackage.bs3) r7
            java.lang.Object r6 = r0.L$0
            io.ktor.utils.io.ByteReadChannel r6 = (io.ktor.utils.io.ByteReadChannel) r6
            defpackage.hzg.W(r8)
            goto L51
        L3e:
            defpackage.hzg.W(r8)
            byte[] r8 = r7.b
            int r8 = r8.length
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r5
            java.lang.Object r8 = peek(r6, r8, r0)
            if (r8 != r1) goto L51
            goto L67
        L51:
            boolean r8 = kotlin.jvm.internal.Intrinsics.f(r8, r7)
            if (r8 == 0) goto L6b
            byte[] r7 = r7.b
            int r7 = r7.length
            long r7 = (long) r7
            r0.L$0 = r3
            r0.L$1 = r3
            r0.label = r4
            java.lang.Object r6 = discard(r6, r7, r0)
            if (r6 != r1) goto L68
        L67:
            return r1
        L68:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L6b:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.skipIfFound(io.ktor.utils.io.ByteReadChannel, bs3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object toByteArray(ByteReadChannel byteReadChannel, Continuation<? super byte[]> continuation) throws Throwable {
        C04811 c04811;
        if (continuation instanceof C04811) {
            c04811 = (C04811) continuation;
            int i = c04811.label;
            if ((i & Level.ALL_INT) != 0) {
                c04811.label = i - Level.ALL_INT;
            } else {
                c04811 = new C04811(continuation);
            }
        } else {
            c04811 = new C04811(continuation);
        }
        Object buffer = c04811.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04811.label;
        if (i2 == 0) {
            hzg.W(buffer);
            c04811.label = 1;
            buffer = readBuffer(byteReadChannel, c04811);
            if (buffer == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(buffer);
        }
        return BuffersKt.readBytes$default((em3) buffer, 0, 1, null);
    }

    @InternalAPI
    public static final void rethrowCloseCauseIfNeeded(ByteWriteChannel byteWriteChannel) throws Throwable {
        byteWriteChannel.getClass();
        Throwable closedCause = byteWriteChannel.getClosedCause();
        if (closedCause != null) {
            throw closedCause;
        }
    }

    @InternalAPI
    public static final void rethrowCloseCauseIfNeeded(ByteChannel byteChannel) throws Throwable {
        byteChannel.getClass();
        Throwable closedCause = byteChannel.getClosedCause();
        if (closedCause != null) {
            throw closedCause;
        }
    }

    public static /* synthetic */ void getAvailableForRead$annotations(ByteReadChannel byteReadChannel) {
    }

    public static /* synthetic */ void getAvailableForWrite$annotations(ByteWriteChannel byteWriteChannel) {
    }

    public static final ReaderJob reader(to6 to6Var, CoroutineContext coroutineContext, boolean z, Function2<? super ReaderScope, ? super Continuation<? super Unit>, ? extends Object> function2) {
        to6Var.getClass();
        coroutineContext.getClass();
        function2.getClass();
        return reader(to6Var, coroutineContext, new ByteChannel(false, 1, null), function2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readBuffer(ByteReadChannel byteReadChannel, Continuation<? super em3> continuation) throws Throwable {
        C04651 c04651;
        em3 em3Var;
        if (continuation instanceof C04651) {
            c04651 = (C04651) continuation;
            int i = c04651.label;
            if ((i & Level.ALL_INT) != 0) {
                c04651.label = i - Level.ALL_INT;
            } else {
                c04651 = new C04651(continuation);
            }
        } else {
            c04651 = new C04651(continuation);
        }
        Object obj = c04651.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04651.label;
        if (i2 == 0) {
            hzg.W(obj);
            em3Var = new em3();
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            em3 em3Var2 = (em3) c04651.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) c04651.L$0;
            hzg.W(obj);
            em3Var = em3Var2;
            byteReadChannel = byteReadChannel2;
        }
        while (!byteReadChannel.isClosedForRead()) {
            em3Var.V(byteReadChannel.getReadBuffer());
            c04651.L$0 = byteReadChannel;
            c04651.L$1 = em3Var;
            c04651.label = 1;
            if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c04651, 1, null) == vo6Var) {
                return vo6Var;
            }
        }
        Throwable closedCause = byteReadChannel.getClosedCause();
        if (closedCause == null) {
            return em3Var;
        }
        throw closedCause;
    }

    public static final int readAvailable(ByteReadChannel byteReadChannel, int i, Function1<? super em3, Integer> function1) {
        byteReadChannel.getClass();
        function1.getClass();
        if (i <= 0) {
            k530.l("min should be positive");
            return 0;
        }
        if (i <= 1048576) {
            if (getAvailableForRead(byteReadChannel) < i) {
                return -1;
            }
            return ((Number) function1.invoke(byteReadChannel.getReadBuffer().getBuffer())).intValue();
        }
        wg3.l(d6e.h(i, "Min(", ") shouldn't be greater than 1048576"));
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readRemaining(ByteReadChannel byteReadChannel, Continuation<? super ssw> continuation) throws Throwable {
        C04741 c04741;
        zgw zgwVarBytePacketBuilder;
        if (continuation instanceof C04741) {
            c04741 = (C04741) continuation;
            int i = c04741.label;
            if ((i & Level.ALL_INT) != 0) {
                c04741.label = i - Level.ALL_INT;
            } else {
                c04741 = new C04741(continuation);
            }
        } else {
            c04741 = new C04741(continuation);
        }
        Object obj = c04741.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c04741.label;
        if (i2 == 0) {
            hzg.W(obj);
            zgwVarBytePacketBuilder = BytePacketBuilderKt.BytePacketBuilder();
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            zgw zgwVar = (zgw) c04741.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) c04741.L$0;
            hzg.W(obj);
            zgwVarBytePacketBuilder = zgwVar;
            byteReadChannel = byteReadChannel2;
        }
        while (!byteReadChannel.isClosedForRead()) {
            zgwVarBytePacketBuilder.V(byteReadChannel.getReadBuffer());
            c04741.L$0 = byteReadChannel;
            c04741.L$1 = zgwVarBytePacketBuilder;
            c04741.label = 1;
            if (ByteReadChannel.DefaultImpls.awaitContent$default(byteReadChannel, 0, c04741, 1, null) == vo6Var) {
                return vo6Var;
            }
        }
        rethrowCloseCauseIfNeeded(byteReadChannel);
        return zgwVarBytePacketBuilder.getBuffer();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0079 A[Catch: all -> 0x00a9, TRY_LEAVE, TryCatch #1 {all -> 0x00a9, blocks: (B:27:0x0073, B:29:0x0079), top: B:54:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a6, code lost:
    
        if (io.ktor.utils.io.ByteReadChannel.DefaultImpls.awaitContent$default(r11, 0, r1, 1, null) == r2) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [io.ktor.utils.io.ByteWriteChannel] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v5, types: [io.ktor.utils.io.ByteWriteChannel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a6 -> B:20:0x0052). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object copyTo(io.ktor.utils.io.ByteReadChannel r16, io.ktor.utils.io.ByteWriteChannel r17, kotlin.coroutines.Continuation<? super java.lang.Long> r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.ByteReadChannelOperationsKt.copyTo(io.ktor.utils.io.ByteReadChannel, io.ktor.utils.io.ByteWriteChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
