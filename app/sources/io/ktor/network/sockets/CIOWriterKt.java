package io.ktor.network.sockets;

import com.appsflyer.AppsFlyerProperties;
import defpackage.cls;
import defpackage.ct10;
import defpackage.lwx;
import defpackage.oo6;
import defpackage.pf8;
import defpackage.pi9;
import defpackage.to6;
import defpackage.yn8;
import io.ktor.network.selector.Selectable;
import io.ktor.network.selector.SelectorManager;
import io.ktor.network.util.Timeout;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ReaderJob;
import io.ktor.utils.io.ReaderScope;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lto6;", "Lio/ktor/utils/io/ByteChannel;", AppsFlyerProperties.CHANNEL, "Ljava/nio/channels/WritableByteChannel;", "nioChannel", "Lio/ktor/network/selector/Selectable;", "selectable", "Lio/ktor/network/selector/SelectorManager;", "selector", "Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", "socketOptions", "Lio/ktor/utils/io/ReaderJob;", "attachForWritingDirectImpl", "(Lto6;Lio/ktor/utils/io/ByteChannel;Ljava/nio/channels/WritableByteChannel;Lio/ktor/network/selector/Selectable;Lio/ktor/network/selector/SelectorManager;Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;)Lio/ktor/utils/io/ReaderJob;", "ktor-network"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CIOWriterKt {

    /* JADX INFO: renamed from: io.ktor.network.sockets.CIOWriterKt$attachForWritingDirectImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/ReaderScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.network.sockets.CIOWriterKt$attachForWritingDirectImpl$1", f = "CIOWriter.kt", l = {ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER, 75, 79, 50}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements Function2<ReaderScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ByteChannel $channel;
        final /* synthetic */ WritableByteChannel $nioChannel;
        final /* synthetic */ Selectable $selectable;
        final /* synthetic */ SelectorManager $selector;
        final /* synthetic */ SocketOptions.TCPClientSocketOptions $socketOptions;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Selectable selectable, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, ByteChannel byteChannel, SelectorManager selectorManager, WritableByteChannel writableByteChannel, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$selectable = selectable;
            this.$socketOptions = tCPClientSocketOptions;
            this.$channel = byteChannel;
            this.$selector = selectorManager;
            this.$nioChannel = writableByteChannel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(Timeout timeout, cls clsVar, WritableByteChannel writableByteChannel, ByteBuffer byteBuffer) {
            while (byteBuffer.hasRemaining()) {
                if (timeout == null) {
                    do {
                        clsVar.b = writableByteChannel.write(byteBuffer);
                        if (!byteBuffer.hasRemaining()) {
                            break;
                        }
                    } while (clsVar.b > 0);
                } else {
                    timeout.start();
                    do {
                        try {
                            clsVar.b = writableByteChannel.write(byteBuffer);
                            if (!byteBuffer.hasRemaining()) {
                                break;
                            }
                        } catch (Throwable th) {
                            timeout.stop();
                            throw th;
                        }
                    } while (clsVar.b > 0);
                    Unit unit = Unit.a;
                    timeout.stop();
                }
            }
            return Unit.a;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$selectable, this.$socketOptions, this.$channel, this.$selector, this.$nioChannel, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ReaderScope readerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(readerScope, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00b1 A[Catch: all -> 0x001f, TryCatch #2 {all -> 0x001f, blocks: (B:10:0x001a, B:34:0x00a9, B:36:0x00b1, B:38:0x00b9, B:41:0x00cc, B:45:0x00f0, B:47:0x00f8, B:48:0x0101, B:50:0x0105, B:53:0x0121, B:54:0x0148, B:56:0x014b, B:17:0x0038, B:19:0x0045, B:22:0x0061, B:26:0x007f, B:28:0x0083, B:31:0x0090), top: B:82:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:38:0x00b9 A[Catch: all -> 0x001f, TryCatch #2 {all -> 0x001f, blocks: (B:10:0x001a, B:34:0x00a9, B:36:0x00b1, B:38:0x00b9, B:41:0x00cc, B:45:0x00f0, B:47:0x00f8, B:48:0x0101, B:50:0x0105, B:53:0x0121, B:54:0x0148, B:56:0x014b, B:17:0x0038, B:19:0x0045, B:22:0x0061, B:26:0x007f, B:28:0x0083, B:31:0x0090), top: B:82:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:43:0x00ec A[EDGE_INSN: B:43:0x00ec->B:52:0x0120 BREAK  A[LOOP:0: B:34:0x00a9->B:87:?]] */
        /* JADX WARN: Code duplicated, block: B:44:0x00ed  */
        /* JADX WARN: Code duplicated, block: B:47:0x00f8 A[Catch: all -> 0x001f, TryCatch #2 {all -> 0x001f, blocks: (B:10:0x001a, B:34:0x00a9, B:36:0x00b1, B:38:0x00b9, B:41:0x00cc, B:45:0x00f0, B:47:0x00f8, B:48:0x0101, B:50:0x0105, B:53:0x0121, B:54:0x0148, B:56:0x014b, B:17:0x0038, B:19:0x0045, B:22:0x0061, B:26:0x007f, B:28:0x0083, B:31:0x0090), top: B:82:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:50:0x0105 A[Catch: all -> 0x001f, TryCatch #2 {all -> 0x001f, blocks: (B:10:0x001a, B:34:0x00a9, B:36:0x00b1, B:38:0x00b9, B:41:0x00cc, B:45:0x00f0, B:47:0x00f8, B:48:0x0101, B:50:0x0105, B:53:0x0121, B:54:0x0148, B:56:0x014b, B:17:0x0038, B:19:0x0045, B:22:0x0061, B:26:0x007f, B:28:0x0083, B:31:0x0090), top: B:82:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:56:0x014b A[Catch: all -> 0x001f, TRY_LEAVE, TryCatch #2 {all -> 0x001f, blocks: (B:10:0x001a, B:34:0x00a9, B:36:0x00b1, B:38:0x00b9, B:41:0x00cc, B:45:0x00f0, B:47:0x00f8, B:48:0x0101, B:50:0x0105, B:53:0x0121, B:54:0x0148, B:56:0x014b, B:17:0x0038, B:19:0x0045, B:22:0x0061, B:26:0x007f, B:28:0x0083, B:31:0x0090), top: B:82:0x000b }] */
        /* JADX WARN: Code duplicated, block: B:62:0x0163 A[Catch: ClosedChannelException -> 0x0172, TRY_ENTER, TryCatch #1 {ClosedChannelException -> 0x0172, blocks: (B:59:0x015b, B:62:0x0163, B:63:0x0169), top: B:80:0x015b }] */
        /* JADX WARN: Code duplicated, block: B:63:0x0169 A[Catch: ClosedChannelException -> 0x0172, TRY_LEAVE, TryCatch #1 {ClosedChannelException -> 0x0172, blocks: (B:59:0x015b, B:62:0x0163, B:63:0x0169), top: B:80:0x015b }] */
        /* JADX WARN: Code duplicated, block: B:80:0x015b A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:83:0x0149 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:84:0x00cc A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:86:? A[PHI: r11
  PHI (r11v3 io.ktor.network.util.Timeout) = (r11v0 io.ktor.network.util.Timeout), (r11v0 io.ktor.network.util.Timeout), (r11v5 io.ktor.network.util.Timeout) binds: [B:49:0x0103, B:51:0x011e, B:33:0x00a8] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0103 -> B:34:0x00a9). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x011e -> B:34:0x00a9). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.x23
        public final java.lang.Object invokeSuspend(java.lang.Object r17) {
            /*
                Method dump skipped, instruction units count: 410
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.CIOWriterKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final ReaderJob attachForWritingDirectImpl(to6 to6Var, ByteChannel byteChannel, WritableByteChannel writableByteChannel, Selectable selectable, SelectorManager selectorManager, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
        to6Var.getClass();
        byteChannel.getClass();
        writableByteChannel.getClass();
        selectable.getClass();
        selectorManager.getClass();
        pi9 pi9Var = pi9.a;
        return ByteReadChannelOperationsKt.reader(to6Var, yn8.b.plus(new oo6("cio-to-nio-writer")), byteChannel, new AnonymousClass1(selectable, tCPClientSocketOptions, byteChannel, selectorManager, writableByteChannel, null));
    }

    public static /* synthetic */ ReaderJob attachForWritingDirectImpl$default(to6 to6Var, ByteChannel byteChannel, WritableByteChannel writableByteChannel, Selectable selectable, SelectorManager selectorManager, SocketOptions.TCPClientSocketOptions tCPClientSocketOptions, int i, Object obj) {
        if ((i & 16) != 0) {
            tCPClientSocketOptions = null;
        }
        return attachForWritingDirectImpl(to6Var, byteChannel, writableByteChannel, selectable, selectorManager, tCPClientSocketOptions);
    }
}
