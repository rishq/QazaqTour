package defpackage;

import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uz3 implements oz3 {
    public final ky3 a;
    public final int b;
    public boolean c = false;
    public final dmv d;
    public final dif e;
    public final boolean f;

    public uz3(ky3 ky3Var, int i, dmv dmvVar, dif difVar, boolean z) {
        this.a = ky3Var;
        this.b = i;
        this.d = dmvVar;
        this.e = difVar;
        this.f = z;
    }

    @Override // defpackage.oz3
    public final lpi a(TotalCaptureResult totalCaptureResult) {
        chj.D("Camera2CapturePipeline", "TorchTask#preCapture: isFlashRequired = " + vz3.j(this.b, totalCaptureResult));
        if (vz3.j(this.b, totalCaptureResult)) {
            if (this.a.s == 0) {
                chj.D("Camera2CapturePipeline", "Turn on torch");
                final byte b = 1;
                this.c = true;
                tw3 tw3Var = new tw3();
                tw3Var.c = new k8t();
                ww3 ww3Var = new ww3(tw3Var);
                tw3Var.b = ww3Var;
                tw3Var.a = cy3.class;
                try {
                    this.a.j.a(tw3Var, 2);
                    tw3Var.a = "TorchOn";
                } catch (Exception e) {
                    ww3Var.a(e);
                }
                u5e u5eVarA = u5e.a(ww3Var);
                final byte b2 = 0;
                return k4q.c0(k4q.c0(k4q.c0(u5eVarA, new d72(this) { // from class: tz3
                    public final /* synthetic */ uz3 c;

                    {
                        this.c = this;
                    }

                    @Override // defpackage.d72
                    /* JADX INFO: renamed from: apply */
                    public final lpi mo567apply(Object obj) {
                        byte b3 = b2;
                        uz3 uz3Var = this.c;
                        switch (b3) {
                            case 0:
                                return uz3Var.f ? uz3Var.a.h.e() : dfg.d;
                            default:
                                dif difVar = uz3Var.e;
                                ky3 ky3Var = uz3Var.a;
                                pz3 pz3Var = new pz3(new gz3((byte) 6));
                                ky3Var.k(pz3Var);
                                s41 s41Var = new s41(ky3Var, pz3Var, (byte) 20);
                                dmv dmvVar = ky3Var.c;
                                ww3 ww3Var2 = pz3Var.b;
                                ww3Var2.c.k(s41Var, dmvVar);
                                return dl5.G(new z5e(ww3Var2, difVar, 2000L, (byte) 0));
                        }
                    }
                }, this.d), new d72(this) { // from class: tz3
                    public final /* synthetic */ uz3 c;

                    {
                        this.c = this;
                    }

                    @Override // defpackage.d72
                    /* JADX INFO: renamed from: apply */
                    public final lpi mo567apply(Object obj) {
                        byte b3 = b;
                        uz3 uz3Var = this.c;
                        switch (b3) {
                            case 0:
                                return uz3Var.f ? uz3Var.a.h.e() : dfg.d;
                            default:
                                dif difVar = uz3Var.e;
                                ky3 ky3Var = uz3Var.a;
                                pz3 pz3Var = new pz3(new gz3((byte) 6));
                                ky3Var.k(pz3Var);
                                s41 s41Var = new s41(ky3Var, pz3Var, (byte) 20);
                                dmv dmvVar = ky3Var.c;
                                ww3 ww3Var2 = pz3Var.b;
                                ww3Var2.c.k(s41Var, dmvVar);
                                return dl5.G(new z5e(ww3Var2, difVar, 2000L, (byte) 0));
                        }
                    }
                }, this.d), new ox50((Object) new gz3((byte) 5), (byte) 26), pg9.b());
            }
            chj.D("Camera2CapturePipeline", "Torch already on, not turn on");
        }
        return k4q.T(Boolean.FALSE);
    }

    @Override // defpackage.oz3
    public final boolean b() {
        return this.b == 0;
    }

    @Override // defpackage.oz3
    public final void c() {
        if (this.c) {
            ky3 ky3Var = this.a;
            ky3Var.j.a(null, 0);
            chj.D("Camera2CapturePipeline", "Turning off torch");
            if (this.f) {
                ky3Var.h.a(false, true);
            }
        }
    }
}
