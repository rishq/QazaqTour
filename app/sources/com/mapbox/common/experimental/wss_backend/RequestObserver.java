package com.mapbox.common.experimental.wss_backend;

import com.mapbox.common.HttpRequestError;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public interface RequestObserver {
    void onData(long j, WsOpCode wsOpCode, boolean z);

    void onFailed(long j, HttpRequestError httpRequestError, Integer num);

    void onResponse(long j, ResponseData responseData);

    void onSucceeded(long j);

    void onSwitchingProtocols(long j);
}
