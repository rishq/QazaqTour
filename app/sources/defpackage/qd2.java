package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qd2 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qd2(Object obj, int i, long j, long j2, byte b) {
        this.b = b;
        this.f = obj;
        this.c = i;
        this.d = j;
        this.e = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Object obj = this.f;
        switch (b) {
            case 0:
                g2b g2bVar = ((vd2) obj).b;
                String str = va20.a;
                cl8 cl8Var = g2bVar.b.s;
                final fz0 fz0VarN = cl8Var.N();
                final int i = this.c;
                final long j = this.d;
                final long j2 = this.e;
                cl8Var.O(fz0VarN, 1011, new vpi() { // from class: rk8
                    @Override // defpackage.vpi
                    public final void invoke(Object obj2) {
                        ((gz0) obj2).J(fz0VarN, i, j, j2);
                    }
                });
                break;
            default:
                cl8 cl8Var2 = ((c03) obj).b;
                k3l k3lVar = cl8Var2.e;
                fz0 fz0VarR = cl8Var2.r(((sfg) k3lVar.d).isEmpty() ? null : (ark) si3.C((sfg) k3lVar.d));
                cl8Var2.O(fz0VarR, 1006, new al8(fz0VarR, this.c, this.d, this.e));
                break;
        }
    }
}
