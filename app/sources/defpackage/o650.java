package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o650 implements sl60 {
    public final /* synthetic */ byte a = 0;
    public final wl60 b;
    public final wl60 c;
    public final rl60 d;
    public final wl60 e;
    public final wl60 f;
    public final wl60 g;
    public final wl60 h;
    public final wl60 i;

    public o650(hu40 hu40Var, q050 q050Var, wl60 wl60Var, sf40 sf40Var, sl60 sl60Var, sl60 sl60Var2, rl60 rl60Var, rl60 rl60Var2) {
        this.b = hu40Var;
        this.c = q050Var;
        this.e = wl60Var;
        this.g = sf40Var;
        this.h = sl60Var;
        this.i = sl60Var2;
        this.f = rl60Var;
        this.d = rl60Var2;
    }

    public n650 a() {
        mp60 mp60VarG = ((hu40) this.b).g();
        dq50 dq50VarA = ((q050) this.c).a();
        d650 d650Var = (d650) this.e.g();
        b650 b650VarA = ((sf40) this.g).a();
        y650 y650Var = (y650) ((sl60) this.h).g();
        b750 b750Var = (b750) ((sl60) this.i).g();
        Executor executor = (Executor) this.f.g();
        pp40 pp40Var = qp40.a;
        av50.b(pp40Var);
        return new n650(mp60VarG, dq50VarA, d650Var, b650VarA, y650Var, b750Var, executor, pp40Var, (z550) this.d.g());
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        wl60 wl60Var = this.e;
        wl60 wl60Var2 = this.c;
        wl60 wl60Var3 = this.b;
        wl60 wl60Var4 = this.i;
        wl60 wl60Var5 = this.h;
        wl60 wl60Var6 = this.g;
        rl60 rl60Var = this.d;
        wl60 wl60Var7 = this.f;
        switch (b) {
            case 0:
                return a();
            case 1:
                return new a850(((q050) wl60Var3).a(), (Executor) wl60Var2.g(), (i950) rl60Var.g(), (Context) ((rl60) wl60Var6).g(), (pa50) wl60Var.g(), (it50) wl60Var7.g(), (cf50) wl60Var5.g(), (y850) ((rl60) wl60Var4).g());
            case 2:
                return new q850((w050) rl60Var.g(), (n150) ((rl60) wl60Var).g(), (t150) wl60Var3.g(), (y150) ((rl60) wl60Var7).g(), (t250) wl60Var2.g(), ((lz40) wl60Var6).a(), ((lz40) wl60Var5).b.A(), (yw40) ((rl60) wl60Var4).g());
            case 3:
                return new ec50((fc50) rl60Var.g(), (qc50) ((rl60) wl60Var3).g(), (rb50) ((rl60) wl60Var2).g(), ((iu40) wl60Var).a(), ((su40) wl60Var7).a(), (wb50) ((rl60) wl60Var6).g(), (oc50) ((rl60) wl60Var5).g(), new to40(), new to40(), ((pu40) wl60Var4).g());
            default:
                return new cp50((String) ((tl60) wl60Var7).a, (ap50) rl60Var.g(), (Context) ((tl60) wl60Var6).a, (vo50) ((rl60) wl60Var5).g(), (aq50) ((rl60) wl60Var4).g(), ((su40) wl60Var3).a(), (x340) wl60Var2.g(), (pa50) wl60Var.g());
        }
    }

    public o650(q050 q050Var, rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3, rl60 rl60Var4, rl60 rl60Var5, rl60 rl60Var6, rl60 rl60Var7) {
        this.b = q050Var;
        this.c = rl60Var;
        this.d = rl60Var2;
        this.g = rl60Var3;
        this.e = rl60Var4;
        this.f = rl60Var5;
        this.h = rl60Var6;
        this.i = rl60Var7;
    }

    public o650(rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3, iu40 iu40Var, su40 su40Var, rl60 rl60Var4, rl60 rl60Var5, pu40 pu40Var) {
        this.d = rl60Var;
        this.b = rl60Var2;
        this.c = rl60Var3;
        this.e = iu40Var;
        this.f = su40Var;
        this.g = rl60Var4;
        this.h = rl60Var5;
        this.i = pu40Var;
    }

    public o650(rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3, rl60 rl60Var4, rl60 rl60Var5, lz40 lz40Var, lz40 lz40Var2, rl60 rl60Var6) {
        this.d = rl60Var;
        this.e = rl60Var2;
        this.b = rl60Var3;
        this.f = rl60Var4;
        this.c = rl60Var5;
        this.g = lz40Var;
        this.h = lz40Var2;
        this.i = rl60Var6;
    }

    public o650(tl60 tl60Var, rl60 rl60Var, tl60 tl60Var2, rl60 rl60Var2, rl60 rl60Var3, su40 su40Var, rl60 rl60Var4, rl60 rl60Var5) {
        this.f = tl60Var;
        this.d = rl60Var;
        this.g = tl60Var2;
        this.h = rl60Var2;
        this.i = rl60Var3;
        this.b = su40Var;
        this.c = rl60Var4;
        this.e = rl60Var5;
    }
}
