package io.embrace.android.embracesdk.internal;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import defpackage.a7a;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J3\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u000e\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u000f\u0010\fJ\u001f\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lio/embrace/android/embracesdk/internal/ReactNativeInternalInterface;", "La7a;", "", "name", ContentType.Message.TYPE, LinkHeader.Parameters.Type, "stacktrace", "", "logUnhandledJsException", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "number", "setJavaScriptPatchNumber", "(Ljava/lang/String;)V", "version", "setReactNativeSdkVersion", "setReactNativeVersionNumber", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, RtspHeaders.Values.URL, "setJavaScriptBundleUrl", "(Landroid/content/Context;Ljava/lang/String;)V", "embrace-internal-api"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ReactNativeInternalInterface extends a7a {
    @Override // defpackage.a7a
    /* synthetic */ void addEnvelopeResource(String str, String str2);

    @Override // defpackage.a7a
    /* synthetic */ boolean isNetworkSpanForwardingEnabled();

    void logUnhandledJsException(String name, String message, String type, String stacktrace);

    void setJavaScriptBundleUrl(Context context, String url);

    void setJavaScriptPatchNumber(String number);

    void setReactNativeSdkVersion(String version);

    void setReactNativeVersionNumber(String version);
}
