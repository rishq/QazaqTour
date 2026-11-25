package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ok8 implements vpi {
    public final /* synthetic */ byte b;
    public final /* synthetic */ fz0 c;
    public final /* synthetic */ String d;

    public /* synthetic */ ok8(fz0 fz0Var, String str, byte b) {
        this.b = b;
        this.c = fz0Var;
        this.d = str;
    }

    @Override // defpackage.vpi
    public final void invoke(Object obj) {
        byte b = this.b;
        String str = this.d;
        fz0 fz0Var = this.c;
        gz0 gz0Var = (gz0) obj;
        switch (b) {
            case 0:
                gz0Var.t(fz0Var, str);
                break;
            case 1:
                gz0Var.getClass();
                gz0Var.u(fz0Var, str);
                break;
            case 2:
                gz0Var.D(fz0Var, str);
                break;
            default:
                gz0Var.getClass();
                gz0Var.L(fz0Var, str);
                break;
        }
    }

    public /* synthetic */ ok8(fz0 fz0Var, String str, long j, long j2, byte b) {
        this.b = b;
        this.c = fz0Var;
        this.d = str;
    }
}
