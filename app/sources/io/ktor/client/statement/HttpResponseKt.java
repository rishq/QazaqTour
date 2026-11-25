package io.ktor.client.statement;

import ch.qos.logback.classic.Level;
import defpackage.ceh;
import defpackage.fgh;
import defpackage.hct;
import defpackage.hzg;
import defpackage.k530;
import defpackage.le5;
import defpackage.n7h;
import defpackage.pf8;
import defpackage.ssw;
import defpackage.tos;
import defpackage.v39;
import defpackage.vo6;
import defpackage.yk6;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequest;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.InternalAPI;
import io.ktor.utils.io.charsets.EncodingKt;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0001¢\u0006\u0004\b\u0002\u0010\u0003\u001a\"\u0010\b\u001a\u00020\u0007*\u00020\u00002\f\b\u0002\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005H\u0086@¢\u0006\u0004\b\b\u0010\t\u001a\u0014\u0010\u000b\u001a\u00020\n*\u00020\u0000H\u0086@¢\u0006\u0004\b\u000b\u0010\f\u001a\u0014\u0010\u000e\u001a\u00020\r*\u00020\u0000H\u0086@¢\u0006\u0004\b\u000e\u0010\f\"\u001e\u0010\u0012\u001a\u00020\n*\u00020\u00008FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0011\u0010\u0003\u001a\u0004\b\u000f\u0010\u0010\"\u0015\u0010\u0016\u001a\u00020\u0013*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lio/ktor/client/statement/HttpResponse;", "", "complete", "(Lio/ktor/client/statement/HttpResponse;)V", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/Charset;", "fallbackCharset", "", "bodyAsText", "(Lio/ktor/client/statement/HttpResponse;Ljava/nio/charset/Charset;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteReadChannel;", "bodyAsChannel", "(Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "bodyAsBytes", "getContent", "(Lio/ktor/client/statement/HttpResponse;)Lio/ktor/utils/io/ByteReadChannel;", "getContent$annotations", "content", "Lio/ktor/client/request/HttpRequest;", "getRequest", "(Lio/ktor/client/statement/HttpResponse;)Lio/ktor/client/request/HttpRequest;", "request", "ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpResponseKt {

    /* JADX INFO: renamed from: io.ktor.client.statement.HttpResponseKt$bodyAsBytes$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.statement.HttpResponseKt", f = "HttpResponse.kt", l = {147}, m = "bodyAsBytes")
    public static final class AnonymousClass1 extends yk6 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return HttpResponseKt.bodyAsBytes(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.statement.HttpResponseKt$bodyAsChannel$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.statement.HttpResponseKt", f = "HttpResponse.kt", l = {147}, m = "bodyAsChannel")
    public static final class C03721 extends yk6 {
        int label;
        /* synthetic */ Object result;

        public C03721(Continuation<? super C03721> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return HttpResponseKt.bodyAsChannel(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.statement.HttpResponseKt$bodyAsText$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.statement.HttpResponseKt", f = "HttpResponse.kt", l = {147}, m = "bodyAsText")
    public static final class C03731 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C03731(Continuation<? super C03731> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return HttpResponseKt.bodyAsText(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object bodyAsBytes(HttpResponse httpResponse, Continuation<? super byte[]> continuation) {
        AnonymousClass1 anonymousClass1;
        fgh fghVarB;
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
        Object objBodyNullable = anonymousClass1.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            hzg.W(objBodyNullable);
            HttpClientCall call = httpResponse.getCall();
            ceh cehVarB = tos.a.b(byte[].class);
            try {
                fghVarB = tos.b(byte[].class);
            } catch (Throwable unused) {
                fghVarB = null;
            }
            TypeInfo typeInfo = new TypeInfo(cehVarB, fghVarB);
            anonymousClass1.label = 1;
            objBodyNullable = call.bodyNullable(typeInfo, anonymousClass1);
            if (objBodyNullable == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objBodyNullable);
        }
        if (objBodyNullable != null) {
            return (byte[]) objBodyNullable;
        }
        k530.j("null cannot be cast to non-null type kotlin.ByteArray");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object bodyAsChannel(HttpResponse httpResponse, Continuation<? super ByteReadChannel> continuation) {
        C03721 c03721;
        fgh fghVarB;
        if (continuation instanceof C03721) {
            c03721 = (C03721) continuation;
            int i = c03721.label;
            if ((i & Level.ALL_INT) != 0) {
                c03721.label = i - Level.ALL_INT;
            } else {
                c03721 = new C03721(continuation);
            }
        } else {
            c03721 = new C03721(continuation);
        }
        Object objBodyNullable = c03721.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c03721.label;
        if (i2 == 0) {
            hzg.W(objBodyNullable);
            HttpClientCall call = httpResponse.getCall();
            ceh cehVarB = tos.a.b(ByteReadChannel.class);
            try {
                fghVarB = tos.b(ByteReadChannel.class);
            } catch (Throwable unused) {
                fghVarB = null;
            }
            TypeInfo typeInfo = new TypeInfo(cehVarB, fghVarB);
            c03721.label = 1;
            objBodyNullable = call.bodyNullable(typeInfo, c03721);
            if (objBodyNullable == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objBodyNullable);
        }
        if (objBodyNullable != null) {
            return (ByteReadChannel) objBodyNullable;
        }
        k530.j("null cannot be cast to non-null type io.ktor.utils.io.ByteReadChannel");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object bodyAsText(HttpResponse httpResponse, Charset charset, Continuation<? super String> continuation) {
        C03731 c03731;
        fgh fghVarB;
        CharsetDecoder charsetDecoder;
        if (continuation instanceof C03731) {
            c03731 = (C03731) continuation;
            int i = c03731.label;
            if ((i & Level.ALL_INT) != 0) {
                c03731.label = i - Level.ALL_INT;
            } else {
                c03731 = new C03731(continuation);
            }
        } else {
            c03731 = new C03731(continuation);
        }
        Object objBodyNullable = c03731.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c03731.label;
        if (i2 == 0) {
            hzg.W(objBodyNullable);
            Charset charset2 = HttpMessagePropertiesKt.charset(httpResponse);
            if (charset2 != null) {
                charset = charset2;
            }
            CharsetDecoder charsetDecoderNewDecoder = charset.newDecoder();
            HttpClientCall call = httpResponse.getCall();
            ceh cehVarB = tos.a.b(ssw.class);
            try {
                fghVarB = tos.b(ssw.class);
            } catch (Throwable unused) {
                fghVarB = null;
            }
            TypeInfo typeInfo = new TypeInfo(cehVarB, fghVarB);
            c03731.L$0 = charsetDecoderNewDecoder;
            c03731.label = 1;
            objBodyNullable = call.bodyNullable(typeInfo, c03731);
            if (objBodyNullable == vo6Var) {
                return vo6Var;
            }
            charsetDecoder = charsetDecoderNewDecoder;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            charsetDecoder = (CharsetDecoder) c03731.L$0;
            hzg.W(objBodyNullable);
        }
        if (objBodyNullable != null) {
            charsetDecoder.getClass();
            return EncodingKt.decode$default(charsetDecoder, (ssw) objBodyNullable, 0, 2, null);
        }
        k530.j("null cannot be cast to non-null type kotlinx.io.Source");
        return null;
    }

    public static /* synthetic */ Object bodyAsText$default(HttpResponse httpResponse, Charset charset, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = Charsets.UTF_8;
        }
        return bodyAsText(httpResponse, charset, continuation);
    }

    @InternalAPI
    public static final void complete(HttpResponse httpResponse) {
        httpResponse.getClass();
        CoroutineContext.Element element = httpResponse.getCoroutineContext().get(hct.j);
        element.getClass();
        ((n7h) ((le5) element)).f0();
    }

    public static final ByteReadChannel getContent(HttpResponse httpResponse) {
        httpResponse.getClass();
        return httpResponse.getRawContent();
    }

    public static final HttpRequest getRequest(HttpResponse httpResponse) {
        httpResponse.getClass();
        return httpResponse.getCall().getRequest();
    }

    @InternalAPI
    @v39
    public static /* synthetic */ void getContent$annotations(HttpResponse httpResponse) {
    }
}
