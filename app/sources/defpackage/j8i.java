package defpackage;

import com.mapbox.bindgen.Expected;
import com.mapbox.common.LifecycleMonitorAndroid;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j8i implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Map.Entry c;
    public final /* synthetic */ Expected d;

    public /* synthetic */ j8i(Map.Entry entry, Expected expected, byte b) {
        this.b = b;
        this.c = entry;
        this.d = expected;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Expected expected = this.d;
        Map.Entry entry = this.c;
        switch (b) {
            case 0:
                LifecycleMonitorAndroid.notifyPendingCallbacks$lambda$20$lambda$18$lambda$17(entry, expected);
                break;
            default:
                LifecycleMonitorAndroid.notifyPendingCallbacks$lambda$14$lambda$12$lambda$11(entry, expected);
                break;
        }
    }
}
