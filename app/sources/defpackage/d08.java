package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.navigator.listdetails.ListDetailsFragment;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class d08 implements p61 {
    public final sx5 b;
    public final ListDetailsFragment c;
    public final pk5 d;
    public final p28 e;
    public final y08 f;
    public final rx7 g;
    public final rx7 h;
    public final rx7 i;
    public final rx7 j;
    public final rx7 k;
    public final rx7 l;
    public final dor m;
    public final dor n;
    public final rx7 o;
    public final dor p;
    public final dor q;
    public final rx7 r;
    public final rx7 s;
    public final dor t;
    public final dor u;
    public final dor v;

    public d08(p28 p28Var, y08 y08Var, sx5 sx5Var, pk5 pk5Var, ListDetailsFragment listDetailsFragment) {
        this.e = p28Var;
        this.f = y08Var;
        this.b = sx5Var;
        this.c = listDetailsFragment;
        this.d = pk5Var;
        this.g = new rx7(p28Var, this, 1, (byte) 29);
        this.h = new rx7(p28Var, this, 2, (byte) 29);
        this.i = new rx7(p28Var, this, 4, (byte) 29);
        this.j = new rx7(p28Var, this, 3, (byte) 29);
        this.k = new rx7(p28Var, this, 5, (byte) 29);
        this.l = new rx7(p28Var, this, 6, (byte) 29);
        this.m = gdw.a(new rx7(p28Var, this, 7, (byte) 29));
        this.n = gdw.a(new rx7(p28Var, this, 8, (byte) 29));
        this.o = new rx7(p28Var, this, 0, (byte) 29);
        this.p = il9.b(new rx7(p28Var, this, 10, (byte) 29));
        this.q = gdw.a(new rx7(p28Var, this, 11, (byte) 29));
        this.r = new rx7(p28Var, this, 12, (byte) 29);
        this.s = new rx7(p28Var, this, 13, (byte) 29);
        this.t = il9.b(new rx7(p28Var, this, 9, (byte) 29));
        this.u = gdw.a(new rx7(p28Var, this, 14, (byte) 29));
        this.v = gdw.a(new rx7(p28Var, this, 15, (byte) 29));
    }

    public final cu a() {
        p28 p28Var = this.e;
        return gzs.a(this.d, (hm2) p28Var.k3.get(), (mk1) this.f.d3.get(), (u8h) p28Var.p4.get());
    }

    public final iu b() {
        mk1 mk1Var = (mk1) this.f.d3.get();
        cu cuVarA = a();
        p28 p28Var = this.e;
        return gzs.b(this.d, mk1Var, cuVarA, new w9t(p28Var.f2(), p28Var.g2(), new swf((ti00) p28Var.r5.get())), f(), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
    }

    public final k3l c() {
        iee ieeVarG = this.f.g();
        p28 p28Var = this.e;
        return new k3l(ieeVarG, (wde) p28Var.Wa.get(), p28Var.z(), (ao6) p28Var.ha.get(), (hz0) p28Var.T2.get(), (tfj) p28Var.D2.get());
    }

    public final lng d() {
        p28 p28Var = this.e;
        return new lng(new z340((cgn) p28Var.kb.get()), (v1k) p28Var.s5.get());
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003b  */
    public final qzi e() {
        qzi qziVar;
        String string;
        u8h u8hVar = (u8h) this.e.p4.get();
        u8hVar.getClass();
        Bundle arguments = this.c.getArguments();
        if (arguments == null || (string = arguments.getString("arg:config")) == null) {
            qziVar = gzi.INSTANCE;
        } else {
            try {
                qziVar = (qzi) u8hVar.b(qzi.Companion.serializer(), string);
            } catch (Exception e) {
                y.b("ListDetailsFragment", "Failed to decode LoadConfig: ".concat(string), e);
                qziVar = null;
            }
            if (qziVar == null) {
                qziVar = gzi.INSTANCE;
            }
        }
        cn3.D(qziVar);
        return qziVar;
    }

    public final w120 f() {
        p28 p28Var = this.e;
        return gzs.h(this.d, (o220) p28Var.da.get(), (p120) p28Var.h3.get());
    }

    public final el20 g() {
        pl1 pl1VarA = xfg.a(20);
        y08 y08Var = this.f;
        pl1VarA.g(g5q.class, y08Var.F);
        pl1VarA.g(ihs.class, y08Var.I);
        pl1VarA.g(iet.class, y08Var.J);
        pl1VarA.g(mgt.class, y08Var.K);
        pl1VarA.g(art.class, y08Var.L);
        pl1VarA.g(net.class, y08Var.N);
        pl1VarA.g(xcp.class, y08Var.O);
        pl1VarA.g(b9y.class, y08Var.U);
        pl1VarA.g(gyi.class, y08Var.Y);
        pl1VarA.g(g0k.class, y08Var.i1);
        pl1VarA.g(f7k.class, y08Var.B1);
        pl1VarA.g(zum.class, y08Var.C1);
        pl1VarA.g(lg4.class, y08Var.X1);
        pl1VarA.g(s7f.class, y08Var.a2);
        pl1VarA.g(gxj.class, y08Var.f2);
        pl1VarA.g(aum.class, y08Var.J2);
        pl1VarA.g(blv.class, y08Var.L2);
        pl1VarA.g(vjv.class, y08Var.M2);
        pl1VarA.g(nz5.class, y08Var.N2);
        pl1VarA.g(wfi.class, this.o);
        return new el20(pl1VarA.d(true));
    }

    @Override // defpackage.p61
    public final void t(Object obj) {
        ListDetailsFragment listDetailsFragment = (ListDetailsFragment) obj;
        y08 y08Var = this.f;
        listDetailsFragment.b = y08Var.e();
        p28 p28Var = this.e;
        listDetailsFragment.f = g();
        jpi jpiVar = (jpi) p28Var.a6.get();
        hm2 hm2Var = (hm2) p28Var.U2.get();
        jpiVar.getClass();
        hm2Var.getClass();
        listDetailsFragment.g = new a4y(jpiVar, hm2Var);
        listDetailsFragment.h = (xyb) p28Var.ea.get();
        hm2 hm2Var2 = (hm2) p28Var.k3.get();
        zyj zyjVar = (zyj) y08Var.v2.get();
        el20 el20VarG = g();
        prj prjVar = (prj) this.t.get();
        jiu jiuVar = (jiu) this.r.get();
        da2 da2Var = (da2) this.s.get();
        har harVar = (har) this.u.get();
        r7s r7sVar = (r7s) p28Var.d7.get();
        prjVar.getClass();
        harVar.getClass();
        r7sVar.getClass();
        ListDetailsFragment listDetailsFragment2 = this.c;
        vl40 vl40Var = new vl40(listDetailsFragment2, el20VarG, da2Var, harVar, jiuVar, r7sVar, prjVar);
        eyv eyvVar = (eyv) this.v.get();
        mlw mlwVar = (mlw) p28Var.H5.get();
        zyjVar.getClass();
        eyvVar.getClass();
        mlwVar.getClass();
        jb6 jb6Var = new jb6(zyjVar.l);
        fa4 fa4Var = vlf.e;
        Resources resources = listDetailsFragment2.getResources();
        resources.getClass();
        Context contextRequireContext = listDetailsFragment2.requireContext();
        contextRequireContext.getClass();
        un8 un8Var = new un8(listDetailsFragment2, (byte) 29);
        long jP = hm2Var2.k.p();
        WeakReference weakReference = new WeakReference(fa4Var);
        Resources resources2 = listDetailsFragment2.getResources();
        resources2.getClass();
        listDetailsFragment.i = new xe6(resources, contextRequireContext, un8Var, jP, jb6Var, jb6Var, weakReference, vl40Var, new df6(resources2.getDimensionPixelOffset(R.dimen.space_16)), new a4n(), eyvVar, mlwVar);
        listDetailsFragment.j = (ene) p28Var.u4.get();
    }
}
