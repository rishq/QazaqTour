package defpackage;

import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class iz3 implements oz3 {
    public final ky3 a;
    public boolean b = false;

    public iz3(ky3 ky3Var) {
        this.a = ky3Var;
    }

    @Override // defpackage.oz3
    public final lpi a(TotalCaptureResult totalCaptureResult) {
        Integer num;
        int iIntValue;
        dfg dfgVarT = k4q.T(Boolean.TRUE);
        if (totalCaptureResult != null && (num = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_MODE)) != null && ((iIntValue = num.intValue()) == 1 || iIntValue == 2)) {
            chj.D("Camera2CapturePipeline", "TriggerAf? AF mode auto");
            Integer num2 = (Integer) totalCaptureResult.get(CaptureResult.CONTROL_AF_STATE);
            if (num2 != null && num2.intValue() == 0) {
                chj.D("Camera2CapturePipeline", "Trigger AF");
                this.b = true;
                this.a.h.g(false);
            }
        }
        return dfgVarT;
    }

    @Override // defpackage.oz3
    public final boolean b() {
        return true;
    }

    @Override // defpackage.oz3
    public final void c() {
        if (this.b) {
            chj.D("Camera2CapturePipeline", "cancel TriggerAF");
            this.a.h.a(true, false);
        }
    }
}
