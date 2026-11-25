package io.ktor.server.engine;

import com.appsflyer.AppsFlyerProperties;
import defpackage.ceh;
import defpackage.doy;
import defpackage.pi9;
import defpackage.ssw;
import defpackage.tos;
import defpackage.uos;
import io.ktor.http.ContentType;
import io.ktor.http.HttpHeaders;
import io.ktor.http.cio.CIOMultipartDataBase;
import io.ktor.http.cio.internals.UnsupportedMediaTypeExceptionCIO;
import io.ktor.http.content.MultiPartData;
import io.ktor.server.application.PipelineCall;
import io.ktor.server.application.PipelineCallKt;
import io.ktor.server.plugins.UnsupportedMediaTypeException;
import io.ktor.server.request.ApplicationReceiveFunctionsKt;
import io.ktor.server.request.ApplicationRequestPropertiesKt;
import io.ktor.server.request.PipelineRequest;
import io.ktor.util.pipeline.PipelineContext;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.jvm.javaio.BlockingKt;
import io.ktor.utils.io.streams.StreamsKt;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a*\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0001H\u0080@¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\t\u001a\u00020\b*\f\u0012\u0002\b\u0003\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u0010\u001a\u00020\u000f*\u00020\u000b2\n\u0010\u000e\u001a\u00060\fj\u0002`\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/server/application/PipelineCall;", "query", "defaultPlatformTransformations", "(Lio/ktor/util/pipeline/PipelineContext;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteReadChannel;", "rc", "Lio/ktor/http/content/MultiPartData;", "multiPartData", "(Lio/ktor/util/pipeline/PipelineContext;Lio/ktor/utils/io/ByteReadChannel;)Lio/ktor/http/content/MultiPartData;", "Lssw;", "Ljava/nio/charset/Charset;", "Lio/ktor/utils/io/charsets/Charset;", "charset", "", "readTextWithCustomCharset", "(Lssw;Ljava/nio/charset/Charset;)Ljava/lang/String;", AppsFlyerProperties.CHANNEL, "Ljava/io/InputStream;", "receiveGuardedInputStream", "(Lio/ktor/utils/io/ByteReadChannel;)Ljava/io/InputStream;", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DefaultTransformJvmKt {
    public static final Object defaultPlatformTransformations(PipelineContext<Object, PipelineCall> pipelineContext, Object obj, Continuation<Object> continuation) {
        ByteReadChannel byteReadChannel = obj instanceof ByteReadChannel ? (ByteReadChannel) obj : null;
        if (byteReadChannel != null) {
            ceh type = PipelineCallKt.getReceiveType(pipelineContext.getContext()).getType();
            uos uosVar = tos.a;
            if (Intrinsics.f(type, uosVar.b(InputStream.class))) {
                return receiveGuardedInputStream(byteReadChannel);
            }
            if (Intrinsics.f(type, uosVar.b(MultiPartData.class))) {
                return multiPartData(pipelineContext, byteReadChannel);
            }
        }
        return null;
    }

    public static final MultiPartData multiPartData(PipelineContext<?, PipelineCall> pipelineContext, ByteReadChannel byteReadChannel) {
        pipelineContext.getClass();
        byteReadChannel.getClass();
        PipelineRequest request = pipelineContext.getContext().getRequest();
        HttpHeaders httpHeaders = HttpHeaders.INSTANCE;
        String strHeader = ApplicationRequestPropertiesKt.header(request, httpHeaders.getContentType());
        if (strHeader == null) {
            throw new UnsupportedMediaTypeException(null);
        }
        String strHeader2 = ApplicationRequestPropertiesKt.header(pipelineContext.getContext().getRequest(), httpHeaders.getContentLength());
        try {
            return new CIOMultipartDataBase(pipelineContext.getCoroutineContext().plus(pi9.c), byteReadChannel, strHeader, strHeader2 != null ? Long.valueOf(Long.parseLong(strHeader2)) : null, ApplicationReceiveFunctionsKt.getFormFieldLimit(pipelineContext.getContext()));
        } catch (UnsupportedMediaTypeExceptionCIO unused) {
            throw new UnsupportedMediaTypeException(ContentType.INSTANCE.parse(strHeader));
        }
    }

    public static final String readTextWithCustomCharset(ssw sswVar, Charset charset) {
        sswVar.getClass();
        charset.getClass();
        return doy.a(new InputStreamReader(StreamsKt.inputStream(sswVar), charset));
    }

    private static final InputStream receiveGuardedInputStream(ByteReadChannel byteReadChannel) {
        return BlockingKt.toInputStream$default(byteReadChannel, null, 1, null);
    }
}
