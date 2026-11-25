package com.mapbox.common.module.okhttp;

import android.util.Log;
import com.mapbox.common.NetworkUsageMetricsMeter;
import defpackage.bwm;
import defpackage.kbt;
import defpackage.n1s;
import defpackage.n6t;
import defpackage.oxa;
import defpackage.pxa;
import defpackage.xv3;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class NetworkUsageListener extends pxa {
    public static NetworkUsageMetricCallback CALLBACK = null;
    public static final oxa FACTORY = new bwm(1);
    private static final String TAG = "CommonNetworkUsage";
    private long bytesRequest;
    private long bytesResponse;
    private boolean reported;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    /* JADX INFO: loaded from: classes6.dex */
    public interface NetworkUsageMetricCallback {
        void onBytesTransferred(String str, long j, long j2);
    }

    private NetworkUsageListener() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ pxa lambda$static$0(xv3 xv3Var) {
        return new NetworkUsageListener();
    }

    private void notifyCallback(xv3 xv3Var) {
        if (this.reported) {
            return;
        }
        String str = ((n1s) xv3Var).c.a.i;
        NetworkUsageMetricCallback networkUsageMetricCallback = CALLBACK;
        if (networkUsageMetricCallback != null) {
            try {
                networkUsageMetricCallback.onBytesTransferred(str, this.bytesRequest, this.bytesResponse);
            } catch (NullPointerException e) {
                Log.w(TAG, "notifyCallback failed: ", e);
            }
        }
        notifyInternalMetrics(str, (int) this.bytesRequest, (int) this.bytesResponse);
        this.reported = true;
    }

    public static void notifyInternalMetrics(String str, int i, int i2) {
        NetworkUsageMetricsMeter.onBytesTransferred(str, i, i2);
    }

    @Override // defpackage.pxa
    public void callEnd(xv3 xv3Var) {
        super.callEnd(xv3Var);
        notifyCallback(xv3Var);
    }

    @Override // defpackage.pxa
    public void callFailed(xv3 xv3Var, IOException iOException) {
        super.callFailed(xv3Var, iOException);
        notifyCallback(xv3Var);
    }

    @Override // defpackage.pxa
    public void requestBodyEnd(xv3 xv3Var, long j) {
        super.requestBodyEnd(xv3Var, j);
        this.bytesRequest += j;
    }

    @Override // defpackage.pxa
    public void requestHeadersEnd(xv3 xv3Var, n6t n6tVar) {
        super.requestHeadersEnd(xv3Var, n6tVar);
        this.bytesRequest = n6tVar.c.d() + this.bytesRequest;
    }

    @Override // defpackage.pxa
    public void responseBodyEnd(xv3 xv3Var, long j) {
        xv3Var.getClass();
        this.bytesResponse += j;
    }

    @Override // defpackage.pxa
    public void responseHeadersEnd(xv3 xv3Var, kbt kbtVar) {
        super.responseHeadersEnd(xv3Var, kbtVar);
        this.bytesResponse = kbtVar.g.d() + this.bytesResponse;
    }
}
