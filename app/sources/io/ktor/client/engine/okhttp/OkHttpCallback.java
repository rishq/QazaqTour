package io.ktor.client.engine.okhttp;

import defpackage.c74;
import defpackage.ect;
import defpackage.gct;
import defpackage.hzg;
import defpackage.jw3;
import defpackage.kbt;
import defpackage.n1s;
import defpackage.xv3;
import io.ktor.client.request.HttpRequestData;
import java.io.IOException;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014¨\u0006\u0015"}, d2 = {"Lio/ktor/client/engine/okhttp/OkHttpCallback;", "Ljw3;", "Lio/ktor/client/request/HttpRequestData;", "requestData", "Lc74;", "Lkbt;", "continuation", "<init>", "(Lio/ktor/client/request/HttpRequestData;Lc74;)V", "Lxv3;", "call", "Ljava/io/IOException;", "e", "", "onFailure", "(Lxv3;Ljava/io/IOException;)V", "response", "onResponse", "(Lxv3;Lkbt;)V", "Lio/ktor/client/request/HttpRequestData;", "Lc74;", "ktor-client-okhttp"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class OkHttpCallback implements jw3 {
    private final c74 continuation;
    private final HttpRequestData requestData;

    public OkHttpCallback(HttpRequestData httpRequestData, c74 c74Var) {
        httpRequestData.getClass();
        c74Var.getClass();
        this.requestData = httpRequestData;
        this.continuation = c74Var;
    }

    @Override // defpackage.jw3
    public void onFailure(xv3 call, IOException e) {
        call.getClass();
        e.getClass();
        if (this.continuation.isCancelled()) {
            return;
        }
        c74 c74Var = this.continuation;
        ect ectVar = gct.c;
        c74Var.resumeWith(hzg.p(OkUtilsKt.mapOkHttpException(this.requestData, e)));
    }

    @Override // defpackage.jw3
    public void onResponse(xv3 call, kbt response) {
        call.getClass();
        response.getClass();
        if (((n1s) call).q) {
            return;
        }
        c74 c74Var = this.continuation;
        ect ectVar = gct.c;
        c74Var.resumeWith(response);
    }
}
