package io.ktor.server.netty.cio;

import com.appsflyer.AppsFlyerProperties;
import io.ktor.utils.io.ByteReadChannel;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bà\u0080\u0001\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/ktor/server/netty/cio/ShouldFlush;", "", "Lio/ktor/utils/io/ByteReadChannel;", AppsFlyerProperties.CHANNEL, "", "unflushedBytes", "", "invoke", "(Lio/ktor/utils/io/ByteReadChannel;I)Z", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ShouldFlush {
    boolean invoke(ByteReadChannel channel, int unflushedBytes);
}
