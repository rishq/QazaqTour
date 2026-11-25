package defpackage;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class gp30 extends k1f {
    public static final fi1 b = new fi1("ClientTelemetry.API", new xm30((byte) 3), new rh1());

    public Task c(TelemetryData telemetryData) {
        fey feyVarBuilder = gey.builder();
        feyVarBuilder.c = new Feature[]{do30.a};
        feyVarBuilder.b = false;
        feyVarBuilder.a = new yg20(telemetryData, (byte) 2);
        return doBestEffortWrite(feyVarBuilder.a());
    }
}
