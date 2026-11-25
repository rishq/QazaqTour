package com.mapbox.common.module.okhttp;

import com.mapbox.bindgen.Value;
import com.mapbox.common.HttpRequestError;
import com.mapbox.common.HttpRequestErrorType;
import com.mapbox.common.MapboxCommonLogger;
import com.mapbox.common.ResultCallback;
import com.mapbox.common.SettingsService;
import com.mapbox.common.SettingsServiceFactory;
import com.mapbox.common.SettingsServiceStorageType;
import com.mapbox.common.experimental.wss_backend.Data;
import com.mapbox.common.experimental.wss_backend.Request;
import com.mapbox.common.experimental.wss_backend.RequestObserver;
import com.mapbox.common.experimental.wss_backend.Service;
import com.mapbox.common.module.NetworkIdGenerator;
import defpackage.a130;
import defpackage.cs3;
import defpackage.d6e;
import defpackage.fbu;
import defpackage.hct;
import defpackage.l2s;
import defpackage.m6t;
import defpackage.n6t;
import defpackage.t2o;
import defpackage.ua20;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001!B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0006H\u0007J\u0010\u0010\u001c\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0006H\u0016J\u0018\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020 H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/mapbox/common/module/okhttp/WssBackend;", "Lcom/mapbox/common/experimental/wss_backend/Service;", "()V", "clientLock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "connectTimeoutMs", "", "pingTimeoutMs", "settings", "Lcom/mapbox/common/SettingsService;", "kotlin.jvm.PlatformType", "socketMap", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/mapbox/common/module/okhttp/WebsocketObserverWrapper;", "wssClient", "Lokhttp3/OkHttpClient;", "cancelConnection", "", "id", "callback", "Lcom/mapbox/common/ResultCallback;", "connect", "request", "Lcom/mapbox/common/experimental/wss_backend/Request;", "observer", "Lcom/mapbox/common/experimental/wss_backend/RequestObserver;", "setConnectionTimeout", "connectTimeout", "setPingTimeout", "pingTimeout", "write", "data", "Lcom/mapbox/common/experimental/wss_backend/Data;", "Companion", "common_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class WssBackend implements Service {
    public static final String TAG = "WssBackend";
    public static final String verboseSettingName = "com.mapbox.common.network.wss.enable_android_verbose_logging";
    private final SettingsService settings;
    private final ConcurrentHashMap<Long, WebsocketObserverWrapper> socketMap;
    private OkHttpClient wssClient;
    private long pingTimeoutMs = 20000;
    private long connectTimeoutMs = 10000;
    private final ReentrantReadWriteLock clientLock = new ReentrantReadWriteLock();

    public WssBackend() {
        t2o t2oVar = new t2o();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        t2oVar.d(10L, timeUnit);
        t2oVar.B = ua20.c("interval", 20L, timeUnit);
        this.wssClient = t2oVar.b();
        this.socketMap = new ConcurrentHashMap<>();
        this.settings = SettingsServiceFactory.getInstance(SettingsServiceStorageType.NON_PERSISTENT);
    }

    @Override // com.mapbox.common.experimental.wss_backend.Service
    public void cancelConnection(long id, ResultCallback callback) {
        callback.getClass();
        boolean zF = Intrinsics.f(this.settings.get(verboseSettingName, new Value(false)).getValue(), new Value(true));
        if (zF) {
            MapboxCommonLogger.INSTANCE.logD$common_release(TAG, "Cancel for id " + id);
        }
        WebsocketObserverWrapper websocketObserverWrapperRemove = this.socketMap.remove(Long.valueOf(id));
        if (websocketObserverWrapperRemove != null) {
            if (zF) {
                MapboxCommonLogger.INSTANCE.logD$common_release(TAG, d6e.j(id, "Cancel for id ", ": connection exists, closing and removing from socket map"));
            }
            websocketObserverWrapperRemove.setOnClosedCallback(callback);
            ((l2s) websocketObserverWrapperRemove.getWebSocket()).b(WebsocketObserverWrapper.INSTANCE.getWebsocketClosedNormalCode(), "Closed by client");
            return;
        }
        if (zF) {
            MapboxCommonLogger.INSTANCE.logD$common_release(TAG, d6e.j(id, "Cancel for id ", ": connection does not exist"));
        }
        try {
            callback.run(false);
        } catch (Throwable unused) {
            if (zF) {
                MapboxCommonLogger.INSTANCE.logD$common_release(TAG, d6e.j(id, "Cancel for id ", ": connection does not exist, callback crashed or null"));
            }
        }
    }

    @Override // com.mapbox.common.experimental.wss_backend.Service
    public long connect(Request request, RequestObserver observer) {
        request.getClass();
        observer.getClass();
        long jNewId = NetworkIdGenerator.INSTANCE.newId();
        m6t m6tVar = new m6t();
        m6tVar.d();
        String url = request.getUrl();
        url.getClass();
        m6tVar.h(url);
        HashMap<String, String> headers = request.getHeaders();
        headers.getClass();
        for (Map.Entry<String, String> entry : headers.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            key.getClass();
            value.getClass();
            m6tVar.a(key, value);
        }
        boolean zF = Intrinsics.f(this.settings.get(verboseSettingName, new Value(false)).getValue(), new Value(true));
        WebsocketObserverWrapper websocketObserverWrapper = new WebsocketObserverWrapper(observer, jNewId, zF);
        n6t n6tVarB = m6tVar.b();
        ReentrantReadWriteLock.ReadLock lock = this.clientLock.readLock();
        lock.lock();
        try {
            OkHttpClient okHttpClient = this.wssClient;
            lock.unlock();
            websocketObserverWrapper.setWebSocket(okHttpClient.newWebSocket(n6tVarB, websocketObserverWrapper));
            this.socketMap.put(Long.valueOf(jNewId), websocketObserverWrapper);
            if (zF) {
                MapboxCommonLogger.INSTANCE.logD$common_release(TAG, "Connecting, id " + jNewId + ", request " + n6tVarB);
            }
            return jNewId;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    public final void setConnectionTimeout(long connectTimeout) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.clientLock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.connectTimeoutMs = connectTimeout;
            t2o t2oVar = new t2o();
            long j = this.connectTimeoutMs;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            t2oVar.d(j, timeUnit);
            t2oVar.B = ua20.c("interval", this.pingTimeoutMs, timeUnit);
            this.wssClient = t2oVar.b();
            Unit unit = Unit.a;
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // com.mapbox.common.experimental.wss_backend.Service
    public void setPingTimeout(long pingTimeout) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.clientLock;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i2 = 0; i2 < readHoldCount; i2++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.pingTimeoutMs = pingTimeout;
            t2o t2oVar = new t2o();
            long j = this.connectTimeoutMs;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            t2oVar.d(j, timeUnit);
            t2oVar.B = ua20.c("interval", this.pingTimeoutMs, timeUnit);
            this.wssClient = t2oVar.b();
            Unit unit = Unit.a;
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    @Override // com.mapbox.common.experimental.wss_backend.Service
    public void write(long id, Data data) {
        RequestObserver requestObserver;
        data.getClass();
        boolean zH = false;
        boolean zF = Intrinsics.f(this.settings.get(verboseSettingName, new Value(false)).getValue(), new Value(true));
        if (zF) {
            if (data.isByteArray()) {
                MapboxCommonLogger mapboxCommonLogger = MapboxCommonLogger.INSTANCE;
                StringBuilder sbP = fbu.p(id, "Write for id ", ": ");
                sbP.append(data.getByteArray().length);
                sbP.append(" bytes");
                mapboxCommonLogger.logD$common_release(TAG, sbP.toString());
            } else {
                MapboxCommonLogger mapboxCommonLogger2 = MapboxCommonLogger.INSTANCE;
                StringBuilder sbP2 = fbu.p(id, "Write for id ", ": ");
                sbP2.append(data.getString());
                mapboxCommonLogger2.logD$common_release(TAG, sbP2.toString());
            }
        }
        WebsocketObserverWrapper websocketObserverWrapper = this.socketMap.get(Long.valueOf(id));
        if (websocketObserverWrapper != null) {
            if (data.isByteArray()) {
                a130 webSocket = websocketObserverWrapper.getWebSocket();
                cs3 cs3Var = cs3.e;
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(data.getByteArray());
                byteBufferWrap.getClass();
                byte[] bArr = new byte[byteBufferWrap.remaining()];
                byteBufferWrap.get(bArr);
                cs3 cs3Var2 = new cs3(bArr);
                l2s l2sVar = (l2s) webSocket;
                l2sVar.getClass();
                zH = l2sVar.h(2, cs3Var2);
            } else {
                a130 webSocket2 = websocketObserverWrapper.getWebSocket();
                String string = data.getString();
                string.getClass();
                l2s l2sVar2 = (l2s) webSocket2;
                l2sVar2.getClass();
                cs3 cs3Var3 = cs3.e;
                zH = l2sVar2.h(1, hct.s(string));
            }
        }
        if (zH) {
            return;
        }
        if (zF) {
            MapboxCommonLogger.INSTANCE.logD$common_release(TAG, d6e.j(id, "Write for id ", " failed"));
        }
        HttpRequestError httpRequestError = new HttpRequestError(HttpRequestErrorType.OTHER_ERROR, "Message would overflow buffer or shutdown in progress");
        if (websocketObserverWrapper == null || (requestObserver = websocketObserverWrapper.getRequestObserver()) == null) {
            return;
        }
        requestObserver.onFailed(id, httpRequestError, null);
    }
}
