package io.embrace.android.embracesdk.internal.api.delegate;

import ch.qos.logback.core.joran.action.Action;
import defpackage.a7a;
import io.embrace.android.embracesdk.internal.UnityInternalInterface;
import io.ktor.http.ContentType;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J-\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\fJ)\u0010\u0011\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0010\u0010\u0013\u001a\u00020\u0012H\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0017\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019¨\u0006\u001a"}, d2 = {"Lio/embrace/android/embracesdk/internal/api/delegate/NoopUnityInternalInterface;", "Lio/embrace/android/embracesdk/internal/UnityInternalInterface;", "La7a;", "delegate", "<init>", "(La7a;)V", "", "unityVersion", "buildGuid", "unitySdkVersion", "", "setUnityMetaData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "name", ContentType.Message.TYPE, "stacktrace", "logUnhandledUnityException", "logHandledUnityException", "", "isNetworkSpanForwardingEnabled", "()Z", Action.KEY_ATTRIBUTE, "value", "addEnvelopeResource", "(Ljava/lang/String;Ljava/lang/String;)V", "La7a;", "embrace-internal-api"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NoopUnityInternalInterface implements UnityInternalInterface, a7a {
    private final a7a delegate;

    public NoopUnityInternalInterface(a7a a7aVar) {
        a7aVar.getClass();
        this.delegate = a7aVar;
    }

    @Override // io.embrace.android.embracesdk.internal.UnityInternalInterface, defpackage.a7a
    public void addEnvelopeResource(String key, String value) {
        key.getClass();
        value.getClass();
        this.delegate.addEnvelopeResource(key, value);
    }

    @Override // io.embrace.android.embracesdk.internal.UnityInternalInterface, defpackage.a7a
    public boolean isNetworkSpanForwardingEnabled() {
        return this.delegate.isNetworkSpanForwardingEnabled();
    }

    @Override // io.embrace.android.embracesdk.internal.UnityInternalInterface
    public void logHandledUnityException(String name, String message, String stacktrace) {
        name.getClass();
        message.getClass();
    }

    @Override // io.embrace.android.embracesdk.internal.UnityInternalInterface
    public void logUnhandledUnityException(String name, String message, String stacktrace) {
        name.getClass();
        message.getClass();
    }

    @Override // io.embrace.android.embracesdk.internal.UnityInternalInterface
    public void setUnityMetaData(String unityVersion, String buildGuid, String unitySdkVersion) {
    }
}
