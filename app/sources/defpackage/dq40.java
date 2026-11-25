package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dq40 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ fq40 e;

    public /* synthetic */ dq40(fq40 fq40Var, int i, int i2, byte b) {
        this.b = b;
        this.c = i;
        this.d = i2;
        this.e = fq40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        int i = this.d;
        int i2 = this.c;
        fq40 fq40Var = this.e;
        switch (b) {
            case 0:
                iq40 iq40Var = ((eq40) fq40Var).q;
                if (iq40Var != null) {
                    iq40Var.j(i2, i);
                }
                break;
            default:
                iq40 iq40Var2 = ((vr40) fq40Var).g;
                if (iq40Var2 != null) {
                    iq40Var2.j(i2, i);
                }
                break;
        }
    }
}
