package defpackage;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class o550 implements sl60 {
    public final wl60 a;
    public final wl60 b;
    public final p550 c;
    public final p550 d;
    public final sf40 e;
    public final wl60 f;
    public final rl60 g;
    public final rl60 h;
    public final rl60 i;
    public final lz40 j;
    public final wl60 k;
    public final wl60 l;
    public final rl60 m;
    public final rl60 n;
    public final wl60 o;
    public final rl60 p;
    public final wl60 q;
    public final wl60 r;
    public final wl60 s;
    public final rl60 t;
    public final wl60 u;

    public o550(rl60 rl60Var, l550 l550Var, p550 p550Var, p550 p550Var2, sf40 sf40Var, rl60 rl60Var2, rl60 rl60Var3, rl60 rl60Var4, rl60 rl60Var5, lz40 lz40Var, su40 su40Var, q050 q050Var, rl60 rl60Var6, rl60 rl60Var7, rl60 rl60Var8, rl60 rl60Var9, rl60 rl60Var10, rl60 rl60Var11, rl60 rl60Var12, rl60 rl60Var13, rl60 rl60Var14) {
        this.a = rl60Var;
        this.b = l550Var;
        this.c = p550Var;
        this.d = p550Var2;
        this.e = sf40Var;
        this.f = rl60Var2;
        this.g = rl60Var3;
        this.h = rl60Var4;
        this.i = rl60Var5;
        this.j = lz40Var;
        this.k = su40Var;
        this.l = q050Var;
        this.m = rl60Var6;
        this.n = rl60Var7;
        this.o = rl60Var8;
        this.p = rl60Var9;
        this.q = rl60Var10;
        this.r = rl60Var11;
        this.s = rl60Var12;
        this.t = rl60Var13;
        this.u = rl60Var14;
    }

    @Override // defpackage.wl60
    public final Object g() {
        Context context = (Context) this.a.g();
        h650 h650Var = (h650) ((l550) this.b).a.c;
        av50.b(h650Var);
        JSONObject jSONObject = (JSONObject) this.c.b.c;
        av50.b(jSONObject);
        t850 t850Var = (t850) this.d.b.d;
        av50.b(t850Var);
        return new n550(context, h650Var, jSONObject, t850Var, this.e.a(), (x340) this.f.g(), (f150) this.g.g(), (w050) this.h.g(), (n450) this.i.g(), this.j.a(), ((su40) this.k).a(), ((q050) this.l).a(), (mx40) this.m.g(), (r650) this.n.g(), (vl8) this.o.g(), (j450) this.p.g(), (it50) this.q.g(), (hs50) this.r.g(), (cg50) this.s.g(), (l950) this.t.g(), (p650) this.u.g());
    }
}
