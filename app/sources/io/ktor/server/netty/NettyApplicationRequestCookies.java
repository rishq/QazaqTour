package io.ktor.server.netty;

import defpackage.aaa;
import io.ktor.server.request.PipelineRequest;
import io.ktor.server.request.RequestCookies;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.cookie.Cookie;
import io.netty.handler.codec.http.cookie.ServerCookieDecoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0014¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lio/ktor/server/netty/NettyApplicationRequestCookies;", "Lio/ktor/server/request/RequestCookies;", "Lio/ktor/server/request/PipelineRequest;", "request", "<init>", "(Lio/ktor/server/request/PipelineRequest;)V", "", "", "fetchCookies", "()Ljava/util/Map;", "ktor-server-netty"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NettyApplicationRequestCookies extends RequestCookies {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NettyApplicationRequestCookies(PipelineRequest pipelineRequest) {
        super(pipelineRequest);
        pipelineRequest.getClass();
    }

    @Override // io.ktor.server.request.RequestCookies
    public Map<String, String> fetchCookies() {
        List<String> all = getRequest().getHeaders().getAll(HttpHeaders.Names.COOKIE);
        if (all == null) {
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            return aaaVar;
        }
        HashMap map = new HashMap(all.size());
        Iterator<String> it = all.iterator();
        while (it.hasNext()) {
            Set<Cookie> setDecode = ServerCookieDecoder.LAX.decode(it.next());
            setDecode.getClass();
            for (Cookie cookie : setDecode) {
                map.put(cookie.name(), cookie.value());
            }
        }
        return map;
    }
}
