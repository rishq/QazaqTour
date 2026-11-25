package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class rz3 implements d72, uw3 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ sz3 c;

    public /* synthetic */ rz3(sz3 sz3Var, byte b) {
        this.b = b;
        this.c = sz3Var;
    }

    @Override // defpackage.d72
    /* JADX INFO: renamed from: apply */
    public lpi mo567apply(Object obj) {
        byte b = this.b;
        byte b2 = 4;
        sz3 sz3Var = this.c;
        switch (b) {
            case 0:
                return sz3Var.a.h.c(true);
            case 1:
                return dl5.G(new rz3(sz3Var, b2));
            case 2:
                return sz3Var.a.h.e();
            default:
                dif difVar = sz3Var.c;
                ky3 ky3Var = sz3Var.a;
                pz3 pz3Var = new pz3(new gz3((byte) 4));
                ky3Var.k(pz3Var);
                s41 s41Var = new s41(ky3Var, pz3Var, (byte) 20);
                dmv dmvVar = ky3Var.c;
                ww3 ww3Var = pz3Var.b;
                ww3Var.c.k(s41Var, dmvVar);
                return dl5.G(new z5e(ww3Var, difVar, 2000L, (byte) 0));
        }
    }

    @Override // defpackage.uw3
    public Object u(tw3 tw3Var) {
        sz3 sz3Var = this.c;
        if (!sz3Var.e.E0()) {
            tw3Var.a(null);
            return "EnableTorchInternal";
        }
        chj.D("Camera2CapturePipeline", "ScreenFlashTask#preCapture: enable torch");
        sz3Var.a.m(2);
        tw3Var.a(null);
        return "EnableTorchInternal";
    }
}
