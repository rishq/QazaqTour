package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class td2 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ Object f;

    public /* synthetic */ td2(Object obj, String str, long j, long j2, byte b) {
        this.b = b;
        this.f = obj;
        this.c = str;
        this.d = j;
        this.e = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        vd2 vd2Var = (vd2) this.f;
        switch (b) {
            case 0:
                g2b g2bVar = vd2Var.b;
                String str = va20.a;
                cl8 cl8Var = g2bVar.b.s;
                fz0 fz0VarN = cl8Var.N();
                cl8Var.O(fz0VarN, 1008, new ok8(fz0VarN, this.c, this.e, this.d, (byte) 1));
                break;
            default:
                g2b g2bVar2 = vd2Var.b;
                String str2 = va20.a;
                cl8 cl8Var2 = g2bVar2.b.s;
                fz0 fz0VarN2 = cl8Var2.N();
                cl8Var2.O(fz0VarN2, 1016, new ok8(fz0VarN2, this.c, this.e, this.d, (byte) 3));
                break;
        }
    }
}
