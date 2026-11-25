package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class py3 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bz3 c;

    public /* synthetic */ py3(bz3 bz3Var, byte b) {
        this.b = b;
        this.c = bz3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        bz3 bz3Var = this.c;
        switch (b) {
            case 0:
                bz3Var.A = false;
                bz3Var.z = false;
                bz3Var.u("OpenCameraConfigAndClose is done, state: " + bz3Var.f, null);
                int iOrdinal = bz3Var.f.ordinal();
                if (iOrdinal == 1 || iOrdinal == 5) {
                    oo3.D(null, bz3Var.r.isEmpty());
                    bz3Var.v();
                } else if (iOrdinal == 7) {
                    int i = bz3Var.m;
                    if (i == 0) {
                        bz3Var.J(false);
                    } else {
                        bz3Var.u("OpenCameraConfigAndClose in error: ".concat(bz3.w(i)), null);
                        bz3Var.j.b();
                    }
                } else {
                    bz3Var.u("OpenCameraConfigAndClose finished while in state: " + bz3Var.f, null);
                }
                break;
            default:
                bz3Var.u("Camera is removed. Updating state and cleaning up.", null);
                xy3 xy3Var = bz3Var.f;
                xy3 xy3Var2 = xy3.RELEASING;
                if (xy3Var != xy3Var2 && bz3Var.f != xy3.RELEASED) {
                    zq2 zq2Var = new zq2(null, 8);
                    bz3Var.h.F(j34.CLOSED, zq2Var);
                    bz3Var.F(xy3Var2, zq2Var, true);
                    bz3Var.j.a();
                    bz3Var.M.e();
                    if (bz3Var.l == null) {
                        bz3Var.v();
                    } else {
                        bz3Var.r();
                    }
                    break;
                }
                break;
        }
    }
}
