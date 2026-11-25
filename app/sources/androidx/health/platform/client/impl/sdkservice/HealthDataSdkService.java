package androidx.health.platform.client.impl.sdkservice;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import defpackage.qq30;
import defpackage.tlf;
import java.util.Locale;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class HealthDataSdkService extends Service {
    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        String action = intent.getAction();
        if ("androidx.health.platform.client.ACTION_BIND_SDK_SERVICE".equals(action)) {
            Locale locale = Locale.ROOT;
            return new tlf(getApplicationContext(), Executors.newSingleThreadExecutor(new qq30(Executors.defaultThreadFactory(), new AtomicLong(0L))));
        }
        Log.i("HealthDataSdkService", "Bind request with an invalid action [" + action + "]");
        return null;
    }
}
