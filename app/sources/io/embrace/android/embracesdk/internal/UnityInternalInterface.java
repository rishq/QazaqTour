package io.embrace.android.embracesdk.internal;

import defpackage.a7a;
import io.ktor.http.ContentType;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J-\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\f\u0010\bJ)\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\r\u0010\b¨\u0006\u000e"}, d2 = {"Lio/embrace/android/embracesdk/internal/UnityInternalInterface;", "La7a;", "", "unityVersion", "buildGuid", "unitySdkVersion", "", "setUnityMetaData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "name", ContentType.Message.TYPE, "stacktrace", "logUnhandledUnityException", "logHandledUnityException", "embrace-internal-api"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface UnityInternalInterface extends a7a {
    @Override // defpackage.a7a
    /* synthetic */ void addEnvelopeResource(String str, String str2);

    @Override // defpackage.a7a
    /* synthetic */ boolean isNetworkSpanForwardingEnabled();

    void logHandledUnityException(String name, String message, String stacktrace);

    void logUnhandledUnityException(String name, String message, String stacktrace);

    void setUnityMetaData(String unityVersion, String buildGuid, String unitySdkVersion);
}
