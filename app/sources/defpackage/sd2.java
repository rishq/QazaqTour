package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sd2 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ vd2 c;

    public /* synthetic */ sd2(vd2 vd2Var, Exception exc, byte b) {
        this.b = b;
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
                cl8Var.O(cl8Var.N(), 1029, new oa6((byte) 28));
                break;
            default:
                g2b g2bVar2 = vd2Var.b;
                String str2 = va20.a;
                cl8 cl8Var2 = g2bVar2.b.s;
                cl8Var2.O(cl8Var2.N(), 1014, new xk8((byte) 6));
                break;
        }
    }
}
