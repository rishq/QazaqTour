package io.embrace.android.embracesdk.network;

import defpackage.l7a;
import defpackage.swm;
import io.embrace.android.embracesdk.network.http.HttpMethod;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0003\n\u0002\b\u000b\u0018\u0000 32\u00020\u0001:\u00014By\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0014\u001a\u0004\b#\u0010\u0016R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0014\u001a\u0004\b$\u0010\u0016R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b%\u0010\u0016R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0014\u001a\u0004\b&\u0010\u0016R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010+\u001a\u0004\u0018\u00010*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0011\u00100\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b/\u0010\u001aR\u0011\u00102\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b1\u0010\u001a¨\u00065"}, d2 = {"Lio/embrace/android/embracesdk/network/EmbraceNetworkRequest;", "", "", RtspHeaders.Values.URL, "httpMethod", "", "startTime", "endTime", "bytesSent", "bytesReceived", "", "responseCode", "errorType", "errorMessage", "traceId", "w3cTraceparent", "Lswm;", "networkCaptureData", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lswm;)V", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "getHttpMethod", "J", "getStartTime", "()J", "getEndTime", "Ljava/lang/Long;", "getBytesSent", "()Ljava/lang/Long;", "getBytesReceived", "Ljava/lang/Integer;", "getResponseCode", "()Ljava/lang/Integer;", "getErrorType", "getErrorMessage", "getTraceId", "getW3cTraceparent", "Lswm;", "getNetworkCaptureData", "()Lswm;", "", "error", "Ljava/lang/Throwable;", "getError", "()Ljava/lang/Throwable;", "getBytesIn", "bytesIn", "getBytesOut", "bytesOut", "Companion", "l7a", "embrace-android-api"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EmbraceNetworkRequest {
    public static final l7a Companion = new l7a();
    private final Long bytesReceived;
    private final Long bytesSent;
    private final long endTime;
    private final Throwable error;
    private final String errorMessage;
    private final String errorType;
    private final String httpMethod;
    private final swm networkCaptureData;
    private final Integer responseCode;
    private final long startTime;
    private final String traceId;
    private final String url;
    private final String w3cTraceparent;

    private EmbraceNetworkRequest(String str, String str2, long j, long j2, Long l, Long l2, Integer num, String str3, String str4, String str5, String str6, swm swmVar) {
        this.url = str;
        this.httpMethod = str2;
        this.startTime = j;
        this.endTime = j2;
        this.bytesSent = l;
        this.bytesReceived = l2;
        this.responseCode = num;
        this.errorType = str3;
        this.errorMessage = str4;
        this.traceId = str5;
        this.w3cTraceparent = str6;
    }

    public static final EmbraceNetworkRequest fromCompletedRequest(String str, HttpMethod httpMethod, long j, long j2, long j3, long j4, int i, String str2, String str3) {
        return Companion.d(str, httpMethod, j, j2, j3, j4, i, str2, str3);
    }

    public static final EmbraceNetworkRequest fromIncompleteRequest(String str, HttpMethod httpMethod, long j, long j2, String str2, String str3) {
        Companion.getClass();
        return l7a.f(str, httpMethod, j, j2, str2, str3);
    }

    public final long getBytesIn() {
        Long l = this.bytesReceived;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final long getBytesOut() {
        Long l = this.bytesSent;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final Long getBytesReceived() {
        return this.bytesReceived;
    }

    public final Long getBytesSent() {
        return this.bytesSent;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final Throwable getError() {
        return this.error;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getErrorType() {
        return this.errorType;
    }

    public final String getHttpMethod() {
        return this.httpMethod;
    }

    public final swm getNetworkCaptureData() {
        return null;
    }

    public final Integer getResponseCode() {
        return this.responseCode;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final String getTraceId() {
        return this.traceId;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getW3cTraceparent() {
        return this.w3cTraceparent;
    }

    public static final EmbraceNetworkRequest fromIncompleteRequest(String str, HttpMethod httpMethod, long j, long j2, String str2, String str3, String str4) {
        Companion.getClass();
        return l7a.g(str, httpMethod, j, j2, str2, str3, str4);
    }

    public static final EmbraceNetworkRequest fromIncompleteRequest(String str, HttpMethod httpMethod, long j, long j2, String str2, String str3, String str4, String str5) {
        Companion.getClass();
        return l7a.i(str, httpMethod, j, j2, str2, str3, str4, str5);
    }

    public static final EmbraceNetworkRequest fromIncompleteRequest(String str, HttpMethod httpMethod, long j, long j2, String str2, String str3, String str4, String str5, swm swmVar) {
        Companion.getClass();
        return l7a.h(str, httpMethod, j, j2, str2, str3, str4, str5);
    }

    public static final EmbraceNetworkRequest fromCompletedRequest(String str, HttpMethod httpMethod, long j, long j2, long j3, long j4, int i, String str2) {
        return Companion.b(str, httpMethod, j, j2, j3, j4, i, str2);
    }

    public static final EmbraceNetworkRequest fromCompletedRequest(String str, HttpMethod httpMethod, long j, long j2, long j3, long j4, int i) {
        return Companion.a(str, httpMethod, j, j2, j3, j4, i);
    }

    public static final EmbraceNetworkRequest fromCompletedRequest(String str, HttpMethod httpMethod, long j, long j2, long j3, long j4, int i, String str2, String str3, swm swmVar) {
        Companion.getClass();
        return l7a.c(str, httpMethod, j, j2, j3, j4, i, str2, str3);
    }

    public /* synthetic */ EmbraceNetworkRequest(String str, String str2, long j, long j2, Long l, Long l2, Integer num, String str3, String str4, String str5, String str6, swm swmVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, j, j2, l, l2, num, str3, str4, str5, str6, swmVar);
    }
}
