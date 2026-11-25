package com.mapbox.common.module.okhttp;

import defpackage.aor;
import defpackage.h26;
import defpackage.k530;
import defpackage.oxa;
import defpackage.t2o;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
class LazyClient {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final long DEFAULT_CONNECT_TIMEOUT_SEC = 30;
    private static final long DEFAULT_READ_TIMEOUT_SEC = 60;
    private static final h26 connectionPool = new h26();
    private volatile OkHttpClient client;
    private final boolean disableHttp2;
    private byte maxRequestsPerHost = 0;
    private final SocketFactory socketFactory;

    public LazyClient(SocketFactory socketFactory, boolean z) {
        this.socketFactory = socketFactory;
        this.disableHttp2 = z;
    }

    private static OkHttpClient buildOkHttpClient(SocketFactory socketFactory, boolean z) {
        t2o t2oVar = new t2o();
        oxa oxaVar = NetworkUsageListener.FACTORY;
        oxaVar.getClass();
        t2oVar.e = oxaVar;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        t2oVar.d(DEFAULT_CONNECT_TIMEOUT_SEC, timeUnit);
        t2oVar.f(60L, timeUnit);
        h26 h26Var = connectionPool;
        h26Var.getClass();
        t2oVar.b = h26Var;
        if (socketFactory != null) {
            if (socketFactory instanceof SSLSocketFactory) {
                k530.l("socketFactory instanceof SSLSocketFactory");
                return null;
            }
            if (!socketFactory.equals(t2oVar.p)) {
                t2oVar.D = null;
            }
            t2oVar.p = socketFactory;
        }
        if (z) {
            t2oVar.e(Arrays.asList(aor.HTTP_1_1));
        }
        return t2oVar.b();
    }

    public OkHttpClient get() {
        if (this.client == null) {
            synchronized (this) {
                try {
                    if (this.client == null) {
                        this.client = buildOkHttpClient(this.socketFactory, this.disableHttp2);
                        if (this.maxRequestsPerHost != 0) {
                            this.client.dispatcher().e(this.maxRequestsPerHost);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.client;
    }

    public synchronized void setMaxRequestsPerHost(byte b) {
        this.maxRequestsPerHost = b;
        if (b != 0) {
            synchronized (this) {
                try {
                    OkHttpClient okHttpClient = this.client;
                    if (okHttpClient != null) {
                        okHttpClient.dispatcher().e(b);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
