package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class dy40 implements sl60 {
    public final /* synthetic */ byte a = 0;
    public final rl60 b;
    public final wl60 c;
    public final wl60 d;
    public final wl60 e;
    public final wl60 f;
    public final wl60 g;
    public final wl60 h;
    public final wl60 i;
    public final wl60 j;
    public final wl60 k;

    public dy40(ae40 ae40Var, rl60 rl60Var, gy40 gy40Var, gy40 gy40Var2, gy40 gy40Var3, gy40 gy40Var4, l550 l550Var, rl60 rl60Var2, bn50 bn50Var, rl60 rl60Var3) {
        this.f = ae40Var;
        this.c = rl60Var;
        this.g = gy40Var;
        this.h = gy40Var2;
        this.i = gy40Var3;
        this.j = gy40Var4;
        this.d = l550Var;
        this.b = rl60Var2;
        this.k = bn50Var;
        this.e = rl60Var3;
    }

    public cy40 a() {
        dl dlVarA = ((ae40) this.f).a();
        Context context = (Context) this.c.g();
        gp50 gp50Var = (gp50) ((gy40) this.g).b.e;
        av50.b(gp50Var);
        View view = (View) ((gy40) this.h).b.d;
        av50.b(view);
        gt40 gt40Var = (gt40) ((gy40) this.i).b.f;
        bz40 bz40Var = (bz40) ((gy40) this.j).b.c;
        h650 h650Var = (h650) ((l550) this.d).a.c;
        av50.b(h650Var);
        return new cy40(dlVarA, context, gp50Var, view, gt40Var, bz40Var, h650Var, (p450) this.b.g(), rl60.a((bn50) this.k), (Executor) this.e.g());
    }

    public zh50 b() {
        return new zh50((av40) this.c.g(), ((o050) this.f).b.n(), ((yi50) this.d).b, ((w350) this.e).b, (i550) ((sf40) this.g).b, (c250) ((zy40) this.h).a.c, (ViewGroup) ((gfz) ((sf40) this.i).b).c, (u250) this.b.g(), (ci50) ((rl60) this.j).g(), (rg50) ((rl60) this.k).g());
    }

    @Override // defpackage.wl60
    public final Object g() {
        byte b = this.a;
        wl60 wl60Var = this.k;
        wl60 wl60Var2 = this.j;
        wl60 wl60Var3 = this.i;
        wl60 wl60Var4 = this.e;
        wl60 wl60Var5 = this.h;
        wl60 wl60Var6 = this.d;
        wl60 wl60Var7 = this.g;
        wl60 wl60Var8 = this.c;
        wl60 wl60Var9 = this.f;
        rl60 rl60Var = this.b;
        switch (b) {
            case 0:
                return a();
            case 1:
                return new e750((bj40) ((f750) wl60Var9).b.d, (cj40) ((f750) wl60Var7).b.c, (ej40) ((f750) wl60Var5).b.b, (f150) rl60Var.g(), (w050) ((rl60) wl60Var3).g(), (n450) ((rl60) wl60Var2).g(), (Context) wl60Var8.g(), ((lz40) wl60Var).a(), ((su40) wl60Var6).a(), ((q050) wl60Var4).a());
            case 2:
                return new v850((w050) rl60Var.g(), (n150) ((rl60) wl60Var9).g(), (t150) wl60Var8.g(), (y150) ((rl60) wl60Var7).g(), (t250) wl60Var6.g(), (n450) ((rl60) wl60Var5).g(), (pa50) wl60Var4.g(), (it50) wl60Var3.g(), (cf50) wl60Var2.g(), (yw40) ((rl60) wl60Var).g());
            default:
                return b();
        }
    }

    public dy40(f750 f750Var, f750 f750Var2, f750 f750Var3, rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3, rl60 rl60Var4, lz40 lz40Var, su40 su40Var, q050 q050Var) {
        this.f = f750Var;
        this.g = f750Var2;
        this.h = f750Var3;
        this.b = rl60Var;
        this.i = rl60Var2;
        this.j = rl60Var3;
        this.c = rl60Var4;
        this.k = lz40Var;
        this.d = su40Var;
        this.e = q050Var;
    }

    public dy40(rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3, rl60 rl60Var4, rl60 rl60Var5, rl60 rl60Var6, rl60 rl60Var7, rl60 rl60Var8, rl60 rl60Var9, rl60 rl60Var10) {
        this.b = rl60Var;
        this.f = rl60Var2;
        this.c = rl60Var3;
        this.g = rl60Var4;
        this.d = rl60Var5;
        this.h = rl60Var6;
        this.e = rl60Var7;
        this.i = rl60Var8;
        this.j = rl60Var9;
        this.k = rl60Var10;
    }

    public dy40(tl60 tl60Var, o050 o050Var, yi50 yi50Var, w350 w350Var, sf40 sf40Var, zy40 zy40Var, sf40 sf40Var2, rl60 rl60Var, rl60 rl60Var2, rl60 rl60Var3) {
        this.c = tl60Var;
        this.f = o050Var;
        this.d = yi50Var;
        this.e = w350Var;
        this.g = sf40Var;
        this.h = zy40Var;
        this.i = sf40Var2;
        this.b = rl60Var;
        this.j = rl60Var2;
        this.k = rl60Var3;
    }
}
