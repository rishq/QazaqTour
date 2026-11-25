package com.appsflyer.internal.components.network.http.exceptions;

import com.appsflyer.internal.AFd1aSDK;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class HttpException extends IOException {
    private final AFd1aSDK getMonetizationNetwork;

    public HttpException(Throwable th, AFd1aSDK aFd1aSDK) {
        super(th.getMessage(), th);
        this.getMonetizationNetwork = aFd1aSDK;
    }

    public AFd1aSDK getMetrics() {
        return this.getMonetizationNetwork;
    }
}
