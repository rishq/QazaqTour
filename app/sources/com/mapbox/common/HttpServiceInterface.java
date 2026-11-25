package com.mapbox.common;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public interface HttpServiceInterface {
    void cancelRequest(long j, ResultCallback resultCallback);

    void cancelUpload(long j, ResultCallback resultCallback);

    long download(DownloadOptions downloadOptions, DownloadStatusCallback downloadStatusCallback);

    long request(HttpRequest httpRequest, HttpResponseCallback httpResponseCallback);

    void setInterceptor(HttpServiceInterceptorInterface httpServiceInterceptorInterface);

    void setMaxRequestsPerHost(byte b);

    @Deprecated
    boolean supportsKeepCompression();

    long upload(UploadOptions uploadOptions, UploadStatusCallback uploadStatusCallback);
}
