package com.mapbox.common.module.okhttp;

import com.mapbox.common.HttpRequestError;
import com.mapbox.common.ResponseReadStream;
import com.mapbox.common.http_backend.RequestObserver;
import com.mapbox.common.http_backend.ResponseData;
import defpackage.fm3;
import defpackage.kbt;
import defpackage.pbt;
import defpackage.vbh;
import defpackage.xv3;
import defpackage.ym3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u001a\u0010\n\u001a\u0016\u0012\b\u0012\u00060\u0002j\u0002`\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R(\u0010\n\u001a\u0016\u0012\b\u0012\u00060\u0002j\u0002`\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u0002`\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u00028\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/mapbox/common/module/okhttp/HttpCallback;", "Lcom/mapbox/common/module/okhttp/CallbackWrapper$RequestCallback;", "", "id", "Lcom/mapbox/common/http_backend/RequestObserver;", "observer", "Lkotlin/Function1;", "Lcom/mapbox/common/module/RequestId;", "", "Lcom/mapbox/common/module/RequestFinishedCallback;", "onRequestFinished", "<init>", "(JLcom/mapbox/common/http_backend/RequestObserver;Lkotlin/jvm/functions/Function1;)V", "Lcom/mapbox/common/HttpRequestError;", "error", "onFailure", "(Lcom/mapbox/common/HttpRequestError;)V", "Lxv3;", "call", "Lkbt;", "response", "onResponse", "(Lxv3;Lkbt;)V", "J", "Lcom/mapbox/common/http_backend/RequestObserver;", "Lkotlin/jvm/functions/Function1;", "chunkSize", "common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HttpCallback implements CallbackWrapper.RequestCallback {
    private final long chunkSize;
    private final long id;
    private final RequestObserver observer;
    private final Function1<Long, Unit> onRequestFinished;

    /* JADX WARN: Multi-variable type inference failed */
    public HttpCallback(long j, RequestObserver requestObserver, Function1<? super Long, Unit> function1) {
        requestObserver.getClass();
        function1.getClass();
        this.id = j;
        this.observer = requestObserver;
        this.onRequestFinished = function1;
        this.chunkSize = 65536L;
    }

    @Override // com.mapbox.common.module.okhttp.CallbackWrapper.RequestCallback
    public void onFailure(HttpRequestError error) {
        error.getClass();
        this.observer.onFailed(this.id, error);
    }

    @Override // com.mapbox.common.module.okhttp.CallbackWrapper.RequestCallback
    public void onResponse(xv3 call, kbt response) {
        call.getClass();
        response.getClass();
        try {
            fm3 fm3Var = new fm3();
            this.observer.onResponse(this.id, new ResponseData(HttpCallbackKt.generateOutputHeaders(response), response.e, new ResponseReadStream(fm3Var)));
            pbt pbtVar = response.h;
            if (pbtVar != null) {
                try {
                    ym3 ym3VarSource = pbtVar.source();
                    boolean z = false;
                    while (!z) {
                        long j = 0;
                        do {
                            try {
                                long j2 = ym3VarSource.read(fm3Var, this.chunkSize - j);
                                if (j2 == -1) {
                                    z = true;
                                    break;
                                } else {
                                    j += j2;
                                    if (j2 != 8192) {
                                        break;
                                    }
                                }
                            } catch (Throwable th) {
                                try {
                                    throw th;
                                } catch (Throwable th2) {
                                    vbh.o(ym3VarSource, th);
                                    throw th2;
                                }
                            }
                        } while (j < this.chunkSize);
                        if (j > 0) {
                            this.observer.onData(this.id);
                        }
                    }
                    Unit unit = Unit.a;
                    vbh.o(ym3VarSource, null);
                    pbtVar.close();
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        vbh.o(pbtVar, th3);
                        throw th4;
                    }
                }
            }
            this.observer.onSucceeded(this.id);
            this.onRequestFinished.invoke(Long.valueOf(this.id));
        } catch (Throwable th5) {
            this.onRequestFinished.invoke(Long.valueOf(this.id));
            throw th5;
        }
    }
}
