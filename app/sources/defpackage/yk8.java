package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yk8 implements vpi {
    public final /* synthetic */ byte b;
    public final /* synthetic */ fz0 c;

    public /* synthetic */ yk8(fz0 fz0Var, zh8 zh8Var, byte b) {
        this.b = b;
        this.c = fz0Var;
    }

    @Override // defpackage.vpi
    public final void invoke(Object obj) {
        byte b = this.b;
        fz0 fz0Var = this.c;
        gz0 gz0Var = (gz0) obj;
        switch (b) {
            case 0:
                gz0Var.G(fz0Var);
                break;
            case 1:
                gz0Var.o(fz0Var);
                break;
            default:
                gz0Var.l(fz0Var);
                break;
        }
    }
}
