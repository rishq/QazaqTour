package defpackage;

import com.alltrails.growth.plus.upsell.ui.modular.ModularUpsellFragment;
import dagger.android.support.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class p08 implements p61 {
    public final dor A;
    public final dor B;
    public final dor C;
    public final dor D;
    public final dor E;
    public final dor F;
    public final e08 G;
    public final e08 H;
    public final dor I;
    public final dor J;
    public final dor K;
    public final dor L;
    public final dor M;
    public final dor N;
    public final dor O;
    public final dor P;
    public final dor Q;
    public final dor R;
    public final dor S;
    public final dor T;
    public final e08 U;
    public final dor V;
    public final dor W;
    public final dor X;
    public final dor Y;
    public final p28 b;
    public final dor c;
    public final dor d;
    public final dor e;
    public final dor f;
    public final dor g;
    public final dor h;
    public final dor i;
    public final dor j;
    public final e08 k;
    public final dor l;
    public final dor m;
    public final e08 n;
    public final e08 o;
    public final e08 p;
    public final e08 q;
    public final dor r;
    public final e08 s;
    public final e08 t;
    public final dor u;
    public final dor v;
    public final dor w;
    public final dor x;
    public final dor y;
    public final e08 z;

    public p08(p28 p28Var) {
        this.b = p28Var;
        this.c = sh5.l(p28Var, this, 1);
        this.d = sh5.l(p28Var, this, 2);
        this.e = sh5.l(p28Var, this, 3);
        this.f = sh5.l(p28Var, this, 4);
        this.g = sh5.l(p28Var, this, 5);
        this.h = sh5.l(p28Var, this, 6);
        this.i = sh5.l(p28Var, this, 7);
        this.j = sh5.l(p28Var, this, 8);
        byte b = 3;
        this.k = new e08(p28Var, this, 0, b);
        this.l = sh5.l(p28Var, this, 10);
        this.m = sh5.l(p28Var, this, 11);
        this.n = new e08(p28Var, this, 9, b);
        this.o = new e08(p28Var, this, 12, b);
        this.p = new e08(p28Var, this, 13, b);
        this.q = new e08(p28Var, this, 14, b);
        this.r = sh5.l(p28Var, this, 16);
        this.s = new e08(p28Var, this, 15, b);
        this.t = new e08(p28Var, this, 17, b);
        this.u = gdw.a(new e08(p28Var, this, 19, b));
        this.v = gdw.a(new e08(p28Var, this, 20, b));
        this.w = gdw.a(new e08(p28Var, this, 21, b));
        this.x = gdw.a(new e08(p28Var, this, 22, b));
        this.y = gdw.a(new e08(p28Var, this, 23, b));
        this.z = new e08(p28Var, this, 18, b);
        this.A = sh5.l(p28Var, this, 27);
        this.B = gdw.a(new e08(p28Var, this, 28, b));
        this.C = gdw.a(new e08(p28Var, this, 26, b));
        this.D = sh5.l(p28Var, this, 31);
        this.E = sh5.l(p28Var, this, 32);
        this.F = sh5.l(p28Var, this, 30);
        this.G = new e08(p28Var, this, 29, b);
        this.H = new e08(p28Var, this, 33, b);
        this.I = sh5.l(p28Var, this, 34);
        this.J = sh5.l(p28Var, this, 36);
        this.K = sh5.l(p28Var, this, 35);
        this.L = sh5.l(p28Var, this, 37);
        this.M = sh5.l(p28Var, this, 39);
        this.N = sh5.l(p28Var, this, 38);
        this.O = sh5.l(p28Var, this, 25);
        this.P = gdw.a(new e08(p28Var, this, 40, b));
        this.Q = sh5.l(p28Var, this, 43);
        this.R = sh5.l(p28Var, this, 42);
        this.S = gdw.a(new e08(p28Var, this, 41, b));
        this.T = gdw.a(new e08(p28Var, this, 44, b));
        this.U = new e08(p28Var, this, 46, b);
        this.V = sh5.l(p28Var, this, 45);
        this.W = sh5.l(p28Var, this, 47);
        this.X = sh5.l(p28Var, this, 48);
        this.Y = sh5.l(p28Var, this, 24);
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        ModularUpsellFragment modularUpsellFragment = (ModularUpsellFragment) obj;
        p28 p28Var = this.b;
        a.a(modularUpsellFragment, p28Var.N());
        pl1 pl1VarA = xfg.a(8);
        pl1VarA.g(g5q.class, this.k);
        pl1VarA.g(ihs.class, this.n);
        pl1VarA.g(iet.class, this.o);
        pl1VarA.g(mgt.class, this.p);
        pl1VarA.g(art.class, this.q);
        pl1VarA.g(net.class, this.s);
        pl1VarA.g(xcp.class, this.t);
        pl1VarA.g(b9y.class, this.z);
        byte b = 1;
        modularUpsellFragment.viewModelFactory = new el20(pl1VarA.d(true));
        modularUpsellFragment.telemetry = (ofy) p28Var.c3.get();
        modularUpsellFragment.b = (h08) this.Y.get();
        modularUpsellFragment.d = new xpu(b);
        modularUpsellFragment.e = new ypu(b);
    }
}
