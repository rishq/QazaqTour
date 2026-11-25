package io.embrace.android.embracesdk.internal.instrumentation.bytecode;

import android.app.Application;
import io.embrace.android.embracesdk.Embrace;
import io.ktor.http.ContentType;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lio/embrace/android/embracesdk/internal/instrumentation/bytecode/AutoSdkInitializationBytecodeEntrypoint;", "", "<init>", "()V", "onCreate", "", ContentType.Application.TYPE, "Landroid/app/Application;", "embrace-android-sdk"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AutoSdkInitializationBytecodeEntrypoint {
    public static final AutoSdkInitializationBytecodeEntrypoint INSTANCE = new AutoSdkInitializationBytecodeEntrypoint();

    private AutoSdkInitializationBytecodeEntrypoint() {
    }

    public static final void onCreate(Application application) {
        application.getClass();
        Embrace.INSTANCE.start(application);
    }
}
