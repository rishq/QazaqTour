package io.ktor.client.plugins.cookies;

import ch.qos.logback.core.CoreConstants;
import defpackage.k530;
import defpackage.vo6;
import io.ktor.http.Cookie;
import io.ktor.http.IpParserKt;
import io.ktor.http.URLProtocolKt;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.util.TextKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a$\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\u000b\u001a\u00020\n*\u00020\u00032\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\r\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lio/ktor/client/plugins/cookies/CookiesStorage;", "", "urlString", "Lio/ktor/http/Cookie;", "cookie", "", "addCookie", "(Lio/ktor/client/plugins/cookies/CookiesStorage;Ljava/lang/String;Lio/ktor/http/Cookie;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/Url;", "requestUrl", "", "matches", "(Lio/ktor/http/Cookie;Lio/ktor/http/Url;)Z", "fillDefaults", "(Lio/ktor/http/Cookie;Lio/ktor/http/Url;)Lio/ktor/http/Cookie;", "ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CookiesStorageKt {
    public static final Object addCookie(CookiesStorage cookiesStorage, String str, Cookie cookie, Continuation<? super Unit> continuation) {
        Object objAddCookie = cookiesStorage.addCookie(URLUtilsKt.Url(str), cookie, continuation);
        return objAddCookie == vo6.COROUTINE_SUSPENDED ? objAddCookie : Unit.a;
    }

    public static final Cookie fillDefaults(Cookie cookie, Url url) {
        cookie.getClass();
        url.getClass();
        String path = cookie.getPath();
        if (path == null || !c.t(path, "/", false)) {
            cookie = Cookie.copy$default(cookie, null, null, null, null, null, null, url.getEncodedPath(), false, false, null, 959, null);
        }
        Cookie cookie2 = cookie;
        String domain = cookie2.getDomain();
        return (domain == null || StringsKt.T(domain)) ? Cookie.copy$default(cookie2, null, null, null, null, null, url.getHost(), null, false, false, null, 991, null) : cookie2;
    }

    public static final boolean matches(Cookie cookie, Url url) {
        String lowerCasePreservingASCIIRules;
        String strW0;
        cookie.getClass();
        url.getClass();
        String domain = cookie.getDomain();
        if (domain == null || (lowerCasePreservingASCIIRules = TextKt.toLowerCasePreservingASCIIRules(domain)) == null || (strW0 = StringsKt.w0(lowerCasePreservingASCIIRules, CoreConstants.DOT)) == null) {
            k530.f("Domain field should have the default value");
            return false;
        }
        cookie.getPath();
        String path = cookie.getPath();
        if (path == null) {
            k530.f("Path field should have the default value");
            return false;
        }
        if (!StringsKt.N(path, '/')) {
            path = cookie.getPath() + '/';
        }
        String lowerCasePreservingASCIIRules2 = TextKt.toLowerCasePreservingASCIIRules(url.getHost());
        String encodedPath = url.getEncodedPath();
        if (!StringsKt.N(encodedPath, '/')) {
            encodedPath = encodedPath.concat("/");
        }
        return (Intrinsics.f(lowerCasePreservingASCIIRules2, strW0) || (!IpParserKt.hostIsIp(lowerCasePreservingASCIIRules2) && c.m(lowerCasePreservingASCIIRules2, ".".concat(strW0), false))) && (path.equals("/") || encodedPath.equals(path) || c.t(encodedPath, path, false)) && (!cookie.getSecure() || URLProtocolKt.isSecure(url.getProtocol()));
    }
}
