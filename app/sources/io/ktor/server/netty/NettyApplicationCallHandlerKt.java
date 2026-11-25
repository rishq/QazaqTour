package io.ktor.server.netty;

import defpackage.iz4;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.server.netty.http1.NettyHttp1ApplicationRequest;
import java.util.List;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0006\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\u0001*\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\u000b\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lio/ktor/server/netty/http1/NettyHttp1ApplicationRequest;", "", "isValid", "(Lio/ktor/server/netty/http1/NettyHttp1ApplicationRequest;)Z", "", "", "hasValidTransferEncoding", "(Ljava/util/List;)Z", "", "isSeparator", "(C)Z", "CHUNKED_VALUE", "Ljava/lang/String;", "ktor-server-netty"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class NettyApplicationCallHandlerKt {
    private static final String CHUNKED_VALUE = "chunked";

    public static final boolean hasValidTransferEncoding(List<String> list) {
        int i;
        list.getClass();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                iz4.p();
                throw null;
            }
            String str = (String) obj;
            int iR = StringsKt.R(str, "chunked", 0, false, 6);
            if (iR != -1 && ((iR <= 0 || isSeparator(str.charAt(iR - 1))) && (((i = iR + 7) >= str.length() || isSeparator(str.charAt(i))) && (i2 != list.size() - 1 || i < str.length())))) {
                return false;
            }
            i2 = i3;
        }
        return true;
    }

    private static final boolean isSeparator(char c) {
        return c == ' ' || c == ',';
    }

    public static final boolean isValid(NettyHttp1ApplicationRequest nettyHttp1ApplicationRequest) {
        List<String> all;
        nettyHttp1ApplicationRequest.getClass();
        if (nettyHttp1ApplicationRequest.getHttpRequest().decoderResult().isFailure()) {
            return false;
        }
        Headers headers = nettyHttp1ApplicationRequest.getHeaders();
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        if (headers.contains(httpHeaders.getTransferEncoding()) && (all = nettyHttp1ApplicationRequest.getHeaders().getAll(httpHeaders.getTransferEncoding())) != null) {
            return hasValidTransferEncoding(all);
        }
        return true;
    }
}
