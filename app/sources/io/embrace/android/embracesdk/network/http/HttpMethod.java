package io.embrace.android.embracesdk.network.http;

import defpackage.ln1;
import defpackage.u4g;
import defpackage.wra;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lio/embrace/android/embracesdk/network/http/HttpMethod;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "u4g", "GET", "HEAD", "POST", "PUT", "DELETE", "CONNECT", "OPTIONS", "TRACE", "PATCH", "embrace-android-api"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum HttpMethod {
    GET,
    HEAD,
    POST,
    PUT,
    DELETE,
    CONNECT,
    OPTIONS,
    TRACE,
    PATCH;

    private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
    public static final u4g Companion = new u4g();

    public static final HttpMethod fromString(String str) {
        Companion.getClass();
        return u4g.a(str);
    }

    public static wra getEntries() {
        return $ENTRIES;
    }
}
