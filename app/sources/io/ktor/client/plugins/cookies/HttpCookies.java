package io.ktor.client.plugins.cookies;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.joran.action.Action;
import defpackage.ceh;
import defpackage.ct10;
import defpackage.fgh;
import defpackage.hzg;
import defpackage.k530;
import defpackage.ln1;
import defpackage.m7h;
import defpackage.pf8;
import defpackage.pi9;
import defpackage.tos;
import defpackage.u;
import defpackage.vo6;
import defpackage.yk6;
import defpackage.z0f;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.HttpClientPlugin;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.request.HttpSendPipeline;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.http.Cookie;
import io.ktor.http.CookieEncoding;
import io.ktor.http.CookieKt;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.URLBuilderKt;
import io.ktor.http.Url;
import io.ktor.util.AttributeKey;
import io.ktor.util.date.GMTDate;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.KtorDsl;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 '2\u00060\u0001j\u0002`\u0002:\u0002('B@\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012-\u0010\u000b\u001a)\u0012%\u0012#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n0\u0005¢\u0006\u0004\b\f\u0010\rJ\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0080@¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0080@¢\u0006\u0004\b\u0018\u0010\u0016J\u0018\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0080@¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010!R;\u0010\u000b\u001a)\u0012%\u0012#\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006¢\u0006\u0002\b\n0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\"R\u001a\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\f\n\u0004\b$\u0010%\u0012\u0004\b&\u0010 ¨\u0006)"}, d2 = {"Lio/ktor/client/plugins/cookies/HttpCookies;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "Lio/ktor/client/plugins/cookies/CookiesStorage;", "storage", "", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "Lr5c;", "defaults", "<init>", "(Lio/ktor/client/plugins/cookies/CookiesStorage;Ljava/util/List;)V", "Lio/ktor/http/Url;", "requestUrl", "Lio/ktor/http/Cookie;", "get", "(Lio/ktor/http/Url;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/client/request/HttpRequestBuilder;", "builder", "captureHeaderCookies$ktor_client_core", "(Lio/ktor/client/request/HttpRequestBuilder;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "captureHeaderCookies", "sendCookiesWith$ktor_client_core", "sendCookiesWith", "Lio/ktor/client/statement/HttpResponse;", "response", "saveCookiesFrom$ktor_client_core", "(Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveCookiesFrom", "close", "()V", "Lio/ktor/client/plugins/cookies/CookiesStorage;", "Ljava/util/List;", "Lm7h;", "initializer", "Lm7h;", "getInitializer$annotations", "Companion", "Config", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HttpCookies implements Closeable {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(0 == true ? 1 : 0);
    private static final AttributeKey<HttpCookies> key;
    private final List<Function2<CookiesStorage, Continuation<? super Unit>, Object>> defaults;
    private final m7h initializer;
    private final CookiesStorage storage;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @KtorDsl
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J6\u0010\n\u001a\u00020\u00072'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0002\b\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000eR;\u0010\u0011\u001a)\u0012%\u0012#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0002\b\b0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lio/ktor/client/plugins/cookies/HttpCookies$Config;", "", "<init>", "()V", "Lkotlin/Function2;", "Lio/ktor/client/plugins/cookies/CookiesStorage;", "Lkotlin/coroutines/Continuation;", "", "Lr5c;", "block", "default", "(Lkotlin/jvm/functions/Function2;)V", "Lio/ktor/client/plugins/cookies/HttpCookies;", "build$ktor_client_core", "()Lio/ktor/client/plugins/cookies/HttpCookies;", "build", "", "defaults", "Ljava/util/List;", "storage", "Lio/ktor/client/plugins/cookies/CookiesStorage;", "getStorage", "()Lio/ktor/client/plugins/cookies/CookiesStorage;", "setStorage", "(Lio/ktor/client/plugins/cookies/CookiesStorage;)V", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Config {
        private final List<Function2<CookiesStorage, Continuation<? super Unit>, Object>> defaults = new ArrayList();
        private CookiesStorage storage = new AcceptAllCookiesStorage(null, 1, 0 == true ? 1 : 0);

        public final HttpCookies build$ktor_client_core() {
            return new HttpCookies(this.storage, this.defaults);
        }

        /* JADX INFO: renamed from: default, reason: not valid java name */
        public final void m426default(Function2<? super CookiesStorage, ? super Continuation<? super Unit>, ? extends Object> block) {
            block.getClass();
            this.defaults.add(block);
        }

        public final CookiesStorage getStorage() {
            return this.storage;
        }

        public final void setStorage(CookiesStorage cookiesStorage) {
            cookiesStorage.getClass();
            this.storage = cookiesStorage;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cookies.HttpCookies$get$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.plugins.cookies.HttpCookies", f = "HttpCookies.kt", l = {ct10.UUID_FIELD_NUMBER, 44}, m = "get")
    public static final class AnonymousClass1 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return HttpCookies.this.get(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        fgh fghVarB = null;
        ceh cehVarB = tos.a.b(HttpCookies.class);
        try {
            fghVarB = tos.b(HttpCookies.class);
        } catch (Throwable unused) {
        }
        key = new AttributeKey<>("HttpCookies", new TypeInfo(cehVarB, fghVarB));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public HttpCookies(CookiesStorage cookiesStorage, List<? extends Function2<? super CookiesStorage, ? super Continuation<? super Unit>, ? extends Object>> list) {
        cookiesStorage.getClass();
        list.getClass();
        this.storage = cookiesStorage;
        this.defaults = list;
        this.initializer = ln1.f0(z0f.b, pi9.c, null, new HttpCookies$initializer$1(this, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object captureHeaderCookies$ktor_client_core(HttpRequestBuilder httpRequestBuilder, Continuation<? super Unit> continuation) {
        HttpCookies$captureHeaderCookies$1 httpCookies$captureHeaderCookies$1;
        Iterator it;
        Url url;
        if (continuation instanceof HttpCookies$captureHeaderCookies$1) {
            httpCookies$captureHeaderCookies$1 = (HttpCookies$captureHeaderCookies$1) continuation;
            int i = httpCookies$captureHeaderCookies$1.label;
            if ((i & Level.ALL_INT) != 0) {
                httpCookies$captureHeaderCookies$1.label = i - Level.ALL_INT;
            } else {
                httpCookies$captureHeaderCookies$1 = new HttpCookies$captureHeaderCookies$1(this, continuation);
            }
        } else {
            httpCookies$captureHeaderCookies$1 = new HttpCookies$captureHeaderCookies$1(this, continuation);
        }
        Object obj = httpCookies$captureHeaderCookies$1.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = httpCookies$captureHeaderCookies$1.label;
        ArrayList arrayList = null;
        if (i2 == 0) {
            hzg.W(obj);
            Url urlBuild = URLBuilderKt.clone(httpRequestBuilder.getUrl()).build();
            String str = httpRequestBuilder.getHeaders().get(HttpHeaders.INSTANCE.getCookie());
            if (str != null) {
                Logger logger = HttpCookiesKt.LOGGER;
                StringBuilder sbU = u.u("Saving cookie ", str, " for ");
                sbU.append(httpRequestBuilder.getUrl());
                logger.trace(sbU.toString());
                Map clientCookiesHeader$default = CookieKt.parseClientCookiesHeader$default(str, false, 2, null);
                arrayList = new ArrayList(clientCookiesHeader$default.size());
                for (Map.Entry entry : clientCookiesHeader$default.entrySet()) {
                    arrayList.add(new Cookie((String) entry.getKey(), (String) entry.getValue(), (CookieEncoding) null, (Integer) null, (GMTDate) null, (String) null, (String) null, false, false, (Map) null, 1020, (DefaultConstructorMarker) null));
                }
            }
            if (arrayList != null) {
                it = arrayList.iterator();
                url = urlBuild;
            }
            return Unit.a;
        }
        if (i2 != 1) {
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        it = (Iterator) httpCookies$captureHeaderCookies$1.L$1;
        url = (Url) httpCookies$captureHeaderCookies$1.L$0;
        hzg.W(obj);
        while (it.hasNext()) {
            Cookie cookie = (Cookie) it.next();
            CookiesStorage cookiesStorage = this.storage;
            httpCookies$captureHeaderCookies$1.L$0 = url;
            httpCookies$captureHeaderCookies$1.L$1 = it;
            httpCookies$captureHeaderCookies$1.label = 1;
            if (cookiesStorage.addCookie(url, cookie, httpCookies$captureHeaderCookies$1) == vo6Var) {
                return vo6Var;
            }
        }
        return Unit.a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.storage.close();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object get(Url url, Continuation<? super List<Cookie>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Level.ALL_INT) != 0) {
                anonymousClass1.label = i - Level.ALL_INT;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            hzg.W(obj);
            m7h m7hVar = this.initializer;
            anonymousClass1.L$0 = url;
            anonymousClass1.label = 1;
            if (m7hVar.w(anonymousClass1) != vo6Var) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        url = (Url) anonymousClass1.L$0;
        hzg.W(obj);
        CookiesStorage cookiesStorage = this.storage;
        anonymousClass1.L$0 = null;
        anonymousClass1.label = 2;
        Object obj2 = cookiesStorage.get(url, anonymousClass1);
        return obj2 == vo6Var ? vo6Var : obj2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object saveCookiesFrom$ktor_client_core(HttpResponse httpResponse, Continuation<? super Unit> continuation) {
        HttpCookies$saveCookiesFrom$1 httpCookies$saveCookiesFrom$1;
        Iterator it;
        Url url;
        if (continuation instanceof HttpCookies$saveCookiesFrom$1) {
            httpCookies$saveCookiesFrom$1 = (HttpCookies$saveCookiesFrom$1) continuation;
            int i = httpCookies$saveCookiesFrom$1.label;
            if ((i & Level.ALL_INT) != 0) {
                httpCookies$saveCookiesFrom$1.label = i - Level.ALL_INT;
            } else {
                httpCookies$saveCookiesFrom$1 = new HttpCookies$saveCookiesFrom$1(this, continuation);
            }
        } else {
            httpCookies$saveCookiesFrom$1 = new HttpCookies$saveCookiesFrom$1(this, continuation);
        }
        Object obj = httpCookies$saveCookiesFrom$1.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = httpCookies$saveCookiesFrom$1.label;
        if (i2 == 0) {
            hzg.W(obj);
            Url url2 = HttpResponseKt.getRequest(httpResponse).getUrl();
            List<String> all = httpResponse.getHeaders().getAll(HttpHeaders.INSTANCE.getSetCookie());
            if (all != null) {
                for (String str : all) {
                    Logger logger = HttpCookiesKt.LOGGER;
                    StringBuilder sbU = u.u("Received cookie ", str, " in response for ");
                    sbU.append(httpResponse.getCall().getRequest().getUrl());
                    logger.trace(sbU.toString());
                }
            }
            it = HttpMessagePropertiesKt.setCookie(httpResponse).iterator();
            url = url2;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = (Iterator) httpCookies$saveCookiesFrom$1.L$1;
            url = (Url) httpCookies$saveCookiesFrom$1.L$0;
            hzg.W(obj);
        }
        while (it.hasNext()) {
            Cookie cookie = (Cookie) it.next();
            CookiesStorage cookiesStorage = this.storage;
            httpCookies$saveCookiesFrom$1.L$0 = url;
            httpCookies$saveCookiesFrom$1.L$1 = it;
            httpCookies$saveCookiesFrom$1.label = 1;
            if (cookiesStorage.addCookie(url, cookie, httpCookies$saveCookiesFrom$1) == vo6Var) {
                return vo6Var;
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object sendCookiesWith$ktor_client_core(HttpRequestBuilder httpRequestBuilder, Continuation<? super Unit> continuation) {
        HttpCookies$sendCookiesWith$1 httpCookies$sendCookiesWith$1;
        if (continuation instanceof HttpCookies$sendCookiesWith$1) {
            httpCookies$sendCookiesWith$1 = (HttpCookies$sendCookiesWith$1) continuation;
            int i = httpCookies$sendCookiesWith$1.label;
            if ((i & Level.ALL_INT) != 0) {
                httpCookies$sendCookiesWith$1.label = i - Level.ALL_INT;
            } else {
                httpCookies$sendCookiesWith$1 = new HttpCookies$sendCookiesWith$1(this, continuation);
            }
        } else {
            httpCookies$sendCookiesWith$1 = new HttpCookies$sendCookiesWith$1(this, continuation);
        }
        Object obj = httpCookies$sendCookiesWith$1.result;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = httpCookies$sendCookiesWith$1.label;
        if (i2 == 0) {
            hzg.W(obj);
            Url urlBuild = URLBuilderKt.clone(httpRequestBuilder.getUrl()).build();
            httpCookies$sendCookiesWith$1.L$0 = httpRequestBuilder;
            httpCookies$sendCookiesWith$1.label = 1;
            obj = get(urlBuild, httpCookies$sendCookiesWith$1);
            if (obj == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            httpRequestBuilder = (HttpRequestBuilder) httpCookies$sendCookiesWith$1.L$0;
            hzg.W(obj);
        }
        List list = (List) obj;
        if (list.isEmpty()) {
            httpRequestBuilder.getHeaders().remove(HttpHeaders.INSTANCE.getCookie());
        } else {
            String strRenderClientCookies = HttpCookiesKt.renderClientCookies(list);
            httpRequestBuilder.getHeaders().set(HttpHeaders.INSTANCE.getCookie(), strRenderClientCookies);
            Logger logger = HttpCookiesKt.LOGGER;
            StringBuilder sbU = u.u("Sending cookie ", strRenderClientCookies, " for ");
            sbU.append(httpRequestBuilder.getUrl());
            logger.trace(sbU.toString());
        }
        return Unit.a;
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J(\u0010\n\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R \u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lio/ktor/client/plugins/cookies/HttpCookies$Companion;", "Lio/ktor/client/plugins/HttpClientPlugin;", "Lio/ktor/client/plugins/cookies/HttpCookies$Config;", "Lio/ktor/client/plugins/cookies/HttpCookies;", "<init>", "()V", "Lkotlin/Function1;", "", "Lr5c;", "block", "prepare", "(Lkotlin/jvm/functions/Function1;)Lio/ktor/client/plugins/cookies/HttpCookies;", "plugin", "Lio/ktor/client/HttpClient;", Action.SCOPE_ATTRIBUTE, "install", "(Lio/ktor/client/plugins/cookies/HttpCookies;Lio/ktor/client/HttpClient;)V", "Lio/ktor/util/AttributeKey;", Action.KEY_ATTRIBUTE, "Lio/ktor/util/AttributeKey;", "getKey", "()Lio/ktor/util/AttributeKey;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements HttpClientPlugin<Config, HttpCookies> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public AttributeKey<HttpCookies> getKey() {
            return HttpCookies.key;
        }

        @Override // io.ktor.client.plugins.HttpClientPlugin
        public void install(HttpCookies plugin, HttpClient scope) {
            plugin.getClass();
            scope.getClass();
            scope.getRequestPipeline().intercept(HttpRequestPipeline.INSTANCE.getState(), new HttpCookies$Companion$install$1(plugin, null));
            scope.getSendPipeline().intercept(HttpSendPipeline.INSTANCE.getState(), new HttpCookies$Companion$install$2(plugin, null));
            scope.getReceivePipeline().intercept(HttpReceivePipeline.INSTANCE.getState(), new HttpCookies$Companion$install$3(plugin, null));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // io.ktor.client.plugins.HttpClientPlugin
        public HttpCookies prepare(Function1<? super Config, Unit> block) {
            block.getClass();
            Config config = new Config();
            block.invoke(config);
            return config.build$ktor_client_core();
        }

        private Companion() {
        }
    }

    private static /* synthetic */ void getInitializer$annotations() {
    }
}
