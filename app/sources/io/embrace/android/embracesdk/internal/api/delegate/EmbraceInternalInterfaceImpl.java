package io.embrace.android.embracesdk.internal.api.delegate;

import ch.qos.logback.core.joran.action.Action;
import defpackage.a7a;
import defpackage.psa;
import defpackage.qsa;
import defpackage.xs5;
import defpackage.zs5;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, d2 = {"Lio/embrace/android/embracesdk/internal/api/delegate/EmbraceInternalInterfaceImpl;", "La7a;", "Lxs5;", "configService", "Lpsa;", "resourceSource", "<init>", "(Lxs5;Lpsa;)V", "", "isNetworkSpanForwardingEnabled", "()Z", "", Action.KEY_ATTRIBUTE, "value", "", "addEnvelopeResource", "(Ljava/lang/String;Ljava/lang/String;)V", "Lxs5;", "Lpsa;", "embrace-android-sdk"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EmbraceInternalInterfaceImpl implements a7a {
    private final xs5 configService;
    private final psa resourceSource;

    public EmbraceInternalInterfaceImpl(xs5 xs5Var, psa psaVar) {
        xs5Var.getClass();
        psaVar.getClass();
        this.configService = xs5Var;
        this.resourceSource = psaVar;
    }

    @Override // defpackage.a7a
    public void addEnvelopeResource(String key, String value) {
        key.getClass();
        value.getClass();
        ((qsa) this.resourceSource).a(key, value);
    }

    @Override // defpackage.a7a
    public boolean isNetworkSpanForwardingEnabled() {
        return ((zs5) this.configService).c().x();
    }
}
