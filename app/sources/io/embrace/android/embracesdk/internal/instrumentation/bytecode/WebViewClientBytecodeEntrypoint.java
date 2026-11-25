package io.embrace.android.embracesdk.internal.instrumentation.bytecode;

import defpackage.hvo;
import defpackage.r130;
import defpackage.usa;
import defpackage.vzd;
import defpackage.z320;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\b"}, d2 = {"Lio/embrace/android/embracesdk/internal/instrumentation/bytecode/WebViewClientBytecodeEntrypoint;", "", "<init>", "()V", "onPageStarted", "", RtspHeaders.Values.URL, "", "embrace-android-instrumentation-webview"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WebViewClientBytecodeEntrypoint {
    public static final WebViewClientBytecodeEntrypoint INSTANCE = new WebViewClientBytecodeEntrypoint();

    private WebViewClientBytecodeEntrypoint() {
    }

    public static final void onPageStarted(String url) {
        r130 r130Var = vzd.e;
        if (r130Var != null) {
            hvo.r(r130Var, new usa(url, (byte) 9), new z320(url, r130Var, (byte) 12), 2);
        }
    }
}
