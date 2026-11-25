package com.appsflyer.internal;

import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\b\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\bj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f"}, d2 = {"Lcom/appsflyer/internal/AFd1jSDK;", "", "", "p0", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCurrencyIso4217Code", "Ljava/lang/String;", "getMediationNetwork", "AFAdRevenueData", "getRevenue", "getMonetizationNetwork", "component1", "component4", "component3", "areAllFieldsValid"}, k = 1, mv = {1, 8, 0}, xi = 48)
public enum AFd1jSDK {
    TEXT(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE),
    JSON(HttpHeaders.Values.APPLICATION_JSON),
    OCTET_STREAM(HttpPostBodyUtil.DEFAULT_BINARY_CONTENT_TYPE),
    XML("application/xml"),
    HTML("text/html"),
    FORM(HttpHeaders.Values.APPLICATION_X_WWW_FORM_URLENCODED),
    IMAGE_JPEG("image/jpeg"),
    IMAGE_PNG("image/png");


    /* JADX INFO: renamed from: getCurrencyIso4217Code, reason: from kotlin metadata */
    public final String getMediationNetwork;

    AFd1jSDK(String str) {
        this.getMediationNetwork = str;
    }
}
