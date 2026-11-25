package io.embrace.android.embracesdk.internal.instrumentation.crash.ndk.jni;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\u0018\u0000B\u0007¢\u0006\u0004\b\u0001\u0010\u0002J,\u0010\t\u001a\u00020\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0096 ¢\u0006\u0004\b\t\u0010\nJ(\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0096 ¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0010\u001a\u00020\u0003H\u0096 ¢\u0006\u0004\b\u0011\u0010\u0012J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u0096 ¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0006H\u0096 ¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lio/embrace/android/embracesdk/internal/instrumentation/crash/ndk/jni/JniDelegateImpl;", "<init>", "()V", "", "markerFilePath", "reportId", "", "devLogging", "", "installSignalHandlers", "(Ljava/lang/String;Ljava/lang/String;Z)V", "sessionPartId", "userSessionId", "reportPath", "onSessionChange", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "path", "getCrashReport", "(Ljava/lang/String;)Ljava/lang/String;", "checkForOverwrittenHandlers", "()Ljava/lang/String;", "reinstallSignalHandlers", "()Z", "embrace-android-instrumentation-crash-ndk"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class JniDelegateImpl {
    public native String checkForOverwrittenHandlers();

    public native String getCrashReport(String path);

    public native void installSignalHandlers(String markerFilePath, String reportId, boolean devLogging);

    public native void onSessionChange(String sessionPartId, String userSessionId, String reportPath);

    public native boolean reinstallSignalHandlers();
}
