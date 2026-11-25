package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ty2 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ uy2 c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ty2(uy2 uy2Var, Object obj, byte b) {
        this.b = b;
        this.c = uy2Var;
        this.d = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        Object obj = this.d;
        uy2 uy2Var = this.c;
        switch (b) {
            case 0:
                if (uy2Var.a == 0) {
                    uy2Var.q(obj);
                }
                break;
            default:
                int i = uy2Var.a - 1;
                uy2Var.a = i;
                if (i == 0) {
                    uy2Var.q(obj);
                }
                break;
        }
    }
}
