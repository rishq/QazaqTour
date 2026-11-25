package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gi20 implements Runnable {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ vd2 c;

    public /* synthetic */ gi20(int i, long j, vd2 vd2Var) {
        this.c = vd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        vd2 vd2Var = this.c;
        switch (b) {
            case 0:
                g2b g2bVar = vd2Var.b;
                String str = va20.a;
                cl8 cl8Var = g2bVar.b.s;
                cl8Var.O(cl8Var.r((ark) cl8Var.e.g), 1021, new xk8((byte) 2));
                break;
            default:
                g2b g2bVar2 = vd2Var.b;
                String str2 = va20.a;
                cl8 cl8Var2 = g2bVar2.b.s;
                cl8Var2.O(cl8Var2.N(), 1030, new xk8((byte) 1));
                break;
        }
    }

    public /* synthetic */ gi20(vd2 vd2Var, Exception exc) {
        this.c = vd2Var;
    }
}
