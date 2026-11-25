package defpackage;

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.perf.session.gauges.GaugeManager;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zg5 implements Cfor {
    public final /* synthetic */ byte a;

    public /* synthetic */ zg5(byte b) {
        this.a = b;
    }

    @Override // defpackage.Cfor
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                yvh yvhVar = ExecutorsRegistrar.a;
                StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
                builderDetectNetwork.detectResourceMismatches();
                builderDetectNetwork.detectUnbufferedIo();
                return new ju8(Executors.newFixedThreadPool(4, new iw7("Firebase Background", 10, builderDetectNetwork.penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 2:
                yvh yvhVar2 = ExecutorsRegistrar.a;
                return new ju8(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new iw7("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                yvh yvhVar3 = ExecutorsRegistrar.a;
                return new ju8(Executors.newCachedThreadPool(new iw7("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                yvh yvhVar4 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new iw7("Firebase Scheduler", 0, null));
            case 5:
                return FirebaseMessaging.lambda$static$0();
            case 6:
                return Executors.newSingleThreadScheduledExecutor();
            case 7:
                return GaugeManager.lambda$new$0();
            case 8:
                return GaugeManager.lambda$new$1();
            case 9:
            default:
                return null;
        }
    }
}
