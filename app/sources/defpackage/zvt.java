package defpackage;

import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zvt {
    public static zvt b;
    public static final RootTelemetryConfiguration c = new RootTelemetryConfiguration(0, 0, 0, false, false);
    public RootTelemetryConfiguration a;

    public static synchronized zvt a() {
        zvt zvtVar;
        zvtVar = b;
        if (zvtVar == null) {
            zvtVar = new zvt();
            b = zvtVar;
        }
        return zvtVar;
    }
}
