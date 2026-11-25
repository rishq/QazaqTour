package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nk8 implements vpi {
    public final /* synthetic */ byte b;
    public final /* synthetic */ fz0 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ nk8(fz0 fz0Var, int i) {
        this.b = (byte) 2;
        this.c = fz0Var;
        this.d = i;
    }

    @Override // defpackage.vpi
    public final void invoke(Object obj) {
        byte b = this.b;
        boolean z = this.d;
        fz0 fz0Var = this.c;
        gz0 gz0Var = (gz0) obj;
        switch (b) {
            case 0:
                gz0Var.b(fz0Var, z);
                break;
            case 1:
                gz0Var.getClass();
                gz0Var.M(fz0Var, z);
                break;
            case 2:
                gz0Var.A(fz0Var, z ? 1 : 0);
                break;
            case 3:
                gz0Var.a(fz0Var, z);
                break;
            default:
                gz0Var.s(fz0Var, z);
                break;
        }
    }

    public /* synthetic */ nk8(fz0 fz0Var, boolean z, byte b) {
        this.b = b;
        this.c = fz0Var;
        this.d = z;
    }
}
