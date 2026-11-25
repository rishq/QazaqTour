package io.ktor.utils.io.jvm.nio;

import ch.qos.logback.core.CoreConstants;
import defpackage.nzr;
import defpackage.pi9;
import defpackage.yn8;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.jvm.javaio.RawSourceChannel;
import java.nio.channels.ReadableByteChannel;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Ljava/nio/channels/ReadableByteChannel;", "Lkotlin/coroutines/CoroutineContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lio/ktor/utils/io/ByteReadChannel;", "toByteReadChannel", "(Ljava/nio/channels/ReadableByteChannel;Lkotlin/coroutines/CoroutineContext;)Lio/ktor/utils/io/ByteReadChannel;", "Lnzr;", "asSource", "(Ljava/nio/channels/ReadableByteChannel;)Lnzr;", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ReadingKt {
    public static final nzr asSource(ReadableByteChannel readableByteChannel) {
        readableByteChannel.getClass();
        return new ReadableByteChannelSource(readableByteChannel);
    }

    public static final ByteReadChannel toByteReadChannel(ReadableByteChannel readableByteChannel, CoroutineContext coroutineContext) {
        readableByteChannel.getClass();
        coroutineContext.getClass();
        return new RawSourceChannel(asSource(readableByteChannel), coroutineContext);
    }

    public static ByteReadChannel toByteReadChannel$default(ReadableByteChannel readableByteChannel, CoroutineContext coroutineContext, int i, Object obj) {
        if ((i & 1) != 0) {
            pi9 pi9Var = pi9.a;
            coroutineContext = yn8.b;
        }
        return toByteReadChannel(readableByteChannel, coroutineContext);
    }
}
