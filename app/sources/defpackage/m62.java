package defpackage;

import androidx.media3.ui.AspectRatioFrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class m62 implements Runnable {
    public final /* synthetic */ byte b;
    public boolean c;
    public final /* synthetic */ Object d;

    public /* synthetic */ m62(Object obj, boolean z, byte b) {
        this.b = b;
        this.d = obj;
        this.c = z;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x009c  */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z = false;
        switch (this.b) {
            case 0:
                this.c = false;
                int i = AspectRatioFrameLayout.e;
                break;
            case 1:
                ((LinearLayoutManager) this.d).n1(this.c);
                break;
            case 2:
                vgw vgwVar = (vgw) this.d;
                boolean z2 = this.c;
                ta20.w();
                rc2 rc2Var = (rc2) vgwVar.b;
                boolean z3 = rc2Var.b;
                rc2Var.b = z2;
                if (z3 != z2) {
                    ((ugw) rc2Var.c).a(z2);
                }
                break;
            case 3:
                ((pk40) this.d).a0(this.c);
                break;
            case 4:
                x550 x550Var = (x550) this.d;
                boolean z4 = this.c;
                c750 c750Var = x550Var.u;
                if (c750Var != null) {
                    x550Var.l.g(null, c750Var.d(), x550Var.u.m(), x550Var.u.o(), z4, x550Var.j(), 0);
                } else {
                    zvz.R("Ad should be associated with an ad view before calling recordCustomClickGesture()");
                }
                break;
            case 5:
                es60 es60Var = (es60) this.d;
                boolean z5 = this.c;
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    es60.p(es60Var.k, es60Var.m, z5, es60Var.n).l();
                } catch (NullPointerException e) {
                    es60Var.i.u(2027, System.currentTimeMillis() - jCurrentTimeMillis, e);
                    return;
                }
                break;
            case 6:
                uq60 uq60Var = (uq60) this.d;
                boolean zF = ((ln60) uq60Var.c).f();
                ln60 ln60Var = (ln60) uq60Var.c;
                boolean z6 = ln60Var.B != null && ln60Var.B.booleanValue();
                ln60 ln60Var2 = (ln60) uq60Var.c;
                boolean z7 = this.c;
                ln60Var2.B = Boolean.valueOf(z7);
                if (z6 == z7) {
                    qc60 qc60Var = ((ln60) uq60Var.c).j;
                    ln60.e(qc60Var);
                    qc60Var.p.a(Boolean.valueOf(z7), "Default data collection state already set to");
                }
                if (((ln60) uq60Var.c).f() != zF) {
                    boolean zF2 = ((ln60) uq60Var.c).f();
                    ln60 ln60Var3 = (ln60) uq60Var.c;
                    if (ln60Var3.B != null && ln60Var3.B.booleanValue()) {
                        z = true;
                    }
                    if (zF2 != z) {
                        qc60 qc60Var2 = ((ln60) uq60Var.c).j;
                        ln60.e(qc60Var2);
                        qc60Var2.m.c("Default data collection is different than actual status", Boolean.valueOf(z7), Boolean.valueOf(zF));
                    }
                } else {
                    qc60 qc60Var3 = ((ln60) uq60Var.c).j;
                    ln60.e(qc60Var3);
                    qc60Var3.m.c("Default data collection is different than actual status", Boolean.valueOf(z7), Boolean.valueOf(zF));
                }
                uq60Var.S();
                break;
            case 7:
                ((rx60) this.d).e(this.c, false);
                break;
            default:
                ir30 ir30Var = (ir30) this.d;
                boolean z8 = this.c;
                int i2 = vi50.a;
                fq60 fq60Var = ir30Var.b.b;
                if (fq60Var.P != z8) {
                    fq60Var.P = z8;
                    q7c q7cVar = fq60Var.n;
                    q7cVar.i(23, new e060((byte) 8));
                    q7cVar.h();
                    break;
                }
                break;
        }
    }

    public m62(AspectRatioFrameLayout aspectRatioFrameLayout) {
        this.b = (byte) 0;
        this.d = aspectRatioFrameLayout;
    }
}
