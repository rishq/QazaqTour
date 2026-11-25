package io.embrace.android.embracesdk.internal;

import defpackage.a7a;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lio/embrace/android/embracesdk/internal/FlutterInternalInterface;", "La7a;", "", "version", "", "setEmbraceFlutterSdkVersion", "(Ljava/lang/String;)V", "setDartVersion", "embrace-internal-api"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface FlutterInternalInterface extends a7a {
    @Override // defpackage.a7a
    /* synthetic */ void addEnvelopeResource(String str, String str2);

    @Override // defpackage.a7a
    /* synthetic */ boolean isNetworkSpanForwardingEnabled();

    void setDartVersion(String version);

    void setEmbraceFlutterSdkVersion(String version);
}
