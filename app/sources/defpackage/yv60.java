package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yv60 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ long c;
    public final /* synthetic */ vv60 d;

    public /* synthetic */ yv60(vv60 vv60Var, long j, byte b) {
        this.b = b;
        this.c = j;
        this.d = vv60Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        vv60 vv60Var = this.d;
        switch (b) {
            case 0:
                vv60Var.S1();
                vv60Var.Y0();
                vd60 vd60Var = vv60Var.j().p;
                long j = this.c;
                vd60Var.a(Long.valueOf(j), "Activity paused, time");
                dw60 dw60Var = vv60Var.i;
                vv60 vv60Var2 = (vv60) dw60Var.c;
                ((ln60) vv60Var2.c).o.getClass();
                bw60 bw60Var = new bw60(dw60Var, System.currentTimeMillis(), j);
                dw60Var.b = bw60Var;
                vv60Var2.e.postDelayed(bw60Var, 2000L);
                if (((ln60) vv60Var.c).h.g2()) {
                    ((gw60) vv60Var.h.d).a();
                }
                break;
            default:
                vv60Var.S1();
                kl8 kl8Var = vv60Var.h;
                vv60Var.Y0();
                vd60 vd60Var2 = vv60Var.j().p;
                long j2 = this.c;
                vd60Var2.a(Long.valueOf(j2), "Activity resumed, time");
                ln60 ln60Var = (ln60) vv60Var.c;
                boolean zE2 = ln60Var.h.e2(null, se40.N0);
                wu30 wu30Var = ln60Var.h;
                if (zE2) {
                    if (wu30Var.g2() || vv60Var.f) {
                        ((vv60) kl8Var.e).S1();
                        ((gw60) kl8Var.d).a();
                        kl8Var.b = j2;
                        kl8Var.c = j2;
                    }
                } else if (wu30Var.g2() || vv60Var.K1().v.d()) {
                    ((vv60) kl8Var.e).S1();
                    ((gw60) kl8Var.d).a();
                    kl8Var.b = j2;
                    kl8Var.c = j2;
                }
                dw60 dw60Var2 = vv60Var.i;
                vv60 vv60Var3 = (vv60) dw60Var2.c;
                vv60Var3.S1();
                bw60 bw60Var2 = (bw60) dw60Var2.b;
                if (bw60Var2 != null) {
                    vv60Var3.e.removeCallbacks(bw60Var2);
                }
                vv60Var3.K1().v.c(false);
                vv60Var3.S1();
                vv60Var3.f = false;
                if (((ln60) vv60Var3.c).h.e2(null, se40.K0) && vv60Var3.V1().o) {
                    vv60Var3.j().p.b("Retrying trigger URI registration in foreground");
                    vv60Var3.V1().v2();
                }
                sk40 sk40Var = vv60Var.g;
                vv60 vv60Var4 = (vv60) sk40Var.b;
                ln60 ln60Var2 = (ln60) vv60Var4.c;
                vv60Var4.S1();
                if (ln60Var2.f()) {
                    ln60Var2.o.getClass();
                    sk40Var.k(System.currentTimeMillis());
                }
                break;
        }
    }
}
