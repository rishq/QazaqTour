package io.embrace.android.embracesdk.internal.api.delegate;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import defpackage.a7a;
import io.embrace.android.embracesdk.internal.ReactNativeInternalInterface;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u001f\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019H\u0096\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 ¨\u0006!"}, d2 = {"Lio/embrace/android/embracesdk/internal/api/delegate/NoopReactNativeInternalInterface;", "Lio/embrace/android/embracesdk/internal/ReactNativeInternalInterface;", "La7a;", "delegate", "<init>", "(La7a;)V", "", "name", ContentType.Message.TYPE, LinkHeader.Parameters.Type, "stacktrace", "", "logUnhandledJsException", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "number", "setJavaScriptPatchNumber", "(Ljava/lang/String;)V", "version", "setReactNativeSdkVersion", "setReactNativeVersionNumber", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, RtspHeaders.Values.URL, "setJavaScriptBundleUrl", "(Landroid/content/Context;Ljava/lang/String;)V", "", "isNetworkSpanForwardingEnabled", "()Z", Action.KEY_ATTRIBUTE, "value", "addEnvelopeResource", "(Ljava/lang/String;Ljava/lang/String;)V", "La7a;", "embrace-internal-api"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NoopReactNativeInternalInterface implements ReactNativeInternalInterface, a7a {
    private final a7a delegate;

    public NoopReactNativeInternalInterface(a7a a7aVar) {
        a7aVar.getClass();
        this.delegate = a7aVar;
    }

    @Override // io.embrace.android.embracesdk.internal.ReactNativeInternalInterface, defpackage.a7a
    public void addEnvelopeResource(String key, String value) {
        key.getClass();
        value.getClass();
        this.delegate.addEnvelopeResource(key, value);
    }

    @Override // io.embrace.android.embracesdk.internal.ReactNativeInternalInterface, defpackage.a7a
    public boolean isNetworkSpanForwardingEnabled() {
        return this.delegate.isNetworkSpanForwardingEnabled();
    }

    @Override // io.embrace.android.embracesdk.internal.ReactNativeInternalInterface
    public void logUnhandledJsException(String name, String message, String type, String stacktrace) {
        name.getClass();
        message.getClass();
    }

    @Override // io.embrace.android.embracesdk.internal.ReactNativeInternalInterface
    public void setJavaScriptBundleUrl(Context context, String url) {
        context.getClass();
        url.getClass();
    }

    @Override // io.embrace.android.embracesdk.internal.ReactNativeInternalInterface
    public void setJavaScriptPatchNumber(String number) {
    }

    @Override // io.embrace.android.embracesdk.internal.ReactNativeInternalInterface
    public void setReactNativeSdkVersion(String version) {
    }

    @Override // io.embrace.android.embracesdk.internal.ReactNativeInternalInterface
    public void setReactNativeVersionNumber(String version) {
    }
}
