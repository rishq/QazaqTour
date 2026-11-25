package defpackage;

import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class hz3 implements oz3 {
    public final ky3 a;
    public final qop b;
    public final int c;
    public boolean d = false;

    public hz3(ky3 ky3Var, int i, qop qopVar) {
        this.a = ky3Var;
        this.c = i;
        this.b = qopVar;
    }

    @Override // defpackage.oz3
    public final lpi a(TotalCaptureResult totalCaptureResult) {
        if (!vz3.j(this.c, totalCaptureResult)) {
            return k4q.T(Boolean.FALSE);
        }
        chj.D("Camera2CapturePipeline", "Trigger AE");
        this.d = true;
        tw3 tw3Var = new tw3();
        tw3Var.c = new k8t();
        ww3 ww3Var = new ww3(tw3Var);
        tw3Var.b = ww3Var;
        tw3Var.a = cy3.class;
        try {
            this.a.h.f(tw3Var);
            this.b.c = true;
            tw3Var.a = "AePreCapture";
        } catch (Exception e) {
            ww3Var.a(e);
        }
        u5e u5eVarA = u5e.a(ww3Var);
        gz3 gz3Var = new gz3((byte) 0);
        return k4q.c0(u5eVarA, new ox50((Object) gz3Var, (byte) 26), pg9.b());
    }

    @Override // defpackage.oz3
    public final boolean b() {
        return this.c == 0;
    }

    @Override // defpackage.oz3
    public final void c() {
        if (this.d) {
            chj.D("Camera2CapturePipeline", "cancel TriggerAePreCapture");
            this.a.h.a(false, true);
            this.b.c = false;
        }
    }
}
