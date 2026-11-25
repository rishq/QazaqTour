package defpackage;

import com.mapbox.maps.module.TelemetryEvent;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ko20 {
    public static final TelemetryEvent a;

    static {
        TelemetryEvent.Companion companion = TelemetryEvent.INSTANCE;
        companion.create("viewport/state/follow-puck");
        companion.create("viewport/state/overview");
        a = companion.create("viewport/state/transition");
    }

    public static TelemetryEvent a() {
        return a;
    }
}
