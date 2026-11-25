package io.embrace.android.embracesdk.internal.api.delegate;

import ch.qos.logback.core.joran.action.Action;
import defpackage.a7a;
import defpackage.c1g;
import defpackage.xxg;
import defpackage.y6a;
import defpackage.zxg;
import io.embrace.android.embracesdk.internal.FlutterInternalInterface;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0012H\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014J \u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\fH\u0096\u0001¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001c¨\u0006\u001d"}, d2 = {"Lio/embrace/android/embracesdk/internal/api/delegate/FlutterInternalInterfaceImpl;", "La7a;", "Lio/embrace/android/embracesdk/internal/FlutterInternalInterface;", "Ly6a;", "embrace", "impl", "Lc1g;", "hostedSdkVersionInfo", "Lxxg;", "logger", "<init>", "(Ly6a;La7a;Lc1g;Lxxg;)V", "", "version", "", "setEmbraceFlutterSdkVersion", "(Ljava/lang/String;)V", "setDartVersion", "", "isNetworkSpanForwardingEnabled", "()Z", Action.KEY_ATTRIBUTE, "value", "addEnvelopeResource", "(Ljava/lang/String;Ljava/lang/String;)V", "Ly6a;", "La7a;", "Lc1g;", "Lxxg;", "embrace-android-sdk"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FlutterInternalInterfaceImpl implements a7a, FlutterInternalInterface {
    private final y6a embrace;
    private final c1g hostedSdkVersionInfo;
    private final a7a impl;
    private final xxg logger;

    public FlutterInternalInterfaceImpl(y6a y6aVar, a7a a7aVar, c1g c1gVar, xxg xxgVar) {
        y6aVar.getClass();
        a7aVar.getClass();
        c1gVar.getClass();
        xxgVar.getClass();
        this.embrace = y6aVar;
        this.impl = a7aVar;
        this.hostedSdkVersionInfo = c1gVar;
        this.logger = xxgVar;
    }

    @Override // defpackage.a7a
    public void addEnvelopeResource(String key, String value) {
        key.getClass();
        value.getClass();
        this.impl.addEnvelopeResource(key, value);
    }

    @Override // defpackage.a7a
    public boolean isNetworkSpanForwardingEnabled() {
        return this.impl.isNetworkSpanForwardingEnabled();
    }

    @Override // io.embrace.android.embracesdk.internal.FlutterInternalInterface
    public void setDartVersion(String version) {
        if (!this.embrace.j.a()) {
            ((zxg) this.logger).b("setDartVersion");
        } else if (version != null) {
            this.hostedSdkVersionInfo.n(version);
        }
    }

    @Override // io.embrace.android.embracesdk.internal.FlutterInternalInterface
    public void setEmbraceFlutterSdkVersion(String version) {
        if (!this.embrace.j.a()) {
            ((zxg) this.logger).b("setEmbraceFlutterSdkVersion");
        } else if (version != null) {
            this.hostedSdkVersionInfo.w(version);
        }
    }
}
