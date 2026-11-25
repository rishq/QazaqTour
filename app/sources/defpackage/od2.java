package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class od2 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ vd2 c;
    public final /* synthetic */ xd2 d;

    public /* synthetic */ od2(vd2 vd2Var, xd2 xd2Var, byte b) {
        this.b = b;
        this.c = vd2Var;
        this.d = xd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        final xd2 xd2Var = this.d;
        vd2 vd2Var = this.c;
        switch (b) {
            case 0:
                g2b g2bVar = vd2Var.b;
                String str = va20.a;
                cl8 cl8Var = g2bVar.b.s;
                final fz0 fz0VarN = cl8Var.N();
                final byte b2 = 1;
                cl8Var.O(fz0VarN, 1032, new vpi() { // from class: bl8
                    @Override // defpackage.vpi
                    public final void invoke(Object obj) {
                        byte b3 = b2;
                        xd2 xd2Var2 = xd2Var;
                        fz0 fz0Var = fz0VarN;
                        gz0 gz0Var = (gz0) obj;
                        switch (b3) {
                            case 0:
                                gz0Var.k(fz0Var, xd2Var2);
                                break;
                            default:
                                gz0Var.E(fz0Var, xd2Var2);
                                break;
                        }
                    }
                });
                break;
            default:
                g2b g2bVar2 = vd2Var.b;
                String str2 = va20.a;
                cl8 cl8Var2 = g2bVar2.b.s;
                final fz0 fz0VarN2 = cl8Var2.N();
                final byte b3 = 0;
                cl8Var2.O(fz0VarN2, 1031, new vpi() { // from class: bl8
                    @Override // defpackage.vpi
                    public final void invoke(Object obj) {
                        byte b4 = b3;
                        xd2 xd2Var2 = xd2Var;
                        fz0 fz0Var = fz0VarN2;
                        gz0 gz0Var = (gz0) obj;
                        switch (b4) {
                            case 0:
                                gz0Var.k(fz0Var, xd2Var2);
                                break;
                            default:
                                gz0Var.E(fz0Var, xd2Var2);
                                break;
                        }
                    }
                });
                break;
        }
    }
}
