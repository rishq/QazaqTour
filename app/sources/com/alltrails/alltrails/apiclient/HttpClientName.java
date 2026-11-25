package com.alltrails.alltrails.apiclient;

import defpackage.ln1;
import defpackage.wra;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\n\u0010\u0011\u001a\u00020\u0003H\u0096\u0080\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, d2 = {"Lcom/alltrails/alltrails/apiclient/HttpClientName;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "AllTrailsApiClient", "OkHttpClientNoRedirect", "OkHttpClientCallTimeout", "GlideOkHttpClient", "ShareImageClient", "CoilOkHttpClient", "VideoOkHttpClient", "MapboxVectorStylesService", "Unknown", "toString", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public enum HttpClientName {
    AllTrailsApiClient("AllTrailsApiClient"),
    OkHttpClientNoRedirect("OkHttpClientNoRedirect"),
    OkHttpClientCallTimeout("OkHttpClientCallTimeout"),
    GlideOkHttpClient("GlideOkHttpClient"),
    ShareImageClient("ShareImageClient"),
    CoilOkHttpClient("CoilOkHttpClient"),
    VideoOkHttpClient("VideoOkHttpClient"),
    MapboxVectorStylesService("MapboxVectorStylesService"),
    Unknown("Unknown");

    private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
    private final String value;

    HttpClientName(String str) {
        this.value = str;
    }

    public static wra getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
