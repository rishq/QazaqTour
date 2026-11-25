package io.ktor.network.sockets;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import com.appsflyer.AppsFlyerProperties;
import defpackage.cls;
import defpackage.ct10;
import defpackage.hzg;
import defpackage.jm3;
import defpackage.k530;
import defpackage.lwx;
import defpackage.oo6;
import defpackage.pf8;
import defpackage.pi9;
import defpackage.to6;
import defpackage.vo6;
import defpackage.yk6;
import defpackage.yn8;
import io.ktor.network.selector.SelectInterest;
import io.ktor.network.selector.Selectable;
import io.ktor.network.selector.SelectorManager;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannelOperations_jvmKt;
import io.ktor.utils.io.WriterJob;
import io.ktor.utils.io.WriterScope;
import io.ktor.utils.io.pool.ObjectPool;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aM\u0010\u000f\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a?\u0010\u0011\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001c\u0010\u0015\u001a\u00020\u0014*\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b\u0015\u0010\u0016\u001a \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lto6;", "Lio/ktor/utils/io/ByteChannel;", AppsFlyerProperties.CHANNEL, "Ljava/nio/channels/ReadableByteChannel;", "nioChannel", "Lio/ktor/network/selector/Selectable;", "selectable", "Lio/ktor/network/selector/SelectorManager;", "selector", "Lio/ktor/utils/io/pool/ObjectPool;", "Ljava/nio/ByteBuffer;", "pool", "Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", "socketOptions", "Lio/ktor/utils/io/WriterJob;", "attachForReadingImpl", "(Lto6;Lio/ktor/utils/io/ByteChannel;Ljava/nio/channels/ReadableByteChannel;Lio/ktor/network/selector/Selectable;Lio/ktor/network/selector/SelectorManager;Lio/ktor/utils/io/pool/ObjectPool;Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;)Lio/ktor/utils/io/WriterJob;", "attachForReadingDirectImpl", "(Lto6;Lio/ktor/utils/io/ByteChannel;Ljava/nio/channels/ReadableByteChannel;Lio/ktor/network/selector/Selectable;Lio/ktor/network/selector/SelectorManager;Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;)Lio/ktor/utils/io/WriterJob;", "Lio/ktor/utils/io/ByteWriteChannel;", "", "readFrom", "(Lio/ktor/utils/io/ByteWriteChannel;Ljava/nio/channels/ReadableByteChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "selectForRead", "(Lio/ktor/network/selector/Selectable;Lio/ktor/network/selector/SelectorManager;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ktor-network"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CIOReaderKt {

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOReaderKt$attachForReadingDirectImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.network.sockets.CIOReaderKt$attachForReadingDirectImpl$1", f = "CIOReader.kt", l = {SyslogConstants.LOG_NTP, 105, 108, 109, SyslogConstants.LOG_NTP, 105, 108, 109}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements Function2<WriterScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteChannel $channel;
        final /* synthetic */ ReadableByteChannel $nioChannel;
        final /* synthetic */ Selectable $selectable;
        final /* synthetic */ SelectorManager $selector;
        final /* synthetic */ SocketOptions.TCPClientSocketOptions $socketOptions;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Selectable selectable, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, SelectorManager selectorManager, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$selectable = selectable;
            this.$socketOptions = tCPClientSocketOptions;
            this.$channel = byteChannel;
            this.$nioChannel = readableByteChannel;
            this.$selector = selectorManager;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$selectable, this.$socketOptions, this.$channel, this.$nioChannel, this.$selector, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(writerScope, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:58:0x017b A[Catch: all -> 0x00a0, PHI: r1 r4 r5 r6 r7
  0x017b: PHI (r1v19 io.ktor.network.selector.SelectorManager) = 
  (r1v5 io.ktor.network.selector.SelectorManager)
  (r1v17 io.ktor.network.selector.SelectorManager)
  (r1v20 io.ktor.network.selector.SelectorManager)
 binds: [B:29:0x00d1, B:65:0x01ab, B:56:0x0177] A[DONT_GENERATE, DONT_INLINE]
  0x017b: PHI (r4v19 io.ktor.network.selector.Selectable) = 
  (r4v5 io.ktor.network.selector.Selectable)
  (r4v17 io.ktor.network.selector.Selectable)
  (r4v20 io.ktor.network.selector.Selectable)
 binds: [B:29:0x00d1, B:65:0x01ab, B:56:0x0177] A[DONT_GENERATE, DONT_INLINE]
  0x017b: PHI (r5v20 java.nio.channels.ReadableByteChannel) = 
  (r5v6 java.nio.channels.ReadableByteChannel)
  (r5v18 java.nio.channels.ReadableByteChannel)
  (r5v21 java.nio.channels.ReadableByteChannel)
 binds: [B:29:0x00d1, B:65:0x01ab, B:56:0x0177] A[DONT_GENERATE, DONT_INLINE]
  0x017b: PHI (r6v18 io.ktor.utils.io.ByteChannel) = (r6v4 io.ktor.utils.io.ByteChannel), (r6v16 io.ktor.utils.io.ByteChannel), (r6v19 io.ktor.utils.io.ByteChannel) binds: [B:29:0x00d1, B:65:0x01ab, B:56:0x0177] A[DONT_GENERATE, DONT_INLINE]
  0x017b: PHI (r7v19 io.ktor.network.util.Timeout) = (r7v5 io.ktor.network.util.Timeout), (r7v17 io.ktor.network.util.Timeout), (r7v20 io.ktor.network.util.Timeout) binds: [B:29:0x00d1, B:65:0x01ab, B:56:0x0177] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x00a0, blocks: (B:88:0x022a, B:43:0x0129, B:45:0x0131, B:47:0x013b, B:51:0x0158, B:53:0x0160, B:55:0x0166, B:58:0x017b, B:61:0x0190, B:64:0x01a5, B:67:0x01af, B:92:0x0236, B:93:0x0239, B:95:0x0241, B:105:0x0266, B:89:0x0230, B:90:0x0233, B:21:0x009b, B:26:0x00b8, B:29:0x00d1, B:32:0x00ea, B:35:0x00f7, B:37:0x0103, B:40:0x0110, B:7:0x0027, B:85:0x0220, B:79:0x01f3, B:82:0x0209, B:87:0x0228, B:68:0x01b2, B:72:0x01cf, B:74:0x01d7, B:76:0x01dd, B:12:0x0048, B:15:0x0065, B:18:0x0082), top: B:116:0x0006, inners: #3 }] */
        /* JADX WARN: Code duplicated, block: B:60:0x018e  */
        /* JADX WARN: Code duplicated, block: B:61:0x0190 A[Catch: all -> 0x00a0, PHI: r1 r4 r5 r6 r7
  0x0190: PHI (r1v18 io.ktor.network.selector.SelectorManager) = (r1v7 io.ktor.network.selector.SelectorManager), (r1v19 io.ktor.network.selector.SelectorManager) binds: [B:26:0x00b8, B:59:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x0190: PHI (r4v18 io.ktor.network.selector.Selectable) = (r4v7 io.ktor.network.selector.Selectable), (r4v19 io.ktor.network.selector.Selectable) binds: [B:26:0x00b8, B:59:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x0190: PHI (r5v19 java.nio.channels.ReadableByteChannel) = (r5v8 java.nio.channels.ReadableByteChannel), (r5v20 java.nio.channels.ReadableByteChannel) binds: [B:26:0x00b8, B:59:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x0190: PHI (r6v17 io.ktor.utils.io.ByteChannel) = (r6v6 io.ktor.utils.io.ByteChannel), (r6v18 io.ktor.utils.io.ByteChannel) binds: [B:26:0x00b8, B:59:0x018c] A[DONT_GENERATE, DONT_INLINE]
  0x0190: PHI (r7v18 io.ktor.network.util.Timeout) = (r7v7 io.ktor.network.util.Timeout), (r7v19 io.ktor.network.util.Timeout) binds: [B:26:0x00b8, B:59:0x018c] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x00a0, blocks: (B:88:0x022a, B:43:0x0129, B:45:0x0131, B:47:0x013b, B:51:0x0158, B:53:0x0160, B:55:0x0166, B:58:0x017b, B:61:0x0190, B:64:0x01a5, B:67:0x01af, B:92:0x0236, B:93:0x0239, B:95:0x0241, B:105:0x0266, B:89:0x0230, B:90:0x0233, B:21:0x009b, B:26:0x00b8, B:29:0x00d1, B:32:0x00ea, B:35:0x00f7, B:37:0x0103, B:40:0x0110, B:7:0x0027, B:85:0x0220, B:79:0x01f3, B:82:0x0209, B:87:0x0228, B:68:0x01b2, B:72:0x01cf, B:74:0x01d7, B:76:0x01dd, B:12:0x0048, B:15:0x0065, B:18:0x0082), top: B:116:0x0006, inners: #3 }] */
        /* JADX WARN: Code duplicated, block: B:63:0x01a3  */
        /* JADX WARN: Code duplicated, block: B:64:0x01a5 A[Catch: all -> 0x00a0, PHI: r1 r4 r5 r6 r7 r14
  0x01a5: PHI (r1v17 io.ktor.network.selector.SelectorManager) = (r1v9 io.ktor.network.selector.SelectorManager), (r1v18 io.ktor.network.selector.SelectorManager) binds: [B:21:0x009b, B:62:0x01a1] A[DONT_GENERATE, DONT_INLINE]
  0x01a5: PHI (r4v17 io.ktor.network.selector.Selectable) = (r4v9 io.ktor.network.selector.Selectable), (r4v18 io.ktor.network.selector.Selectable) binds: [B:21:0x009b, B:62:0x01a1] A[DONT_GENERATE, DONT_INLINE]
  0x01a5: PHI (r5v18 java.nio.channels.ReadableByteChannel) = (r5v10 java.nio.channels.ReadableByteChannel), (r5v19 java.nio.channels.ReadableByteChannel) binds: [B:21:0x009b, B:62:0x01a1] A[DONT_GENERATE, DONT_INLINE]
  0x01a5: PHI (r6v16 io.ktor.utils.io.ByteChannel) = (r6v8 io.ktor.utils.io.ByteChannel), (r6v17 io.ktor.utils.io.ByteChannel) binds: [B:21:0x009b, B:62:0x01a1] A[DONT_GENERATE, DONT_INLINE]
  0x01a5: PHI (r7v17 io.ktor.network.util.Timeout) = (r7v9 io.ktor.network.util.Timeout), (r7v18 io.ktor.network.util.Timeout) binds: [B:21:0x009b, B:62:0x01a1] A[DONT_GENERATE, DONT_INLINE]
  0x01a5: PHI (r14v19 java.lang.Object) = (r14v0 java.lang.Object), (r14v23 java.lang.Object) binds: [B:21:0x009b, B:62:0x01a1] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x00a0, blocks: (B:88:0x022a, B:43:0x0129, B:45:0x0131, B:47:0x013b, B:51:0x0158, B:53:0x0160, B:55:0x0166, B:58:0x017b, B:61:0x0190, B:64:0x01a5, B:67:0x01af, B:92:0x0236, B:93:0x0239, B:95:0x0241, B:105:0x0266, B:89:0x0230, B:90:0x0233, B:21:0x009b, B:26:0x00b8, B:29:0x00d1, B:32:0x00ea, B:35:0x00f7, B:37:0x0103, B:40:0x0110, B:7:0x0027, B:85:0x0220, B:79:0x01f3, B:82:0x0209, B:87:0x0228, B:68:0x01b2, B:72:0x01cf, B:74:0x01d7, B:76:0x01dd, B:12:0x0048, B:15:0x0065, B:18:0x0082), top: B:116:0x0006, inners: #3 }] */
        /* JADX WARN: Code duplicated, block: B:66:0x01ad  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:0x0160 -> B:43:0x0129). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0164 -> B:43:0x0129). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:65:0x01ab -> B:58:0x017b). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01ad -> B:43:0x0129). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:74:0x01d7 -> B:87:0x0228). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x01db -> B:87:0x0228). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x021d -> B:85:0x0220). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.x23
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 668
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOReaderKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOReaderKt$attachForReadingImpl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.network.sockets.CIOReaderKt$attachForReadingImpl$1", f = "CIOReader.kt", l = {ct10.PHONENUMBER_FIELD_NUMBER, 44, ct10.PHONENUMBER_FIELD_NUMBER, 44, 55}, m = "invokeSuspend")
    public static final class C03961 extends lwx implements Function2<WriterScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteBuffer $buffer;
        final /* synthetic */ ByteChannel $channel;
        final /* synthetic */ ReadableByteChannel $nioChannel;
        final /* synthetic */ ObjectPool<ByteBuffer> $pool;
        final /* synthetic */ Selectable $selectable;
        final /* synthetic */ SelectorManager $selector;
        final /* synthetic */ SocketOptions.TCPClientSocketOptions $socketOptions;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03961(SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, ByteChannel byteChannel, Selectable selectable, ByteBuffer byteBuffer, ObjectPool<ByteBuffer> objectPool, ReadableByteChannel readableByteChannel, SelectorManager selectorManager, Continuation<? super C03961> continuation) {
            super(2, continuation);
            this.$socketOptions = tCPClientSocketOptions;
            this.$channel = byteChannel;
            this.$selectable = selectable;
            this.$buffer = byteBuffer;
            this.$pool = objectPool;
            this.$nioChannel = readableByteChannel;
            this.$selector = selectorManager;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C03961 c03961 = new C03961(this.$socketOptions, this.$channel, this.$selectable, this.$buffer, this.$pool, this.$nioChannel, this.$selector, continuation);
            c03961.L$0 = obj;
            return c03961;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((C03961) create(writerScope, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:105:0x01e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:55:0x0163 A[Catch: all -> 0x004f, PHI: r2 r9 r10 r11 r12 r13 r14 r15
  0x0163: PHI (r2v18 io.ktor.network.util.Timeout) = (r2v14 io.ktor.network.util.Timeout), (r2v28 io.ktor.network.util.Timeout) binds: [B:66:0x01c4, B:54:0x0160] A[DONT_GENERATE, DONT_INLINE]
  0x0163: PHI (r9v6 cls) = (r9v2 cls), (r9v18 cls) binds: [B:66:0x01c4, B:54:0x0160] A[DONT_GENERATE, DONT_INLINE]
  0x0163: PHI (r10v6 java.nio.channels.ReadableByteChannel) = (r10v2 java.nio.channels.ReadableByteChannel), (r10v15 java.nio.channels.ReadableByteChannel) binds: [B:66:0x01c4, B:54:0x0160] A[DONT_GENERATE, DONT_INLINE]
  0x0163: PHI (r11v4 java.nio.ByteBuffer) = (r11v1 java.nio.ByteBuffer), (r11v9 java.nio.ByteBuffer) binds: [B:66:0x01c4, B:54:0x0160] A[DONT_GENERATE, DONT_INLINE]
  0x0163: PHI (r12v4 io.ktor.utils.io.ByteChannel) = (r12v0 io.ktor.utils.io.ByteChannel), (r12v12 io.ktor.utils.io.ByteChannel) binds: [B:66:0x01c4, B:54:0x0160] A[DONT_GENERATE, DONT_INLINE]
  0x0163: PHI (r13v5 io.ktor.network.util.Timeout) = (r13v2 io.ktor.network.util.Timeout), (r13v13 io.ktor.network.util.Timeout) binds: [B:66:0x01c4, B:54:0x0160] A[DONT_GENERATE, DONT_INLINE]
  0x0163: PHI (r14v5 io.ktor.network.selector.Selectable) = (r14v1 io.ktor.network.selector.Selectable), (r14v14 io.ktor.network.selector.Selectable) binds: [B:66:0x01c4, B:54:0x0160] A[DONT_GENERATE, DONT_INLINE]
  0x0163: PHI (r15v5 io.ktor.network.selector.SelectorManager) = (r15v1 io.ktor.network.selector.SelectorManager), (r15v12 io.ktor.network.selector.SelectorManager) binds: [B:66:0x01c4, B:54:0x0160] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #2 {all -> 0x004f, blocks: (B:55:0x0163, B:57:0x016b, B:61:0x0194, B:65:0x01c2, B:67:0x01c6, B:17:0x004a, B:22:0x0072), top: B:99:0x000c, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:57:0x016b A[Catch: all -> 0x004f, TryCatch #2 {all -> 0x004f, blocks: (B:55:0x0163, B:57:0x016b, B:61:0x0194, B:65:0x01c2, B:67:0x01c6, B:17:0x004a, B:22:0x0072), top: B:99:0x000c, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:59:0x0183  */
        /* JADX WARN: Code duplicated, block: B:60:0x0185  */
        /* JADX WARN: Code duplicated, block: B:63:0x01b1  */
        /* JADX WARN: Code duplicated, block: B:64:0x01b3 A[PHI: r2 r9 r10 r11 r12 r13 r14 r15
  0x01b3: PHI (r2v15 io.ktor.network.selector.SelectorManager) = (r2v17 io.ktor.network.selector.SelectorManager), (r2v37 io.ktor.network.selector.SelectorManager) binds: [B:62:0x01af, B:17:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x01b3: PHI (r9v3 io.ktor.network.selector.Selectable) = (r9v5 io.ktor.network.selector.Selectable), (r9v26 io.ktor.network.selector.Selectable) binds: [B:62:0x01af, B:17:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x01b3: PHI (r10v3 io.ktor.utils.io.ByteChannel) = (r10v5 io.ktor.utils.io.ByteChannel), (r10v23 io.ktor.utils.io.ByteChannel) binds: [B:62:0x01af, B:17:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x01b3: PHI (r11v2 java.nio.ByteBuffer) = (r11v3 java.nio.ByteBuffer), (r11v17 java.nio.ByteBuffer) binds: [B:62:0x01af, B:17:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x01b3: PHI (r12v1 java.nio.channels.ReadableByteChannel) = (r12v3 java.nio.channels.ReadableByteChannel), (r12v20 java.nio.channels.ReadableByteChannel) binds: [B:62:0x01af, B:17:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x01b3: PHI (r13v3 io.ktor.network.util.Timeout) = (r13v4 io.ktor.network.util.Timeout), (r13v21 io.ktor.network.util.Timeout) binds: [B:62:0x01af, B:17:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x01b3: PHI (r14v2 cls) = (r14v4 cls), (r14v22 cls) binds: [B:62:0x01af, B:17:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x01b3: PHI (r15v2 io.ktor.network.util.Timeout) = (r15v4 io.ktor.network.util.Timeout), (r15v16 io.ktor.network.util.Timeout) binds: [B:62:0x01af, B:17:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:67:0x01c6 A[Catch: all -> 0x004f, TRY_LEAVE, TryCatch #2 {all -> 0x004f, blocks: (B:55:0x0163, B:57:0x016b, B:61:0x0194, B:65:0x01c2, B:67:0x01c6, B:17:0x004a, B:22:0x0072), top: B:99:0x000c, outer: #0 }] */
        /* JADX WARN: Code duplicated, block: B:71:0x01d0 A[Catch: all -> 0x0021, TryCatch #0 {all -> 0x0021, blocks: (B:10:0x001c, B:86:0x022b, B:38:0x00eb, B:40:0x00fc, B:42:0x0104, B:46:0x012b, B:50:0x0157, B:69:0x01cb, B:71:0x01d0, B:73:0x01d7, B:83:0x0201, B:53:0x015d, B:68:0x01c8, B:87:0x0233, B:88:0x0236, B:25:0x0093, B:28:0x00b4, B:31:0x00c1, B:33:0x00c5, B:36:0x00d2, B:55:0x0163, B:57:0x016b, B:61:0x0194, B:65:0x01c2, B:67:0x01c6, B:17:0x004a, B:22:0x0072), top: B:99:0x000c, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:73:0x01d7 A[Catch: all -> 0x0021, TRY_LEAVE, TryCatch #0 {all -> 0x0021, blocks: (B:10:0x001c, B:86:0x022b, B:38:0x00eb, B:40:0x00fc, B:42:0x0104, B:46:0x012b, B:50:0x0157, B:69:0x01cb, B:71:0x01d0, B:73:0x01d7, B:83:0x0201, B:53:0x015d, B:68:0x01c8, B:87:0x0233, B:88:0x0236, B:25:0x0093, B:28:0x00b4, B:31:0x00c1, B:33:0x00c5, B:36:0x00d2, B:55:0x0163, B:57:0x016b, B:61:0x0194, B:65:0x01c2, B:67:0x01c6, B:17:0x004a, B:22:0x0072), top: B:99:0x000c, inners: #2 }] */
        /* JADX WARN: Code duplicated, block: B:79:0x01ef A[Catch: ClosedChannelException -> 0x01fe, TRY_ENTER, TryCatch #3 {ClosedChannelException -> 0x01fe, blocks: (B:76:0x01e7, B:79:0x01ef, B:80:0x01f5), top: B:105:0x01e7 }] */
        /* JADX WARN: Code duplicated, block: B:80:0x01f5 A[Catch: ClosedChannelException -> 0x01fe, TRY_LEAVE, TryCatch #3 {ClosedChannelException -> 0x01fe, blocks: (B:76:0x01e7, B:79:0x01ef, B:80:0x01f5), top: B:105:0x01e7 }] */
        /* JADX WARN: Code duplicated, block: B:83:0x0201 A[Catch: all -> 0x0021, TRY_ENTER, TryCatch #0 {all -> 0x0021, blocks: (B:10:0x001c, B:86:0x022b, B:38:0x00eb, B:40:0x00fc, B:42:0x0104, B:46:0x012b, B:50:0x0157, B:69:0x01cb, B:71:0x01d0, B:73:0x01d7, B:83:0x0201, B:53:0x015d, B:68:0x01c8, B:87:0x0233, B:88:0x0236, B:25:0x0093, B:28:0x00b4, B:31:0x00c1, B:33:0x00c5, B:36:0x00d2, B:55:0x0163, B:57:0x016b, B:61:0x0194, B:65:0x01c2, B:67:0x01c6, B:17:0x004a, B:22:0x0072), top: B:99:0x000c, inners: #2 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0159 -> B:40:0x00fc). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x01c4 -> B:55:0x0163). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x0228 -> B:86:0x022b). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.x23
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 604
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOReaderKt.C03961.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOReaderKt$readFrom$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.network.sockets.CIOReaderKt", f = "CIOReader.kt", l = {133}, m = "readFrom")
    public static final class C03971 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03971(Continuation<? super C03971> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return CIOReaderKt.readFrom(null, null, this);
        }
    }

    public static final WriterJob attachForReadingDirectImpl(to6 to6Var, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, Selectable selectable, SelectorManager selectorManager, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        to6Var.getClass();
        byteChannel.getClass();
        readableByteChannel.getClass();
        selectable.getClass();
        selectorManager.getClass();
        pi9 pi9Var = pi9.a;
        return ByteWriteChannelOperationsKt.writer(to6Var, yn8.b.plus(new oo6("cio-from-nio-reader")), byteChannel, new AnonymousClass1(selectable, tCPClientSocketOptions, byteChannel, readableByteChannel, selectorManager, null));
    }

    public static /* synthetic */ WriterJob attachForReadingDirectImpl$default(to6 to6Var, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, Selectable selectable, SelectorManager selectorManager, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, int i, Object obj) {
        if ((i & 16) != 0) {
            tCPClientSocketOptions = null;
        }
        return attachForReadingDirectImpl(to6Var, byteChannel, readableByteChannel, selectable, selectorManager, tCPClientSocketOptions);
    }

    public static final WriterJob attachForReadingImpl(to6 to6Var, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, Selectable selectable, SelectorManager selectorManager, ObjectPool<ByteBuffer> objectPool, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        to6Var.getClass();
        byteChannel.getClass();
        readableByteChannel.getClass();
        selectable.getClass();
        selectorManager.getClass();
        objectPool.getClass();
        ByteBuffer byteBufferBorrow = objectPool.borrow();
        pi9 pi9Var = pi9.a;
        return ByteWriteChannelOperationsKt.writer(to6Var, yn8.b.plus(new oo6("cio-from-nio-reader")), byteChannel, new C03961(tCPClientSocketOptions, byteChannel, selectable, byteBufferBorrow, objectPool, readableByteChannel, selectorManager, null));
    }

    public static /* synthetic */ WriterJob attachForReadingImpl$default(to6 to6Var, ByteChannel byteChannel, ReadableByteChannel readableByteChannel, Selectable selectable, SelectorManager selectorManager, ObjectPool objectPool, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, int i, Object obj) {
        if ((i & 32) != 0) {
            tCPClientSocketOptions = null;
        }
        return attachForReadingImpl(to6Var, byteChannel, readableByteChannel, selectable, selectorManager, objectPool, tCPClientSocketOptions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object readFrom(ByteWriteChannel byteWriteChannel, ReadableByteChannel readableByteChannel, Continuation<? super Integer> continuation) {
        C03971 c03971;
        cls clsVar;
        if (continuation instanceof C03971) {
            c03971 = (C03971) continuation;
            int i = c03971.label;
            if ((i & Level.ALL_INT) != 0) {
                c03971.label = i - Level.ALL_INT;
            } else {
                c03971 = new C03971(continuation);
            }
        } else {
            c03971 = new C03971(continuation);
        }
        C03971 c03972 = c03971;
        Object obj = c03972.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c03972.label;
        byte b = 1;
        if (i2 == 0) {
            hzg.W(obj);
            cls clsVar2 = new cls();
            jm3 jm3Var = new jm3(clsVar2, readableByteChannel, b);
            c03972.L$0 = clsVar2;
            c03972.label = 1;
            if (ByteWriteChannelOperations_jvmKt.write$default(byteWriteChannel, 0, jm3Var, c03972, 1, null) == vo6Var) {
                return vo6Var;
            }
            clsVar = clsVar2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            clsVar = (cls) c03972.L$0;
            hzg.W(obj);
        }
        return new Integer(clsVar.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit readFrom$lambda$0(cls clsVar, ReadableByteChannel readableByteChannel, ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        clsVar.b = readableByteChannel.read(byteBuffer);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object selectForRead(Selectable selectable, SelectorManager selectorManager, Continuation<? super Unit> continuation) {
        SelectInterest selectInterest = SelectInterest.READ;
        selectable.interestOp(selectInterest, true);
        Object objSelect = selectorManager.select(selectable, selectInterest, continuation);
        return objSelect == vo6.COROUTINE_SUSPENDED ? objSelect : Unit.a;
    }
}
