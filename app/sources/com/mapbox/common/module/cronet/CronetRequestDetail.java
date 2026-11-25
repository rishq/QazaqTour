package com.mapbox.common.module.cronet;

import com.mapbox.common.HttpRequestError;
import com.mapbox.common.HttpRequestErrorType;
import com.mapbox.common.Scheduler;
import com.mapbox.common.Task;
import com.mapbox.common.module.RequestDetail;
import defpackage.d6e;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.UrlRequest;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00192\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0019B%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\tH\u0002J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\b\u0010\u0016\u001a\u00020\u0010H\u0016J\b\u0010\u0017\u001a\u00020\u0010H\u0016J\b\u0010\u0018\u001a\u00020\u0010H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/mapbox/common/module/cronet/CronetRequestDetail;", "Lcom/mapbox/common/module/RequestDetail;", "Lcom/mapbox/common/module/cronet/UrlCallback$StatusCallback;", "Lcom/mapbox/common/Task;", "request", "Lorg/chromium/net/UrlRequest;", "callback", "Lcom/mapbox/common/module/cronet/UrlCallback;", "timeoutSeconds", "", "scheduler", "Lcom/mapbox/common/Scheduler;", "(Lorg/chromium/net/UrlRequest;Lcom/mapbox/common/module/cronet/UrlCallback;JLcom/mapbox/common/Scheduler;)V", RtspHeaders.Values.TIMEOUT, "Lcom/mapbox/common/module/cronet/CronetTimeout;", "cancel", "", "error", "Lcom/mapbox/common/HttpRequestError;", "createTimeout", "seconds", "onDone", "onRead", "run", "start", "Companion", "common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CronetRequestDetail implements RequestDetail, UrlCallback.StatusCallback, Task {
    public static final long DEFAULT_READ_TIMEOUT = 60;
    private final UrlCallback callback;
    private final UrlRequest request;
    private final Scheduler scheduler;
    private CronetTimeout timeout;
    private long timeoutSeconds;

    public CronetRequestDetail(UrlRequest urlRequest, UrlCallback urlCallback, long j, Scheduler scheduler) {
        urlRequest.getClass();
        urlCallback.getClass();
        scheduler.getClass();
        this.request = urlRequest;
        this.callback = urlCallback;
        this.timeoutSeconds = j;
        this.scheduler = scheduler;
        if (j <= 0) {
            this.timeoutSeconds = 60L;
        }
    }

    private final CronetTimeout createTimeout(long seconds) {
        return new CronetTimeout(this.scheduler, seconds, this);
    }

    @Override // com.mapbox.common.module.RequestDetail
    public void cancel(HttpRequestError error) {
        if (error != null) {
            this.callback.setCancelReason(error);
        }
        this.request.cancel();
    }

    @Override // com.mapbox.common.module.cronet.UrlCallback.StatusCallback
    public void onDone() {
        CronetTimeout cronetTimeout = this.timeout;
        if (cronetTimeout != null) {
            cronetTimeout.cancel();
        } else {
            Intrinsics.l(RtspHeaders.Values.TIMEOUT);
            throw null;
        }
    }

    @Override // com.mapbox.common.module.cronet.UrlCallback.StatusCallback
    public void onRead() {
        CronetTimeout cronetTimeout = this.timeout;
        if (cronetTimeout != null) {
            cronetTimeout.resetDeadline();
        } else {
            Intrinsics.l(RtspHeaders.Values.TIMEOUT);
            throw null;
        }
    }

    @Override // com.mapbox.common.Task
    public void run() {
        if (this.request.isDone()) {
            return;
        }
        cancel(new HttpRequestError(HttpRequestErrorType.REQUEST_TIMED_OUT, d6e.r(new StringBuilder("Request timed out ("), " seconds)", this.timeoutSeconds)));
    }

    @Override // com.mapbox.common.module.RequestDetail
    public void start() {
        CronetTimeout cronetTimeoutCreateTimeout = createTimeout(this.timeoutSeconds);
        this.timeout = cronetTimeoutCreateTimeout;
        if (cronetTimeoutCreateTimeout == null) {
            Intrinsics.l(RtspHeaders.Values.TIMEOUT);
            throw null;
        }
        cronetTimeoutCreateTimeout.start();
        this.callback.getStatus(this);
        this.request.start();
    }
}
