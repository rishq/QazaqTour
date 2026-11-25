package io.ktor.server.netty;

import ch.qos.logback.core.CoreConstants;
import defpackage.f2i;
import defpackage.myh;
import defpackage.tck;
import defpackage.to6;
import defpackage.xvh;
import io.ktor.http.Parameters;
import io.ktor.http.QueryKt;
import io.ktor.server.application.PipelineCall;
import io.ktor.server.engine.BaseApplicationRequest;
import io.ktor.server.request.RequestCookies;
import io.ktor.utils.io.ByteReadChannel;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.http.QueryStringDecoder;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001aR\u001a\u0010\f\u001a\u00020\u000b8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000e\u001a\u00020\r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010)\u001a\u00020!8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010%R\u001a\u0010+\u001a\u00020*8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001a\u0010/\u001a\u00020\t8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b/\u0010\u001a\u001a\u0004\b0\u00101¨\u00062"}, d2 = {"Lio/ktor/server/netty/NettyApplicationRequest;", "Lio/ktor/server/engine/BaseApplicationRequest;", "Lto6;", "Lio/ktor/server/application/PipelineCall;", "call", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "Lio/netty/channel/ChannelHandlerContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lio/ktor/utils/io/ByteReadChannel;", "requestBodyChannel", "", "uri", "", "keepAlive", "<init>", "(Lio/ktor/server/application/PipelineCall;Lkotlin/coroutines/CoroutineContext;Lio/netty/channel/ChannelHandlerContext;Lio/ktor/utils/io/ByteReadChannel;Ljava/lang/String;Z)V", "", "close", "()V", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "Lio/netty/channel/ChannelHandlerContext;", "getContext", "()Lio/netty/channel/ChannelHandlerContext;", "Lio/ktor/utils/io/ByteReadChannel;", "Ljava/lang/String;", "getUri", "()Ljava/lang/String;", "Z", "getKeepAlive$ktor_server_netty", "()Z", "Lio/ktor/http/Parameters;", "queryParameters", "Lio/ktor/http/Parameters;", "getQueryParameters", "()Lio/ktor/http/Parameters;", "rawQueryParameters$delegate", "Lxvh;", "getRawQueryParameters", "rawQueryParameters", "Lio/ktor/server/request/RequestCookies;", "cookies", "Lio/ktor/server/request/RequestCookies;", "getCookies", "()Lio/ktor/server/request/RequestCookies;", "engineReceiveChannel", "getEngineReceiveChannel", "()Lio/ktor/utils/io/ByteReadChannel;", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class NettyApplicationRequest extends BaseApplicationRequest implements to6 {
    private final ChannelHandlerContext context;
    private final RequestCookies cookies;
    private final CoroutineContext coroutineContext;
    private final ByteReadChannel engineReceiveChannel;
    private final boolean keepAlive;
    private final Parameters queryParameters;

    /* JADX INFO: renamed from: rawQueryParameters$delegate, reason: from kotlin metadata */
    private final xvh rawQueryParameters;
    private final ByteReadChannel requestBodyChannel;
    private final String uri;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NettyApplicationRequest(PipelineCall pipelineCall, CoroutineContext coroutineContext, ChannelHandlerContext channelHandlerContext, ByteReadChannel byteReadChannel, String str, boolean z) {
        super(pipelineCall);
        pipelineCall.getClass();
        coroutineContext.getClass();
        channelHandlerContext.getClass();
        byteReadChannel.getClass();
        str.getClass();
        this.coroutineContext = coroutineContext;
        this.context = channelHandlerContext;
        this.requestBodyChannel = byteReadChannel;
        this.uri = str;
        this.keepAlive = z;
        this.queryParameters = new Parameters(this) { // from class: io.ktor.server.netty.NettyApplicationRequest$queryParameters$1
            private final QueryStringDecoder decoder;

            {
                this.decoder = new QueryStringDecoder(this.getUri(), HttpConstants.DEFAULT_CHARSET, true, 1024, true);
            }

            @Override // io.ktor.util.StringValues
            public boolean contains(String str2) {
                return Parameters.DefaultImpls.contains(this, str2);
            }

            @Override // io.ktor.util.StringValues
            public Set<Map.Entry<String, List<String>>> entries() {
                return this.decoder.parameters().entrySet();
            }

            @Override // io.ktor.util.StringValues
            public void forEach(Function2<? super String, ? super List<String>, Unit> function2) {
                Parameters.DefaultImpls.forEach(this, function2);
            }

            @Override // io.ktor.util.StringValues
            public String get(String str2) {
                return Parameters.DefaultImpls.get(this, str2);
            }

            @Override // io.ktor.util.StringValues
            public List<String> getAll(String name) {
                name.getClass();
                return this.decoder.parameters().get(name);
            }

            @Override // io.ktor.util.StringValues
            public boolean getCaseInsensitiveName() {
                return true;
            }

            @Override // io.ktor.util.StringValues
            public boolean isEmpty() {
                return this.decoder.parameters().isEmpty();
            }

            @Override // io.ktor.util.StringValues
            public Set<String> names() {
                return this.decoder.parameters().keySet();
            }

            @Override // io.ktor.util.StringValues
            public boolean contains(String str2, String str3) {
                return Parameters.DefaultImpls.contains(this, str2, str3);
            }
        };
        this.rawQueryParameters = myh.a(f2i.NONE, new tck(this, (byte) 19));
        this.cookies = new NettyApplicationRequestCookies(this);
        this.engineReceiveChannel = byteReadChannel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Parameters rawQueryParameters_delegate$lambda$1(NettyApplicationRequest nettyApplicationRequest) {
        int iQ = StringsKt.Q(nettyApplicationRequest.uri, '?', 0, 6);
        Integer numValueOf = Integer.valueOf(iQ);
        if (iQ == -1) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return Parameters.INSTANCE.getEmpty();
        }
        return QueryKt.parseQueryString$default(nettyApplicationRequest.uri, numValueOf.intValue() + 1, 0, false, 4, null);
    }

    public final ChannelHandlerContext getContext() {
        return this.context;
    }

    @Override // io.ktor.server.request.ApplicationRequest
    public RequestCookies getCookies() {
        return this.cookies;
    }

    @Override // defpackage.to6
    public CoroutineContext getCoroutineContext() {
        return this.coroutineContext;
    }

    @Override // io.ktor.server.engine.BaseApplicationRequest
    public ByteReadChannel getEngineReceiveChannel() {
        return this.engineReceiveChannel;
    }

    /* JADX INFO: renamed from: getKeepAlive$ktor_server_netty, reason: from getter */
    public final boolean getKeepAlive() {
        return this.keepAlive;
    }

    @Override // io.ktor.server.request.ApplicationRequest
    public final Parameters getQueryParameters() {
        return this.queryParameters;
    }

    @Override // io.ktor.server.request.ApplicationRequest
    public Parameters getRawQueryParameters() {
        return (Parameters) this.rawQueryParameters.getValue();
    }

    public final String getUri() {
        return this.uri;
    }

    public final void close() {
    }
}
