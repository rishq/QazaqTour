package io.ktor.server.http;

import io.ktor.http.HttpHeaders;
import io.ktor.http.LinkHeader;
import io.ktor.server.response.ApplicationResponse;
import io.ktor.server.response.ResponseHeaders;
import java.util.Arrays;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\b\"\u00020\u0006¢\u0006\u0004\b\u0004\u0010\n¨\u0006\u000b"}, d2 = {"Lio/ktor/server/response/ApplicationResponse;", "Lio/ktor/http/LinkHeader;", "header", "", "link", "(Lio/ktor/server/response/ApplicationResponse;Lio/ktor/http/LinkHeader;)V", "", "uri", "", LinkHeader.Parameters.Rel, "(Lio/ktor/server/response/ApplicationResponse;Ljava/lang/String;[Ljava/lang/String;)V", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LinkHeaderKt {
    public static final void link(ApplicationResponse applicationResponse, LinkHeader linkHeader) {
        applicationResponse.getClass();
        linkHeader.getClass();
        ResponseHeaders.append$default(applicationResponse.getHeaders(), HttpHeaders.INSTANCE.getLink(), linkHeader.toString(), false, 4, null);
    }

    public static final void link(ApplicationResponse applicationResponse, String str, String... strArr) {
        applicationResponse.getClass();
        str.getClass();
        strArr.getClass();
        link(applicationResponse, new LinkHeader(str, (String[]) Arrays.copyOf(strArr, strArr.length)));
    }
}
