package io.ktor.client.plugins;

import ch.qos.logback.core.net.SyslogConstants;
import com.mapbox.maps.MapView;
import defpackage.bwm;
import defpackage.ceh;
import defpackage.hct;
import defpackage.hzg;
import defpackage.k530;
import defpackage.le5;
import defpackage.lwx;
import defpackage.m7h;
import defpackage.n7h;
import defpackage.pf8;
import defpackage.ssw;
import defpackage.to6;
import defpackage.tos;
import defpackage.uos;
import defpackage.vo6;
import defpackage.y3e;
import io.ktor.client.HttpClient;
import io.ktor.client.call.HttpClientCall;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestPipeline;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseContainer;
import io.ktor.client.statement.HttpResponsePipeline;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.cio.CIOMultipartDataBase;
import io.ktor.http.content.MultiPartData;
import io.ktor.http.content.OutgoingContent;
import io.ktor.http.content.TextContent;
import io.ktor.util.logging.KtorSimpleLoggerJvmKt;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.util.reflect.TypeInfo;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelKt;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.DeprecationKt;
import io.ktor.utils.io.WriterJob;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a!\u0010\u0007\u001a\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b\"\u0018\u0010\u000b\u001a\u00060\tj\u0002`\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lio/ktor/client/HttpClient;", "", "defaultTransformers", "(Lio/ktor/client/HttpClient;)V", "", "contentLength", "bytes", "checkContentLength", "(Ljava/lang/Long;J)V", "Lorg/slf4j/Logger;", "Lio/ktor/util/logging/Logger;", "LOGGER", "Lorg/slf4j/Logger;", "ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DefaultTransformKt {
    private static final Logger LOGGER = KtorSimpleLoggerJvmKt.KtorSimpleLogger("io.ktor.client.plugins.defaultTransformers");

    /* JADX INFO: renamed from: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "body"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1", f = "DefaultTransform.kt", l = {MapView.DEFAULT_FPS}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends lwx implements y3e {
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        @Override // defpackage.y3e
        public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = pipelineContext;
            anonymousClass1.L$1 = obj;
            return anonymousClass1.invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            OutgoingContent outgoingContentPlatformRequestDefaultTransform;
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                final PipelineContext pipelineContext = (PipelineContext) this.L$0;
                final Object obj2 = this.L$1;
                HeadersBuilder headers = ((HttpRequestBuilder) pipelineContext.getContext()).getHeaders();
                HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
                if (headers.get(httpHeaders.getAccept()) == null) {
                    ((HttpRequestBuilder) pipelineContext.getContext()).getHeaders().append(httpHeaders.getAccept(), "*/*");
                }
                final ContentType contentType = HttpMessagePropertiesKt.contentType((HttpMessageBuilder) pipelineContext.getContext());
                if (obj2 instanceof String) {
                    String str = (String) obj2;
                    if (contentType == null) {
                        contentType = ContentType.Text.INSTANCE.getPlain();
                    }
                    outgoingContentPlatformRequestDefaultTransform = new TextContent(str, contentType, null, 4, null);
                } else if (obj2 instanceof byte[]) {
                    outgoingContentPlatformRequestDefaultTransform = new OutgoingContent.ByteArrayContent(contentType, obj2) { // from class: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1$content$1
                        final /* synthetic */ Object $body;
                        private final long contentLength;
                        private final ContentType contentType;

                        {
                            this.$body = obj2;
                            this.contentType = contentType == null ? ContentType.Application.INSTANCE.getOctetStream() : contentType;
                            this.contentLength = ((byte[]) obj2).length;
                        }

                        @Override // io.ktor.http.content.OutgoingContent.ByteArrayContent
                        /* JADX INFO: renamed from: bytes */
                        public byte[] getContent() {
                            return (byte[]) this.$body;
                        }

                        @Override // io.ktor.http.content.OutgoingContent
                        public Long getContentLength() {
                            return Long.valueOf(this.contentLength);
                        }

                        @Override // io.ktor.http.content.OutgoingContent
                        public ContentType getContentType() {
                            return this.contentType;
                        }
                    };
                } else if (obj2 instanceof ByteReadChannel) {
                    outgoingContentPlatformRequestDefaultTransform = new OutgoingContent.ReadChannelContent(pipelineContext, contentType, obj2) { // from class: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$1$content$2
                        final /* synthetic */ Object $body;
                        private final Long contentLength;
                        private final ContentType contentType;

                        {
                            this.$body = obj2;
                            String str2 = pipelineContext.getContext().getHeaders().get(HttpHeaders.INSTANCE.getContentLength());
                            this.contentLength = str2 != null ? Long.valueOf(Long.parseLong(str2)) : null;
                            this.contentType = contentType == null ? ContentType.Application.INSTANCE.getOctetStream() : contentType;
                        }

                        @Override // io.ktor.http.content.OutgoingContent
                        public Long getContentLength() {
                            return this.contentLength;
                        }

                        @Override // io.ktor.http.content.OutgoingContent
                        public ContentType getContentType() {
                            return this.contentType;
                        }

                        @Override // io.ktor.http.content.OutgoingContent.ReadChannelContent
                        public ByteReadChannel readFrom() {
                            return (ByteReadChannel) this.$body;
                        }
                    };
                } else {
                    outgoingContentPlatformRequestDefaultTransform = obj2 instanceof OutgoingContent ? (OutgoingContent) obj2 : DefaultTransformersJvmKt.platformRequestDefaultTransform(contentType, (HttpRequestBuilder) pipelineContext.getContext(), obj2);
                }
                if ((outgoingContentPlatformRequestDefaultTransform != null ? outgoingContentPlatformRequestDefaultTransform.getContentType() : null) != null) {
                    ((HttpRequestBuilder) pipelineContext.getContext()).getHeaders().remove(httpHeaders.getContentType());
                    DefaultTransformKt.LOGGER.trace("Transformed with default transformers request body for " + ((HttpRequestBuilder) pipelineContext.getContext()).getUrl() + " from " + tos.a.b(obj2.getClass()));
                    this.L$0 = null;
                    this.label = 1;
                    if (pipelineContext.proceedWith(outgoingContentPlatformRequestDefaultTransform, this) == vo6Var) {
                        return vo6Var;
                    }
                }
            } else {
                if (i != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "Lio/ktor/client/statement/HttpResponseContainer;", "Lio/ktor/client/call/HttpClientCall;", "<destruct>"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.plugins.DefaultTransformKt$defaultTransformers$2", f = "DefaultTransform.kt", l = {71, 75, 75, SyslogConstants.LOG_AUTHPRIV, SyslogConstants.LOG_AUTHPRIV, 84, 91, 115, SyslogConstants.LOG_CLOCK, SyslogConstants.LOG_LOCAL1}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends lwx implements y3e {
        final /* synthetic */ HttpClient $this_defaultTransformers;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(HttpClient httpClient, Continuation<? super AnonymousClass2> continuation) {
            super(3, continuation);
            this.$this_defaultTransformers = httpClient;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1$lambda$0(le5 le5Var) {
            ((n7h) le5Var).f0();
            return Unit.a;
        }

        @Override // defpackage.y3e
        public final Object invoke(PipelineContext<HttpResponseContainer, HttpClientCall> pipelineContext, HttpResponseContainer httpResponseContainer, Continuation<? super Unit> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$this_defaultTransformers, continuation);
            anonymousClass2.L$0 = pipelineContext;
            anonymousClass2.L$1 = httpResponseContainer;
            return anonymousClass2.invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x033d  */
        /* JADX WARN: Code duplicated, block: B:37:0x0168  */
        /* JADX WARN: Code duplicated, block: B:52:0x01cd  */
        /* JADX WARN: Code duplicated, block: B:56:0x01e6  */
        /* JADX WARN: Code duplicated, block: B:97:0x0335  */
        /* JADX WARN: Instruction removed from duplicated block: B:100:0x033d, please report this as an issue */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) throws Throwable {
            PipelineContext pipelineContext;
            TypeInfo expectedType;
            Object remaining;
            PipelineContext pipelineContext2;
            TypeInfo typeInfo;
            Object objProceedWith;
            TypeInfo typeInfo2;
            Object objProceedWith2;
            Object objProceedWith3;
            Object byteArray;
            PipelineContext pipelineContext3;
            Object remaining2;
            PipelineContext pipelineContext4;
            TypeInfo typeInfo3;
            Object objProceedWith4;
            Object objProceedWith5;
            Object objProceedWith6;
            byte[] bArr;
            Long lContentLength;
            Object objProceedWith7;
            TypeInfo typeInfo4;
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            Object obj2 = null;
            switch (this.label) {
                case 0:
                    hzg.W(obj);
                    pipelineContext = (PipelineContext) this.L$0;
                    HttpResponseContainer httpResponseContainer = (HttpResponseContainer) this.L$1;
                    expectedType = httpResponseContainer.getExpectedType();
                    Object response = httpResponseContainer.getResponse();
                    if (!(response instanceof ByteReadChannel)) {
                        return Unit.a;
                    }
                    HttpResponse response2 = ((HttpClientCall) pipelineContext.getContext()).getResponse();
                    ceh type = expectedType.getType();
                    uos uosVar = tos.a;
                    if (Intrinsics.f(type, uosVar.b(Unit.class))) {
                        ByteReadChannelKt.cancel((ByteReadChannel) response);
                        HttpResponseContainer httpResponseContainer2 = new HttpResponseContainer(expectedType, Unit.a);
                        this.L$0 = pipelineContext;
                        this.L$1 = expectedType;
                        this.label = 1;
                        objProceedWith4 = pipelineContext.proceedWith(httpResponseContainer2, this);
                        if (objProceedWith4 != vo6Var) {
                            typeInfo2 = expectedType;
                            obj2 = (HttpResponseContainer) objProceedWith4;
                            expectedType = typeInfo2;
                            if (obj2 != null) {
                                DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                            }
                            return Unit.a;
                        }
                    } else if (Intrinsics.f(type, uosVar.b(Integer.TYPE))) {
                        this.L$0 = pipelineContext;
                        this.L$1 = expectedType;
                        this.L$2 = pipelineContext;
                        this.L$3 = expectedType;
                        this.label = 2;
                        remaining2 = ByteReadChannelOperationsKt.readRemaining((ByteReadChannel) response, this);
                        if (remaining2 != vo6Var) {
                            pipelineContext4 = pipelineContext;
                            typeInfo3 = expectedType;
                            HttpResponseContainer httpResponseContainer3 = new HttpResponseContainer(expectedType, new Integer(Integer.parseInt(DeprecationKt.readText((ssw) remaining2))));
                            this.L$0 = pipelineContext;
                            this.L$1 = typeInfo3;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 3;
                            objProceedWith5 = pipelineContext4.proceedWith(httpResponseContainer3, this);
                            if (objProceedWith5 != vo6Var) {
                                typeInfo2 = typeInfo3;
                                obj2 = (HttpResponseContainer) objProceedWith5;
                                expectedType = typeInfo2;
                                if (obj2 != null) {
                                    DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                                }
                                return Unit.a;
                            }
                        }
                    } else if (Intrinsics.f(type, uosVar.b(ssw.class)) || Intrinsics.f(type, uosVar.b(ssw.class))) {
                        this.L$0 = pipelineContext;
                        this.L$1 = expectedType;
                        this.L$2 = pipelineContext;
                        this.L$3 = expectedType;
                        this.label = 4;
                        remaining = ByteReadChannelOperationsKt.readRemaining((ByteReadChannel) response, this);
                        if (remaining != vo6Var) {
                            pipelineContext2 = pipelineContext;
                            typeInfo = expectedType;
                            HttpResponseContainer httpResponseContainer4 = new HttpResponseContainer(expectedType, remaining);
                            this.L$0 = pipelineContext;
                            this.L$1 = typeInfo;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.label = 5;
                            objProceedWith6 = pipelineContext2.proceedWith(httpResponseContainer4, this);
                            if (objProceedWith6 != vo6Var) {
                                typeInfo2 = typeInfo;
                                obj2 = (HttpResponseContainer) objProceedWith6;
                                expectedType = typeInfo2;
                                if (obj2 != null) {
                                    DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                                }
                                return Unit.a;
                            }
                        }
                    } else if (Intrinsics.f(type, uosVar.b(byte[].class))) {
                        this.L$0 = pipelineContext;
                        this.L$1 = expectedType;
                        this.label = 6;
                        byteArray = ByteReadChannelOperationsKt.toByteArray((ByteReadChannel) response, this);
                        if (byteArray != vo6Var) {
                            pipelineContext3 = pipelineContext;
                            bArr = (byte[]) byteArray;
                            lContentLength = HttpMessagePropertiesKt.contentLength(((HttpClientCall) pipelineContext3.getContext()).getResponse());
                            if (!Intrinsics.f(((HttpClientCall) pipelineContext3.getContext()).getRequest().getMethod(), HttpMethod.INSTANCE.getHead())) {
                                DefaultTransformKt.checkContentLength(lContentLength, bArr.length);
                            }
                            HttpResponseContainer httpResponseContainer5 = new HttpResponseContainer(expectedType, bArr);
                            this.L$0 = pipelineContext3;
                            this.L$1 = expectedType;
                            this.label = 7;
                            objProceedWith7 = pipelineContext3.proceedWith(httpResponseContainer5, this);
                            if (objProceedWith7 != vo6Var) {
                                typeInfo4 = expectedType;
                                expectedType = typeInfo4;
                                pipelineContext = pipelineContext3;
                                obj2 = (HttpResponseContainer) objProceedWith7;
                                if (obj2 != null) {
                                    DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                                }
                                return Unit.a;
                            }
                        }
                    } else if (Intrinsics.f(type, uosVar.b(ByteReadChannel.class))) {
                        n7h n7hVar = new n7h((m7h) response2.getCoroutineContext().get(hct.j));
                        WriterJob writerJobWriter$default = ByteWriteChannelOperationsKt.writer$default((to6) pipelineContext, this.$this_defaultTransformers.getCoroutineContext(), false, (Function2) new DefaultTransformKt$defaultTransformers$2$result$channel$1(response, response2, null), 2, (Object) null);
                        ByteWriteChannelOperationsKt.invokeOnCompletion(writerJobWriter$default, new a(n7hVar, (byte) 0));
                        HttpResponseContainer httpResponseContainer6 = new HttpResponseContainer(expectedType, writerJobWriter$default.getChannel());
                        this.L$0 = pipelineContext;
                        this.L$1 = expectedType;
                        this.label = 8;
                        objProceedWith3 = pipelineContext.proceedWith(httpResponseContainer6, this);
                        if (objProceedWith3 != vo6Var) {
                            typeInfo2 = expectedType;
                            obj2 = (HttpResponseContainer) objProceedWith3;
                            expectedType = typeInfo2;
                            if (obj2 != null) {
                                DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                            }
                            return Unit.a;
                        }
                    } else {
                        if (!Intrinsics.f(type, uosVar.b(HttpStatusCode.class))) {
                            if (Intrinsics.f(type, uosVar.b(MultiPartData.class))) {
                                Headers headers = ((HttpClientCall) pipelineContext.getContext()).getResponse().getHeaders();
                                HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
                                String str = headers.get(httpHeaders.getContentType());
                                if (str == null) {
                                    k530.f("No content type provided for multipart");
                                    return null;
                                }
                                ContentType contentType = ContentType.INSTANCE.parse(str);
                                if (!contentType.match(ContentType.MultiPart.INSTANCE.getFormData())) {
                                    bwm.m(contentType, "Expected multipart/form-data, got ");
                                    return null;
                                }
                                String str2 = ((HttpClientCall) pipelineContext.getContext()).getResponse().getHeaders().get(httpHeaders.getContentLength());
                                HttpResponseContainer httpResponseContainer7 = new HttpResponseContainer(expectedType, new CIOMultipartDataBase(pipelineContext.getCoroutineContext(), (ByteReadChannel) response, str, str2 != null ? new Long(Long.parseLong(str2)) : null, 0L, 16, null));
                                this.L$0 = pipelineContext;
                                this.L$1 = expectedType;
                                this.label = 10;
                                objProceedWith = pipelineContext.proceedWith(httpResponseContainer7, this);
                                if (objProceedWith != vo6Var) {
                                    typeInfo2 = expectedType;
                                    obj2 = (HttpResponseContainer) objProceedWith;
                                    expectedType = typeInfo2;
                                }
                            }
                            if (obj2 != null) {
                                DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                            }
                            return Unit.a;
                        }
                        ByteReadChannelKt.cancel((ByteReadChannel) response);
                        HttpResponseContainer httpResponseContainer8 = new HttpResponseContainer(expectedType, response2.getStatus());
                        this.L$0 = pipelineContext;
                        this.L$1 = expectedType;
                        this.label = 9;
                        objProceedWith2 = pipelineContext.proceedWith(httpResponseContainer8, this);
                        if (objProceedWith2 != vo6Var) {
                            typeInfo2 = expectedType;
                            obj2 = (HttpResponseContainer) objProceedWith2;
                            expectedType = typeInfo2;
                            if (obj2 != null) {
                                DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                            }
                            return Unit.a;
                        }
                    }
                    return vo6Var;
                case 1:
                    typeInfo2 = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext5 = (PipelineContext) this.L$0;
                    hzg.W(obj);
                    pipelineContext = pipelineContext5;
                    objProceedWith4 = obj;
                    obj2 = (HttpResponseContainer) objProceedWith4;
                    expectedType = typeInfo2;
                    if (obj2 != null) {
                        DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                    }
                    return Unit.a;
                case 2:
                    TypeInfo typeInfo5 = (TypeInfo) this.L$3;
                    PipelineContext pipelineContext6 = (PipelineContext) this.L$2;
                    typeInfo3 = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext7 = (PipelineContext) this.L$0;
                    hzg.W(obj);
                    pipelineContext4 = pipelineContext6;
                    pipelineContext = pipelineContext7;
                    expectedType = typeInfo5;
                    remaining2 = obj;
                    HttpResponseContainer httpResponseContainer9 = new HttpResponseContainer(expectedType, new Integer(Integer.parseInt(DeprecationKt.readText((ssw) remaining2))));
                    this.L$0 = pipelineContext;
                    this.L$1 = typeInfo3;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 3;
                    objProceedWith5 = pipelineContext4.proceedWith(httpResponseContainer9, this);
                    if (objProceedWith5 != vo6Var) {
                        typeInfo2 = typeInfo3;
                        obj2 = (HttpResponseContainer) objProceedWith5;
                        expectedType = typeInfo2;
                        if (obj2 != null) {
                            DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                        }
                        return Unit.a;
                    }
                    return vo6Var;
                case 3:
                    typeInfo2 = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext8 = (PipelineContext) this.L$0;
                    hzg.W(obj);
                    pipelineContext = pipelineContext8;
                    objProceedWith5 = obj;
                    obj2 = (HttpResponseContainer) objProceedWith5;
                    expectedType = typeInfo2;
                    if (obj2 != null) {
                        DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                    }
                    return Unit.a;
                case 4:
                    TypeInfo typeInfo6 = (TypeInfo) this.L$3;
                    PipelineContext pipelineContext9 = (PipelineContext) this.L$2;
                    typeInfo = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext10 = (PipelineContext) this.L$0;
                    hzg.W(obj);
                    pipelineContext2 = pipelineContext9;
                    pipelineContext = pipelineContext10;
                    expectedType = typeInfo6;
                    remaining = obj;
                    HttpResponseContainer httpResponseContainer10 = new HttpResponseContainer(expectedType, remaining);
                    this.L$0 = pipelineContext;
                    this.L$1 = typeInfo;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 5;
                    objProceedWith6 = pipelineContext2.proceedWith(httpResponseContainer10, this);
                    if (objProceedWith6 != vo6Var) {
                        typeInfo2 = typeInfo;
                        obj2 = (HttpResponseContainer) objProceedWith6;
                        expectedType = typeInfo2;
                        if (obj2 != null) {
                            DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                        }
                        return Unit.a;
                    }
                    return vo6Var;
                case 5:
                    typeInfo2 = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext11 = (PipelineContext) this.L$0;
                    hzg.W(obj);
                    pipelineContext = pipelineContext11;
                    objProceedWith6 = obj;
                    obj2 = (HttpResponseContainer) objProceedWith6;
                    expectedType = typeInfo2;
                    if (obj2 != null) {
                        DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                    }
                    return Unit.a;
                case 6:
                    TypeInfo typeInfo7 = (TypeInfo) this.L$1;
                    pipelineContext3 = (PipelineContext) this.L$0;
                    hzg.W(obj);
                    expectedType = typeInfo7;
                    byteArray = obj;
                    bArr = (byte[]) byteArray;
                    lContentLength = HttpMessagePropertiesKt.contentLength(((HttpClientCall) pipelineContext3.getContext()).getResponse());
                    if (!Intrinsics.f(((HttpClientCall) pipelineContext3.getContext()).getRequest().getMethod(), HttpMethod.INSTANCE.getHead())) {
                        DefaultTransformKt.checkContentLength(lContentLength, bArr.length);
                    }
                    HttpResponseContainer httpResponseContainer11 = new HttpResponseContainer(expectedType, bArr);
                    this.L$0 = pipelineContext3;
                    this.L$1 = expectedType;
                    this.label = 7;
                    objProceedWith7 = pipelineContext3.proceedWith(httpResponseContainer11, this);
                    if (objProceedWith7 != vo6Var) {
                        typeInfo4 = expectedType;
                        expectedType = typeInfo4;
                        pipelineContext = pipelineContext3;
                        obj2 = (HttpResponseContainer) objProceedWith7;
                        if (obj2 != null) {
                            DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                        }
                        return Unit.a;
                    }
                    return vo6Var;
                case 7:
                    typeInfo4 = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext12 = (PipelineContext) this.L$0;
                    hzg.W(obj);
                    pipelineContext3 = pipelineContext12;
                    objProceedWith7 = obj;
                    expectedType = typeInfo4;
                    pipelineContext = pipelineContext3;
                    obj2 = (HttpResponseContainer) objProceedWith7;
                    if (obj2 != null) {
                        DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                    }
                    return Unit.a;
                case 8:
                    typeInfo2 = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext13 = (PipelineContext) this.L$0;
                    hzg.W(obj);
                    pipelineContext = pipelineContext13;
                    objProceedWith3 = obj;
                    obj2 = (HttpResponseContainer) objProceedWith3;
                    expectedType = typeInfo2;
                    if (obj2 != null) {
                        DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                    }
                    return Unit.a;
                case 9:
                    typeInfo2 = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext14 = (PipelineContext) this.L$0;
                    hzg.W(obj);
                    pipelineContext = pipelineContext14;
                    objProceedWith2 = obj;
                    obj2 = (HttpResponseContainer) objProceedWith2;
                    expectedType = typeInfo2;
                    if (obj2 != null) {
                        DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                    }
                    return Unit.a;
                case 10:
                    typeInfo2 = (TypeInfo) this.L$1;
                    PipelineContext pipelineContext15 = (PipelineContext) this.L$0;
                    hzg.W(obj);
                    pipelineContext = pipelineContext15;
                    objProceedWith = obj;
                    obj2 = (HttpResponseContainer) objProceedWith;
                    expectedType = typeInfo2;
                    if (obj2 != null) {
                        DefaultTransformKt.LOGGER.trace("Transformed with default transformers response body for " + ((HttpClientCall) pipelineContext.getContext()).getRequest().getUrl() + " to " + expectedType.getType());
                    }
                    return Unit.a;
                default:
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkContentLength(Long l, long j) {
        if (l == null || l.longValue() == j) {
            return;
        }
        throw new IllegalStateException(("Content-Length mismatch: expected " + l + " bytes, but received " + j + " bytes").toString());
    }

    public static final void defaultTransformers(HttpClient httpClient) {
        httpClient.getClass();
        httpClient.getRequestPipeline().intercept(HttpRequestPipeline.INSTANCE.getRender(), new AnonymousClass1(null));
        httpClient.getResponsePipeline().intercept(HttpResponsePipeline.INSTANCE.getParse(), new AnonymousClass2(httpClient, null));
        DefaultTransformersJvmKt.platformResponseDefaultTransformers(httpClient);
    }
}
