package io.embrace.android.embracesdk.internal.api.delegate;

import ch.qos.logback.core.joran.action.Action;
import defpackage.a7a;
import io.embrace.android.embracesdk.internal.FlutterInternalInterface;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\r\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u0011\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013¨\u0006\u0014"}, d2 = {"Lio/embrace/android/embracesdk/internal/api/delegate/NoopFlutterInternalInterface;", "Lio/embrace/android/embracesdk/internal/FlutterInternalInterface;", "La7a;", "delegate", "<init>", "(La7a;)V", "", "version", "", "setEmbraceFlutterSdkVersion", "(Ljava/lang/String;)V", "setDartVersion", "", "isNetworkSpanForwardingEnabled", "()Z", Action.KEY_ATTRIBUTE, "value", "addEnvelopeResource", "(Ljava/lang/String;Ljava/lang/String;)V", "La7a;", "embrace-internal-api"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NoopFlutterInternalInterface implements FlutterInternalInterface, a7a {
    private final a7a delegate;

    public NoopFlutterInternalInterface(a7a a7aVar) {
        a7aVar.getClass();
        this.delegate = a7aVar;
    }

    @Override // io.embrace.android.embracesdk.internal.FlutterInternalInterface, defpackage.a7a
    public void addEnvelopeResource(String key, String value) {
        key.getClass();
        value.getClass();
        this.delegate.addEnvelopeResource(key, value);
    }

    @Override // io.embrace.android.embracesdk.internal.FlutterInternalInterface, defpackage.a7a
    public boolean isNetworkSpanForwardingEnabled() {
        return this.delegate.isNetworkSpanForwardingEnabled();
    }

    @Override // io.embrace.android.embracesdk.internal.FlutterInternalInterface
    public void setDartVersion(String version) {
    }

    @Override // io.embrace.android.embracesdk.internal.FlutterInternalInterface
    public void setEmbraceFlutterSdkVersion(String version) {
    }
}
