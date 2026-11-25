package io.ktor.server.response;

import defpackage.aaa;
import defpackage.jz4;
import defpackage.v39;
import io.ktor.http.Cookie;
import io.ktor.http.CookieEncoding;
import io.ktor.http.CookieKt;
import io.ktor.util.date.GMTDate;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0083\u0001\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001a\u001a\u00020\u00182\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u001b¢\u0006\u0004\b\r\u0010\u001dJ/\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 ¨\u0006!"}, d2 = {"Lio/ktor/server/response/ResponseCookies;", "", "Lio/ktor/server/response/PipelineResponse;", "response", "<init>", "(Lio/ktor/server/response/PipelineResponse;)V", "", "name", "Lio/ktor/http/Cookie;", "get", "(Ljava/lang/String;)Lio/ktor/http/Cookie;", "item", "", RtspHeaders.Values.APPEND, "(Lio/ktor/http/Cookie;)V", "value", "Lio/ktor/http/CookieEncoding;", "encoding", "", "maxAge", "Lio/ktor/util/date/GMTDate;", "expires", "domain", "path", "", "secure", "httpOnly", "", "extensions", "(Ljava/lang/String;Ljava/lang/String;Lio/ktor/http/CookieEncoding;Ljava/lang/Long;Lio/ktor/util/date/GMTDate;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/Map;)V", "appendExpired", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lio/ktor/server/response/PipelineResponse;", "ktor-server-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ResponseCookies {
    private final PipelineResponse response;

    public ResponseCookies(PipelineResponse pipelineResponse) {
        pipelineResponse.getClass();
        this.response = pipelineResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void append$default(ResponseCookies responseCookies, String str, String str2, CookieEncoding cookieEncoding, Long l, GMTDate gMTDate, String str3, String str4, boolean z, boolean z2, Map map, int i, Object obj) {
        Map map2;
        CookieEncoding cookieEncoding2 = (i & 4) != 0 ? CookieEncoding.URI_ENCODING : cookieEncoding;
        Long l2 = (i & 8) != 0 ? null : l;
        GMTDate gMTDate2 = (i & 16) != 0 ? null : gMTDate;
        String str5 = (i & 32) != 0 ? null : str3;
        String str6 = (i & 64) != 0 ? null : str4;
        boolean z3 = (i & 128) != 0 ? false : z;
        boolean z4 = (i & 256) != 0 ? false : z2;
        if ((i & 512) != 0) {
            aaa aaaVar = aaa.b;
            aaaVar.getClass();
            map2 = aaaVar;
        } else {
            map2 = map;
        }
        responseCookies.append(str, str2, cookieEncoding2, l2, gMTDate2, str5, str6, z3, z4, map2);
    }

    public static /* synthetic */ void appendExpired$default(ResponseCookies responseCookies, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        responseCookies.appendExpired(str, str2, str3);
    }

    public final void append(String name, String value, CookieEncoding encoding, Long maxAge, GMTDate expires, String domain, String path, boolean secure, boolean httpOnly, Map<String, String> extensions) {
        Integer numValueOf;
        name.getClass();
        value.getClass();
        encoding.getClass();
        extensions.getClass();
        if (maxAge != null) {
            long jLongValue = maxAge.longValue();
            if (jLongValue > 2147483647L) {
                jLongValue = 2147483647L;
            }
            numValueOf = Integer.valueOf((int) jLongValue);
        } else {
            numValueOf = null;
        }
        append(new Cookie(name, value, encoding, numValueOf, expires, domain, path, secure, httpOnly, extensions));
    }

    @v39
    public final void appendExpired(String name, String domain, String path) {
        name.getClass();
        append$default(this, name, "", null, null, GMTDate.INSTANCE.getSTART(), domain, path, false, false, null, 908, null);
    }

    public final Cookie get(String name) {
        Object next;
        name.getClass();
        List<String> listValues = this.response.getHeaders().values(HttpHeaders.Names.SET_COOKIE);
        ArrayList arrayList = new ArrayList(jz4.q(10, listValues));
        Iterator<T> it = listValues.iterator();
        while (it.hasNext()) {
            arrayList.add(CookieKt.parseServerSetCookieHeader((String) it.next()));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            next = it2.next();
            if (Intrinsics.f(((Cookie) next).getName(), name)) {
                return (Cookie) next;
            }
        }
        next = null;
        return (Cookie) next;
    }

    public final void append(Cookie item) {
        item.getClass();
        ResponseHeaders.append$default(this.response.getHeaders(), HttpHeaders.Names.SET_COOKIE, CookieKt.renderSetCookieHeader(item), false, 4, null);
    }
}
