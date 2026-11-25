package defpackage;

import com.appsflyer.AFLogger;
import com.mapbox.common.LifecycleUtils;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class b9i implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ b9i(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                LifecycleUtils.getLifecycleState$lambda$24$lambda$20$lambda$17$lambda$16(function1);
                break;
            case 1:
                LifecycleUtils.getLifecycleState$lambda$24$lambda$23$lambda$22$lambda$21(function1);
                break;
            default:
                AFLogger.getMonetizationNetwork(function1);
                break;
        }
    }
}
