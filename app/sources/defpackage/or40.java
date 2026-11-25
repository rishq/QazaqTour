package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class or40 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ vr40 c;

    public /* synthetic */ or40(vr40 vr40Var, byte b) {
        this.b = b;
        this.c = vr40Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        vr40 vr40Var = this.c;
        switch (b) {
            case 0:
                iq40 iq40Var = vr40Var.g;
                if (iq40Var != null) {
                    iq40Var.h();
                }
                break;
            case 1:
                iq40 iq40Var2 = vr40Var.g;
                if (iq40Var2 != null) {
                    iq40Var2.f();
                }
                break;
            case 2:
                nr40 nr40Var = vr40Var.c;
                float f = nr40Var.c ? nr40Var.e ? 0.0f : nr40Var.f : 0.0f;
                ts40 ts40Var = vr40Var.i;
                if (ts40Var == null) {
                    zvz.W("Trying to set volume before player is initialized.");
                } else {
                    try {
                        bu60 bu60Var = ts40Var.h;
                        if (bu60Var != null) {
                            bu60Var.e.h();
                            bu60Var.d.l2(f);
                        }
                    } catch (IOException e) {
                        zvz.X("", e);
                        return;
                    }
                }
                break;
            case 3:
                iq40 iq40Var3 = vr40Var.g;
                if (iq40Var3 != null) {
                    iq40Var3.i();
                }
                break;
            case 4:
                iq40 iq40Var4 = vr40Var.g;
                if (iq40Var4 != null) {
                    iq40Var4.e();
                }
                break;
            case 5:
                iq40 iq40Var5 = vr40Var.g;
                if (iq40Var5 != null) {
                    hq40 hq40Var = iq40Var5.f;
                    hq40Var.c = false;
                    rp50 rp50Var = m170.l;
                    rp50Var.removeCallbacks(hq40Var);
                    rp50Var.postDelayed(hq40Var, 250L);
                    rp50Var.post(new gq40(iq40Var5, (byte) 1));
                }
                break;
            case 6:
                iq40 iq40Var6 = vr40Var.g;
                if (iq40Var6 != null) {
                    iq40Var6.d();
                }
                break;
            default:
                iq40 iq40Var7 = vr40Var.g;
                if (iq40Var7 != null) {
                    iq40Var7.g();
                }
                break;
        }
    }
}
