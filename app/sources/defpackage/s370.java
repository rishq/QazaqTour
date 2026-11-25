package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class s370 implements Runnable {
    public final /* synthetic */ byte b;
    public final j470 c;

    public /* synthetic */ s370(j470 j470Var, byte b) {
        this.b = b;
        this.c = j470Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        j470 j470Var = this.c;
        switch (b) {
            case 0:
                j470Var.F = true;
                break;
            case 1:
                j470Var.t();
                break;
            case 2:
                if (!j470Var.L) {
                    x270 x270Var = j470Var.o;
                    x270Var.getClass();
                    x270Var.j(j470Var);
                }
                break;
            default:
                for (n470 n470Var : j470Var.q) {
                    n470Var.m(true);
                    if (n470Var.z != null) {
                        n470Var.z = null;
                        n470Var.e = null;
                    }
                }
                xd50 xd50Var = j470Var.j;
                if (((cs30) xd50Var.d) != null) {
                    xd50Var.d = null;
                }
                xd50Var.e = null;
                break;
        }
    }
}
