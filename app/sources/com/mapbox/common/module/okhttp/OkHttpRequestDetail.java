package com.mapbox.common.module.okhttp;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.mapbox.common.HttpRequestError;
import com.mapbox.common.module.RequestDetail;
import defpackage.xv3;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/mapbox/common/module/okhttp/OkHttpRequestDetail;", "Lcom/mapbox/common/module/RequestDetail;", "Lxv3;", "call", "Lcom/mapbox/common/module/okhttp/CallbackWrapper;", "callback", "<init>", "(Lxv3;Lcom/mapbox/common/module/okhttp/CallbackWrapper;)V", "", "start", "()V", "Lcom/mapbox/common/HttpRequestError;", "error", "cancel", "(Lcom/mapbox/common/HttpRequestError;)V", "Lxv3;", "getCall", "()Lxv3;", "Lcom/mapbox/common/module/okhttp/CallbackWrapper;", "getCallback", "()Lcom/mapbox/common/module/okhttp/CallbackWrapper;", "common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OkHttpRequestDetail implements RequestDetail {
    private final xv3 call;
    private final CallbackWrapper callback;

    public OkHttpRequestDetail(xv3 xv3Var, CallbackWrapper callbackWrapper) {
        xv3Var.getClass();
        callbackWrapper.getClass();
        this.call = xv3Var;
        this.callback = callbackWrapper;
    }

    @Override // com.mapbox.common.module.RequestDetail
    public void cancel(HttpRequestError error) {
        CallbackWrapper callbackWrapper = this.callback;
        if (error == null) {
            callbackWrapper.cancel();
        } else {
            callbackWrapper.cancel(error);
        }
    }

    public final xv3 getCall() {
        return this.call;
    }

    public final CallbackWrapper getCallback() {
        return this.callback;
    }

    @Override // com.mapbox.common.module.RequestDetail
    public void start() {
        FirebasePerfOkHttpClient.enqueue(this.call, this.callback);
    }
}
