package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pk8 implements vpi {
    public final /* synthetic */ byte b;
    public final /* synthetic */ fz0 c;
    public final /* synthetic */ int d;

    public /* synthetic */ pk8(fz0 fz0Var, int i, long j) {
        this.b = (byte) 5;
        this.c = fz0Var;
        this.d = i;
    }

    @Override // defpackage.vpi
    public final void invoke(Object obj) {
        byte b = this.b;
        int i = this.d;
        fz0 fz0Var = this.c;
        gz0 gz0Var = (gz0) obj;
        switch (b) {
            case 0:
                gz0Var.C(fz0Var, i);
                break;
            case 1:
                gz0Var.Q(fz0Var, i);
                break;
            case 2:
                gz0Var.B(fz0Var, i);
                break;
            case 3:
                gz0Var.w(fz0Var, i);
                break;
            case 4:
                gz0Var.y(fz0Var, i);
                break;
            case 5:
                gz0Var.x(fz0Var, i);
                break;
            default:
                gz0Var.H(fz0Var, i);
                break;
        }
    }

    public /* synthetic */ pk8(fz0 fz0Var, int i, byte b) {
        this.b = b;
        this.c = fz0Var;
        this.d = i;
    }

    public /* synthetic */ pk8(fz0 fz0Var, hqk hqkVar, int i) {
        this.b = (byte) 0;
        this.c = fz0Var;
        this.d = i;
    }
}
