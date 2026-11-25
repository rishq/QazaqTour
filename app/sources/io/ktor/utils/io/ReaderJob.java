package io.ktor.utils.io;

import com.appsflyer.AppsFlyerProperties;
import defpackage.m7h;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/ktor/utils/io/ReaderJob;", "Lio/ktor/utils/io/ChannelJob;", "Lio/ktor/utils/io/ByteWriteChannel;", AppsFlyerProperties.CHANNEL, "Lm7h;", "job", "<init>", "(Lio/ktor/utils/io/ByteWriteChannel;Lm7h;)V", "Lio/ktor/utils/io/ByteWriteChannel;", "getChannel", "()Lio/ktor/utils/io/ByteWriteChannel;", "Lm7h;", "getJob", "()Lm7h;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReaderJob implements ChannelJob {
    private final ByteWriteChannel channel;
    private final m7h job;

    public ReaderJob(ByteWriteChannel byteWriteChannel, m7h m7hVar) {
        byteWriteChannel.getClass();
        m7hVar.getClass();
        this.channel = byteWriteChannel;
        this.job = m7hVar;
    }

    public final ByteWriteChannel getChannel() {
        return this.channel;
    }

    @Override // io.ktor.utils.io.ChannelJob
    public m7h getJob() {
        return this.job;
    }
}
