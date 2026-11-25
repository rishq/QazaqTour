package io.ktor.client.engine.okhttp;

import ch.qos.logback.core.CoreConstants;
import defpackage.cls;
import defpackage.cn3;
import defpackage.ect;
import defpackage.eo1;
import defpackage.fct;
import defpackage.gct;
import defpackage.k530;
import defpackage.lwx;
import defpackage.m6t;
import defpackage.n6t;
import defpackage.o0o;
import defpackage.o41;
import defpackage.om5;
import defpackage.pf8;
import defpackage.s6t;
import defpackage.t2o;
import defpackage.t6t;
import defpackage.to6;
import defpackage.ua20;
import defpackage.usk;
import defpackage.w5l;
import defpackage.ym3;
import defpackage.z0f;
import io.ktor.client.call.UnsupportedContentTypeException;
import io.ktor.client.engine.UtilsKt;
import io.ktor.client.plugins.HttpTimeoutConfig;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.request.HttpRequestData;
import io.ktor.http.HttpHeaders;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.WriterScope;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\u00032\u0006\u0010\r\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0013\u001a\u00020\u0012*\u00020\u00112\u0006\u0010\r\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0018\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lym3;", "Lkotlin/coroutines/CoroutineContext;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lio/ktor/client/request/HttpRequestData;", "requestData", "Lio/ktor/utils/io/ByteReadChannel;", "toChannel", "(Lym3;Lkotlin/coroutines/CoroutineContext;Lio/ktor/client/request/HttpRequestData;)Lio/ktor/utils/io/ByteReadChannel;", "", "cause", "request", "mapExceptions", "(Ljava/lang/Throwable;Lio/ktor/client/request/HttpRequestData;)Ljava/lang/Throwable;", "callContext", "Ln6t;", "convertToOkHttpRequest", "(Lio/ktor/client/request/HttpRequestData;Lkotlin/coroutines/CoroutineContext;)Ln6t;", "Lio/ktor/http/content/OutgoingContent;", "Lt6t;", "convertToOkHttpBody", "(Lio/ktor/http/content/OutgoingContent;Lkotlin/coroutines/CoroutineContext;)Lt6t;", "Lt2o;", "Lio/ktor/client/plugins/HttpTimeoutConfig;", "timeoutAttributes", "setupTimeoutAttributes", "(Lt2o;Lio/ktor/client/plugins/HttpTimeoutConfig;)Lt2o;", "ktor-client-okhttp"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class OkHttpEngineKt {

    /* JADX INFO: renamed from: io.ktor.client.engine.okhttp.OkHttpEngineKt$toChannel$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/utils/io/WriterScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.engine.okhttp.OkHttpEngineKt$toChannel$1", f = "OkHttpEngine.kt", l = {170, 179}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements Function2<WriterScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CoroutineContext $context;
        final /* synthetic */ HttpRequestData $requestData;
        final /* synthetic */ ym3 $this_toChannel;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ym3 ym3Var, CoroutineContext coroutineContext, HttpRequestData httpRequestData, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_toChannel = ym3Var;
            this.$context = coroutineContext;
            this.$requestData = httpRequestData;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$2$lambda$1(cls clsVar, ym3 ym3Var, HttpRequestData httpRequestData, CoroutineContext coroutineContext, ByteBuffer byteBuffer) throws Throwable {
            Object fctVar;
            try {
                clsVar.b = ym3Var.read(byteBuffer);
                return Unit.a;
            } catch (Throwable th) {
                th = th;
                try {
                    ect ectVar = gct.c;
                    fctVar = cn3.U(coroutineContext).f();
                } catch (Throwable th2) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th2);
                }
                ect ectVar3 = gct.c;
                if (fctVar instanceof fct) {
                    fctVar = null;
                }
                CancellationException cancellationException = (CancellationException) fctVar;
                if (cancellationException != null) {
                    th = cancellationException;
                }
                throw OkHttpEngineKt.mapExceptions(th, httpRequestData);
            }
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_toChannel, this.$context, this.$requestData, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(WriterScope writerScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(writerScope, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:47:0x00d9  */
        /* JADX WARN: Code duplicated, block: B:49:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:54:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00ba, code lost:
        
            if (r11.flush(r16) == r6) goto L31;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00ba -> B:8:0x002a). Please report as a decompilation issue!!! */
        @Override // defpackage.x23
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 221
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.engine.okhttp.OkHttpEngineKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final t6t convertToOkHttpBody(OutgoingContent outgoingContent, CoroutineContext coroutineContext) {
        outgoingContent.getClass();
        coroutineContext.getClass();
        usk uskVarS = null;
        if (outgoingContent instanceof OutgoingContent.ByteArrayContent) {
            byte[] bArrBytes = ((OutgoingContent.ByteArrayContent) outgoingContent).getContent();
            s6t s6tVar = t6t.Companion;
            Pattern pattern = usk.e;
            try {
                uskVarS = eo1.s(String.valueOf(outgoingContent.getContentType()));
            } catch (IllegalArgumentException unused) {
            }
            int length = bArrBytes.length;
            s6tVar.getClass();
            return s6t.a(uskVarS, bArrBytes, 0, length);
        }
        if (outgoingContent instanceof OutgoingContent.ReadChannelContent) {
            return new StreamRequestBody(outgoingContent.getContentLength(), new om5((OutgoingContent.ReadChannelContent) outgoingContent, (byte) 1));
        }
        if (outgoingContent instanceof OutgoingContent.WriteChannelContent) {
            return new StreamRequestBody(outgoingContent.getContentLength(), new o0o(coroutineContext, (OutgoingContent.WriteChannelContent) outgoingContent, (byte) 3));
        }
        if (outgoingContent instanceof OutgoingContent.NoContent) {
            t6t.Companion.getClass();
            return s6t.a(null, new byte[0], 0, 0);
        }
        if (outgoingContent instanceof OutgoingContent.ContentWrapper) {
            return convertToOkHttpBody(((OutgoingContent.ContentWrapper) outgoingContent).getDelegate(), coroutineContext);
        }
        if (outgoingContent instanceof OutgoingContent.ProtocolUpgrade) {
            throw new UnsupportedContentTypeException(outgoingContent);
        }
        k530.a();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel convertToOkHttpBody$lambda$3(OutgoingContent outgoingContent) {
        return ((OutgoingContent.ReadChannelContent) outgoingContent).readFrom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel convertToOkHttpBody$lambda$4(CoroutineContext coroutineContext, OutgoingContent outgoingContent) {
        return ByteWriteChannelOperationsKt.writer$default((to6) z0f.b, coroutineContext, false, (Function2) new OkHttpEngineKt$convertToOkHttpBody$3$1(outgoingContent, null), 2, (Object) null).getChannel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n6t convertToOkHttpRequest(HttpRequestData httpRequestData, CoroutineContext coroutineContext) {
        m6t m6tVar = new m6t();
        m6tVar.h(httpRequestData.getUrl().getUrlString());
        UtilsKt.mergeHeaders(httpRequestData.getHeaders(), httpRequestData.getBody(), new w5l(m6tVar, (byte) 18));
        m6tVar.f(httpRequestData.getMethod().getValue(), o41.P(httpRequestData.getMethod().getValue()) ? convertToOkHttpBody(httpRequestData.getBody(), coroutineContext) : null);
        return m6tVar.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit convertToOkHttpRequest$lambda$1$lambda$0(m6t m6tVar, String str, String str2) {
        str.getClass();
        str2.getClass();
        if (str.equals(HttpHeaders.INSTANCE.getContentLength())) {
            return Unit.a;
        }
        m6tVar.a(str, str2);
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Throwable mapExceptions(Throwable th, HttpRequestData httpRequestData) {
        return th instanceof SocketTimeoutException ? HttpTimeoutKt.SocketTimeoutException(httpRequestData, th) : th;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final t2o setupTimeoutAttributes(t2o t2oVar, HttpTimeoutConfig httpTimeoutConfig) {
        Long connectTimeoutMillis = httpTimeoutConfig.get_connectTimeoutMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (connectTimeoutMillis != null) {
            t2oVar.d(HttpTimeoutKt.convertLongTimeoutToLongWithInfiniteAsZero(connectTimeoutMillis.longValue()), timeUnit);
        }
        Long socketTimeoutMillis = httpTimeoutConfig.get_socketTimeoutMillis();
        if (socketTimeoutMillis != null) {
            long jLongValue = socketTimeoutMillis.longValue();
            t2oVar.f(HttpTimeoutKt.convertLongTimeoutToLongWithInfiniteAsZero(jLongValue), timeUnit);
            t2oVar.A = ua20.c(RtspHeaders.Values.TIMEOUT, HttpTimeoutKt.convertLongTimeoutToLongWithInfiniteAsZero(jLongValue), timeUnit);
        }
        return t2oVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel toChannel(ym3 ym3Var, CoroutineContext coroutineContext, HttpRequestData httpRequestData) {
        return ByteWriteChannelOperationsKt.writer$default((to6) z0f.b, coroutineContext, false, (Function2) new AnonymousClass1(ym3Var, coroutineContext, httpRequestData, null), 2, (Object) null).getChannel();
    }
}
