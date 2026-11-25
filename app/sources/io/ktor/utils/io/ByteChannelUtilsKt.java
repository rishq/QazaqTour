package io.ktor.utils.io;

import defpackage.ir3;
import defpackage.m7h;
import kotlin.Metadata;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u0007¨\u0006\b"}, d2 = {"Lio/ktor/utils/io/ByteChannel;", "Lm7h;", "job", "", "attachJob", "(Lio/ktor/utils/io/ByteChannel;Lm7h;)V", "Lio/ktor/utils/io/ChannelJob;", "(Lio/ktor/utils/io/ByteChannel;Lio/ktor/utils/io/ChannelJob;)V", "ktor-io"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ByteChannelUtilsKt {
    public static final void attachJob(ByteChannel byteChannel, m7h m7hVar) {
        byteChannel.getClass();
        m7hVar.getClass();
        m7hVar.m(new ir3(byteChannel, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit attachJob$lambda$0(ByteChannel byteChannel, Throwable th) {
        if (th != null) {
            byteChannel.cancel(th);
        }
        return Unit.a;
    }

    public static final void attachJob(ByteChannel byteChannel, ChannelJob channelJob) {
        byteChannel.getClass();
        channelJob.getClass();
        attachJob(byteChannel, channelJob.getJob());
    }
}
