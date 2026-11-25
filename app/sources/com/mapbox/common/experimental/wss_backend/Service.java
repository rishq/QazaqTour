package com.mapbox.common.experimental.wss_backend;

import com.mapbox.common.ResultCallback;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public interface Service {
    void cancelConnection(long j, ResultCallback resultCallback);

    long connect(Request request, RequestObserver requestObserver);

    void setPingTimeout(long j);

    void write(long j, Data data);
}
