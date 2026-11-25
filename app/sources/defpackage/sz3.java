package defpackage;

import android.hardware.camera2.TotalCaptureResult;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sz3 implements oz3 {
    public final ky3 a;
    public final dmv b;
    public final dif c;
    public final cbg d;
    public final vwh e;

    public sz3(ky3 ky3Var, dmv dmvVar, dif difVar, vwh vwhVar) {
        this.a = ky3Var;
        this.b = dmvVar;
        this.c = difVar;
        this.e = vwhVar;
        cbg cbgVar = ky3Var.r;
        Objects.requireNonNull(cbgVar);
        this.d = cbgVar;
    }

    @Override // defpackage.oz3
    public final lpi a(TotalCaptureResult totalCaptureResult) {
        chj.D("Camera2CapturePipeline", "ScreenFlashTask#preCapture");
        AtomicReference atomicReference = new AtomicReference();
        tw3 tw3Var = new tw3();
        tw3Var.c = new k8t();
        ww3 ww3Var = new ww3(tw3Var);
        tw3Var.b = ww3Var;
        tw3Var.a = cy3.class;
        byte b = 0;
        try {
            atomicReference.set(new qz3(tw3Var, (byte) 0));
            tw3Var.a = "OnScreenFlashUiApplied";
        } catch (Exception e) {
            ww3Var.a(e);
        }
        tw3 tw3Var2 = new tw3();
        tw3Var2.c = new k8t();
        ww3 ww3Var2 = new ww3(tw3Var2);
        tw3Var2.b = ww3Var2;
        tw3Var2.a = cy3.class;
        try {
            ((dif) doj.D()).execute(new h1(this, atomicReference, tw3Var2, (byte) 7));
            tw3Var2.a = "OnScreenFlashStart";
        } catch (Exception e2) {
            ww3Var2.a(e2);
        }
        u5e u5eVarA = u5e.a(ww3Var2);
        rz3 rz3Var = new rz3(this, b);
        dmv dmvVar = this.b;
        ed4 ed4VarC0 = k4q.c0(k4q.c0(k4q.c0(k4q.c0(k4q.c0(u5eVarA, rz3Var, dmvVar), new rz3(this, (byte) 1), dmvVar), new e30((Object) this, (Object) ww3Var, (byte) 4), dmvVar), new rz3(this, (byte) 2), dmvVar), new rz3(this, (byte) 3), dmvVar);
        gz3 gz3Var = new gz3((byte) 5);
        return k4q.c0(ed4VarC0, new ox50((Object) gz3Var, (byte) 26), pg9.b());
    }

    @Override // defpackage.oz3
    public final boolean b() {
        return false;
    }

    @Override // defpackage.oz3
    public final void c() {
        ky3 ky3Var = this.a;
        jmd jmdVar = ky3Var.h;
        chj.D("Camera2CapturePipeline", "ScreenFlashTask#postCapture");
        if (this.e.E0()) {
            ky3Var.m(0);
        }
        jmdVar.c(false).k(new n((byte) 7), this.b);
        jmdVar.a(false, true);
        ScheduledExecutorService scheduledExecutorServiceD = doj.D();
        cbg cbgVar = this.d;
        Objects.requireNonNull(cbgVar);
        ((dif) scheduledExecutorServiceD).execute(new a7(cbgVar, (byte) 19));
    }
}
