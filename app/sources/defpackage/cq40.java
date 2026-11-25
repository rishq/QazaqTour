package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cq40 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ eq40 c;

    public /* synthetic */ cq40(eq40 eq40Var, byte b) {
        this.b = b;
        this.c = eq40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        eq40 eq40Var = this.c;
        switch (b) {
            case 0:
                iq40 iq40Var = eq40Var.q;
                if (iq40Var != null) {
                    iq40Var.d();
                }
                break;
            case 1:
                iq40 iq40Var2 = eq40Var.q;
                if (iq40Var2 != null) {
                    hq40 hq40Var = iq40Var2.f;
                    hq40Var.c = false;
                    rp50 rp50Var = m170.l;
                    rp50Var.removeCallbacks(hq40Var);
                    rp50Var.postDelayed(hq40Var, 250L);
                    rp50Var.post(new gq40(iq40Var2, (byte) 1));
                }
                break;
            case 2:
                iq40 iq40Var3 = eq40Var.q;
                if (iq40Var3 != null) {
                    iq40Var3.e();
                    eq40Var.q.i();
                }
                break;
            case 3:
                iq40 iq40Var4 = eq40Var.q;
                if (iq40Var4 != null) {
                    if (!eq40Var.r) {
                        iq40Var4.h();
                        eq40Var.r = true;
                    }
                    eq40Var.q.f();
                }
                break;
            default:
                iq40 iq40Var5 = eq40Var.q;
                if (iq40Var5 != null) {
                    iq40Var5.e();
                }
                break;
        }
    }
}
