package com.mapbox.common.module.cronet;

import com.mapbox.common.HttpRequestError;
import com.mapbox.common.HttpRequestErrorType;
import com.mapbox.common.NetworkUsageMetricsMeter;
import com.mapbox.common.ResponseReadStream;
import com.mapbox.common.http_backend.RequestObserver;
import com.mapbox.common.http_backend.ResponseData;
import defpackage.fm3;
import defpackage.rjk;
import defpackage.unh;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.chromium.net.CronetException;
import org.chromium.net.NetworkException;
import org.chromium.net.UrlRequest;
import org.chromium.net.UrlResponseInfo;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001:\u0001?B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\u0010\n\u001a\u0016\u0012\b\u0012\u00060\u0002j\u0002`\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\t¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\u0011\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001e\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010 \u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b \u0010!J-\u0010$\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J#\u0010&\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b&\u0010!J-\u0010)\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010(\u001a\u0004\u0018\u00010'H\u0016¢\u0006\u0004\b)\u0010*J#\u0010+\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b+\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R(\u0010\n\u001a\u0016\u0012\b\u0012\u00060\u0002j\u0002`\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082D¢\u0006\u0006\n\u0004\b0\u00101R\u0016\u00103\u001a\u0002028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001e\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0013088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010;\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\b0\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006@"}, d2 = {"Lcom/mapbox/common/module/cronet/UrlCallback;", "Lorg/chromium/net/UrlRequest$Callback;", "", "id", "Lcom/mapbox/common/http_backend/RequestObserver;", "observer", "Lkotlin/Function1;", "Lcom/mapbox/common/module/RequestId;", "", "Lcom/mapbox/common/module/RequestFinishedCallback;", "onRequestFinished", "<init>", "(JLcom/mapbox/common/http_backend/RequestObserver;Lkotlin/jvm/functions/Function1;)V", "Lorg/chromium/net/UrlRequest;", "request", "Lkotlin/Function0;", "callback", "runCallback", "(Lorg/chromium/net/UrlRequest;Lkotlin/jvm/functions/Function0;)V", "Lcom/mapbox/common/HttpRequestError;", "reason", "setCancelReason", "(Lcom/mapbox/common/HttpRequestError;)V", "Lcom/mapbox/common/module/cronet/UrlCallback$StatusCallback;", "getStatus", "(Lcom/mapbox/common/module/cronet/UrlCallback$StatusCallback;)V", "Lorg/chromium/net/UrlResponseInfo;", "info", "", "newLocationUrl", "onRedirectReceived", "(Lorg/chromium/net/UrlRequest;Lorg/chromium/net/UrlResponseInfo;Ljava/lang/String;)V", "onResponseStarted", "(Lorg/chromium/net/UrlRequest;Lorg/chromium/net/UrlResponseInfo;)V", "Ljava/nio/ByteBuffer;", "byteBuffer", "onReadCompleted", "(Lorg/chromium/net/UrlRequest;Lorg/chromium/net/UrlResponseInfo;Ljava/nio/ByteBuffer;)V", "onSucceeded", "Lorg/chromium/net/CronetException;", "exception", "onFailed", "(Lorg/chromium/net/UrlRequest;Lorg/chromium/net/UrlResponseInfo;Lorg/chromium/net/CronetException;)V", "onCanceled", "J", "Lcom/mapbox/common/http_backend/RequestObserver;", "Lkotlin/jvm/functions/Function1;", "", "chunkSize", "I", "", "failed", "Z", "Lfm3;", "intermediateBuffer", "Lfm3;", "Ljava/util/concurrent/atomic/AtomicReference;", "cancelReason", "Ljava/util/concurrent/atomic/AtomicReference;", "statusCallback", "Lcom/mapbox/common/module/cronet/UrlCallback$StatusCallback;", "notifyObserverOnData", "Lkotlin/jvm/functions/Function0;", "StatusCallback", "common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class UrlCallback extends UrlRequest.Callback {
    private AtomicReference<HttpRequestError> cancelReason;
    private final int chunkSize;
    private boolean failed;
    private final long id;
    private final fm3 intermediateBuffer;
    private final Function0<Unit> notifyObserverOnData;
    private final RequestObserver observer;
    private final Function1<Long, Unit> onRequestFinished;
    private StatusCallback statusCallback;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lcom/mapbox/common/module/cronet/UrlCallback$StatusCallback;", "", "onDone", "", "onRead", "common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface StatusCallback {
        void onDone();

        void onRead();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public UrlCallback(long j, RequestObserver requestObserver, Function1<? super Long, Unit> function1) {
        requestObserver.getClass();
        function1.getClass();
        this.id = j;
        this.observer = requestObserver;
        this.onRequestFinished = function1;
        this.chunkSize = AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        this.intermediateBuffer = new fm3();
        this.cancelReason = new AtomicReference<>(null);
        this.notifyObserverOnData = new UrlCallback$notifyObserverOnData$1(this);
    }

    private final void runCallback(UrlRequest request, Function0<Unit> callback) {
        try {
            if (this.failed) {
                return;
            }
            callback.invoke();
        } catch (Exception e) {
            if (request != null ? request.isDone() : false) {
                return;
            }
            setCancelReason(new HttpRequestError(HttpRequestErrorType.OTHER_ERROR, "Exception during callback: " + e));
            if (request != null) {
                request.cancel();
            }
        }
    }

    public final void getStatus(StatusCallback callback) {
        callback.getClass();
        this.statusCallback = callback;
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onCanceled(UrlRequest request, UrlResponseInfo info) {
        HttpRequestError httpRequestError = this.cancelReason.get();
        if (httpRequestError == null) {
            httpRequestError = new HttpRequestError(HttpRequestErrorType.REQUEST_CANCELLED, "Request cancelled");
        }
        runCallback(request, new AnonymousClass1(httpRequestError));
        StatusCallback statusCallback = this.statusCallback;
        if (statusCallback != null) {
            statusCallback.onDone();
        }
        this.onRequestFinished.invoke(Long.valueOf(this.id));
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onFailed(UrlRequest request, UrlResponseInfo info, CronetException exception) {
        String message;
        HttpRequestErrorType httpRequestErrorType = HttpRequestErrorType.OTHER_ERROR;
        if (exception instanceof NetworkException) {
            HttpRequestErrorType httpRequestErrorType2 = HttpRequestErrorType.CONNECTION_ERROR;
            int errorCode = ((NetworkException) exception).getErrorCode();
            if (errorCode == 4 || errorCode == 6) {
                httpRequestErrorType = HttpRequestErrorType.REQUEST_TIMED_OUT;
            } else if (errorCode != 11) {
                httpRequestErrorType = httpRequestErrorType2;
            }
        }
        if (exception != null) {
            message = exception.getMessage();
            if (message == null) {
                message = "Exception of type ".concat(exception.getClass().getSimpleName());
            }
        } else {
            message = "No info";
        }
        runCallback(request, new C03091(new HttpRequestError(httpRequestErrorType, "Couldn't connect to server: ".concat(message))));
        StatusCallback statusCallback = this.statusCallback;
        if (statusCallback != null) {
            statusCallback.onDone();
        }
        this.onRequestFinished.invoke(Long.valueOf(this.id));
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onReadCompleted(UrlRequest request, UrlResponseInfo info, ByteBuffer byteBuffer) {
        int i;
        int iWrite;
        byteBuffer.getClass();
        byteBuffer.flip();
        try {
            synchronized (this) {
                i = 0;
                do {
                    iWrite = this.intermediateBuffer.write(byteBuffer);
                    i += iWrite;
                } while (iWrite > 0);
                Unit unit = Unit.a;
            }
            byteBuffer.clear();
            request.getClass();
            request.read(byteBuffer);
            if (i > 0) {
                StatusCallback statusCallback = this.statusCallback;
                if (statusCallback != null) {
                    statusCallback.onRead();
                }
                runCallback(request, this.notifyObserverOnData);
            }
        } catch (IOException e) {
            setCancelReason(new HttpRequestError(HttpRequestErrorType.OTHER_ERROR, "Error reading network buffer: " + e));
            if (request != null) {
                request.cancel();
            }
        }
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onRedirectReceived(UrlRequest request, UrlResponseInfo info, String newLocationUrl) {
        if (request != null) {
            request.followRedirect();
        }
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onResponseStarted(UrlRequest request, UrlResponseInfo info) {
        if (request == null || info == null) {
            if (request != null) {
                request.cancel();
                return;
            }
            return;
        }
        Map<String, List<String>> allHeaders = info.getAllHeaders();
        allHeaders.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, List<String>> entry : allHeaders.entrySet()) {
            if (entry.getValue().size() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(rjk.a(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            key.getClass();
            String lowerCase = ((String) key).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            linkedHashMap2.put(lowerCase, entry2.getValue());
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(rjk.a(linkedHashMap2.size()));
        for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
            linkedHashMap3.put(entry3.getKey(), (String) ((List) entry3.getValue()).get(0));
        }
        HashMap map = new HashMap(linkedHashMap3);
        NetworkUsageMetricsMeter.onHttpCodeReceived(info.getHttpStatusCode());
        runCallback(request, new C03101(map, info));
        request.read(ByteBuffer.allocateDirect(this.chunkSize));
    }

    @Override // org.chromium.net.UrlRequest.Callback
    public void onSucceeded(UrlRequest request, UrlResponseInfo info) {
        runCallback(request, new C03111());
        StatusCallback statusCallback = this.statusCallback;
        if (statusCallback != null) {
            statusCallback.onDone();
        }
        this.onRequestFinished.invoke(Long.valueOf(this.id));
    }

    public final void setCancelReason(HttpRequestError reason) {
        reason.getClass();
        this.cancelReason.set(reason);
    }

    /* JADX INFO: renamed from: com.mapbox.common.module.cronet.UrlCallback$onSucceeded$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C03111 extends unh implements Function0<Unit> {
        public C03111() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m339invoke() {
            UrlCallback.this.observer.onSucceeded(UrlCallback.this.id);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m339invoke();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.common.module.cronet.UrlCallback$onCanceled$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class AnonymousClass1 extends unh implements Function0<Unit> {
        final /* synthetic */ HttpRequestError $reason;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HttpRequestError httpRequestError) {
            super(0);
            this.$reason = httpRequestError;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m336invoke() {
            UrlCallback.this.failed = true;
            UrlCallback.this.observer.onFailed(UrlCallback.this.id, this.$reason);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m336invoke();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.common.module.cronet.UrlCallback$onFailed$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C03091 extends unh implements Function0<Unit> {
        final /* synthetic */ HttpRequestError $error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03091(HttpRequestError httpRequestError) {
            super(0);
            this.$error = httpRequestError;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m337invoke() {
            UrlCallback.this.failed = true;
            UrlCallback.this.observer.onFailed(UrlCallback.this.id, this.$error);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m337invoke();
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.mapbox.common.module.cronet.UrlCallback$onResponseStarted$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C03101 extends unh implements Function0<Unit> {
        final /* synthetic */ HashMap<String, String> $headers;
        final /* synthetic */ UrlResponseInfo $info;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03101(HashMap<String, String> map, UrlResponseInfo urlResponseInfo) {
            super(0);
            this.$headers = map;
            this.$info = urlResponseInfo;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m338invoke() {
            UrlCallback.this.observer.onResponse(UrlCallback.this.id, new ResponseData(this.$headers, this.$info.getHttpStatusCode(), new ResponseReadStream(UrlCallback.this.intermediateBuffer)));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m338invoke();
            return Unit.a;
        }
    }
}
