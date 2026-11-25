package io.embrace.android.embracesdk.internal.api.delegate;

import ch.qos.logback.core.joran.action.Action;
import defpackage.a7a;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lio/embrace/android/embracesdk/internal/api/delegate/NoopEmbraceInternalInterface;", "La7a;", "<init>", "()V", "", "isNetworkSpanForwardingEnabled", "()Z", "", Action.KEY_ATTRIBUTE, "value", "", "addEnvelopeResource", "(Ljava/lang/String;Ljava/lang/String;)V", "embrace-internal-api"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class NoopEmbraceInternalInterface implements a7a {
    public static final NoopEmbraceInternalInterface INSTANCE = new NoopEmbraceInternalInterface();

    private NoopEmbraceInternalInterface() {
    }

    @Override // defpackage.a7a
    public void addEnvelopeResource(String key, String value) {
        key.getClass();
        value.getClass();
    }

    @Override // defpackage.a7a
    public boolean isNetworkSpanForwardingEnabled() {
        return false;
    }
}
