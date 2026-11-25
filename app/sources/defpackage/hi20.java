package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hi20 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ vd2 c;
    public final /* synthetic */ zh8 d;

    public /* synthetic */ hi20(vd2 vd2Var, zh8 zh8Var, byte b) {
        this.b = b;
        this.c = vd2Var;
        this.d = zh8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                vd2 vd2Var = this.c;
                zh8 zh8Var = this.d;
                g2b g2bVar = vd2Var.b;
                String str = va20.a;
                cl8 cl8Var = g2bVar.b.s;
                fz0 fz0VarN = cl8Var.N();
                cl8Var.O(fz0VarN, 1015, new yk8(fz0VarN, zh8Var, (byte) 2));
                break;
            default:
                vd2 vd2Var2 = this.c;
                zh8 zh8Var2 = this.d;
                synchronized (zh8Var2) {
                }
                g2b g2bVar2 = vd2Var2.b;
                String str2 = va20.a;
                cl8 cl8Var2 = g2bVar2.b.s;
                fz0 fz0VarR = cl8Var2.r((ark) cl8Var2.e.g);
                cl8Var2.O(fz0VarR, 1020, new e30((Object) fz0VarR, (Object) zh8Var2, (byte) 16));
                break;
        }
    }
}
