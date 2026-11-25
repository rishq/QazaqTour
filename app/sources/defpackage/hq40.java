package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class hq40 implements Runnable {
    public final /* synthetic */ byte b;
    public boolean c;
    public final iq40 d;

    public hq40(iq40 iq40Var) {
        this.b = (byte) 2;
        this.c = false;
        this.d = iq40Var;
    }

    public void a() {
        this.c = true;
        this.d.l();
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        iq40 iq40Var = this.d;
        switch (b) {
            case 0:
                iq40Var.c("windowFocusChanged", "hasWindowFocus", String.valueOf(this.c));
                break;
            case 1:
                iq40Var.c("windowVisibilityChanged", "isVisible", String.valueOf(this.c));
                break;
            default:
                if (!this.c) {
                    iq40Var.l();
                    rp50 rp50Var = m170.l;
                    rp50Var.removeCallbacks(this);
                    rp50Var.postDelayed(this, 250L);
                }
                break;
        }
    }

    public /* synthetic */ hq40(iq40 iq40Var, boolean z, byte b) {
        this.b = b;
        this.d = iq40Var;
        this.c = z;
    }
}
