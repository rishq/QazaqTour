package defpackage;

import com.qazaqtour.invalid.localmunity.notifications.NotificationsInboxFragment;
import com.qazaqtour.qazaqtour.ui.contentlist.listmapview.ListMapViewComposeFragment;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import dagger.android.support.a;
import java.util.HashSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e18 implements p61 {
    public final /* synthetic */ byte b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;
    public final Object h;
    public final Object i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Object m;
    public final Object n;
    public final Object o;
    public final Object p;
    public Object q;

    public e18(p28 p28Var, qy7 qy7Var, nv5 nv5Var, NotificationsInboxFragment notificationsInboxFragment) {
        this.b = (byte) 0;
        this.c = p28Var;
        this.n = qy7Var;
        this.l = nv5Var;
        this.m = notificationsInboxFragment;
        byte b = 5;
        this.d = gdw.a(new e08(p28Var, this, 1, b));
        this.p = new e08(p28Var, this, 2, b);
        this.q = new e08(p28Var, this, 0, b);
        this.e = il9.b(new e08(p28Var, this, 4, b));
        this.f = il9.b(new e08(p28Var, this, b, b));
        this.g = il9.b(new e08(p28Var, this, 6, b));
        this.h = il9.b(new e08(p28Var, this, 7, b));
        this.i = il9.b(new e08(p28Var, this, 8, b));
        this.j = il9.b(new e08(p28Var, this, 9, b));
        this.k = il9.b(new e08(p28Var, this, 3, b));
        this.o = il9.b(new e08(p28Var, this, 10, b));
    }

    public cu a() {
        pk5 pk5Var = (pk5) this.m;
        p28 p28Var = (p28) this.c;
        return gzs.a(pk5Var, (hm2) p28Var.k3.get(), (mk1) ((z28) this.n).H1.get(), (u8h) p28Var.p4.get());
    }

    public iu b() {
        pk5 pk5Var = (pk5) this.m;
        z28 z28Var = (z28) this.n;
        mk1 mk1Var = (mk1) z28Var.H1.get();
        cu cuVarA = a();
        p28 p28Var = (p28) this.c;
        return gzs.b(pk5Var, mk1Var, cuVarA, new w9t(p28Var.f2(), p28Var.g2(), z28Var.h()), d(), (to6) p28Var.L2.get(), (baw) p28Var.S8.get());
    }

    public sb60 c() {
        p28 p28Var = (p28) this.c;
        dc8 dc8Var = (dc8) p28Var.D4.get();
        lc8 lc8VarD = p28Var.D();
        ofy ofyVar = (ofy) p28Var.c3.get();
        rgk rgkVar = (rgk) p28Var.o5.get();
        rgkVar.getClass();
        return new sb60(dc8Var, lc8VarD, ofyVar, rgkVar, (ya30) p28Var.Z4.get(), (es00) p28Var.N7.get());
    }

    public w120 d() {
        pk5 pk5Var = (pk5) this.m;
        p28 p28Var = (p28) this.c;
        return gzs.h(pk5Var, (o220) p28Var.da.get(), (p120) p28Var.h3.get());
    }

    public el20 e() {
        pl1 pl1VarA = xfg.a(11);
        z28 z28Var = (z28) this.n;
        pl1VarA.g(g5q.class, z28Var.C);
        pl1VarA.g(ihs.class, z28Var.F);
        pl1VarA.g(iet.class, z28Var.G);
        pl1VarA.g(mgt.class, z28Var.H);
        pl1VarA.g(art.class, z28Var.I);
        pl1VarA.g(net.class, z28Var.K);
        pl1VarA.g(xcp.class, z28Var.L);
        pl1VarA.g(b9y.class, z28Var.R);
        pl1VarA.g(gw4.class, z28Var.T);
        pl1VarA.g(b020.class, z28Var.Z);
        pl1VarA.g(g0k.class, (k28) this.o);
        return new el20(pl1VarA.d(true));
    }

    public void f(a150 a150Var, Executor executor) {
        ((HashSet) this.h).add(new i450(a150Var, executor));
    }

    public void g(k250 k250Var, Executor executor) {
        ((HashSet) this.m).add(new i450(k250Var, executor));
    }

    public void h(dn1 dn1Var, Executor executor) {
        ((HashSet) this.j).add(new i450(dn1Var, executor));
    }

    public void i(o450 o450Var, Executor executor) {
        ((HashSet) this.n).add(new i450(o450Var, executor));
    }

    @Override // defpackage.p61
    public void t(Object obj) {
        byte b = this.b;
        Object obj2 = this.k;
        Object obj3 = this.c;
        Object obj4 = this.n;
        switch (b) {
            case 0:
                NotificationsInboxFragment notificationsInboxFragment = (NotificationsInboxFragment) obj;
                qy7 qy7Var = (qy7) obj4;
                notificationsInboxFragment.b = qy7Var.b();
                p28 p28Var = (p28) obj3;
                pl1 pl1VarA = xfg.a(12);
                pl1VarA.g(g5q.class, qy7Var.L);
                pl1VarA.g(ihs.class, qy7Var.O);
                pl1VarA.g(iet.class, qy7Var.P);
                pl1VarA.g(mgt.class, qy7Var.Q);
                pl1VarA.g(art.class, qy7Var.R);
                pl1VarA.g(net.class, qy7Var.T);
                pl1VarA.g(xcp.class, qy7Var.U);
                pl1VarA.g(b9y.class, qy7Var.i1);
                pl1VarA.g(dms.class, qy7Var.z1);
                pl1VarA.g(c55.class, qy7Var.A1);
                pl1VarA.g(p5j.class, qy7Var.F1);
                pl1VarA.g(hdn.class, (e08) this.q);
                notificationsInboxFragment.f = new el20(pl1VarA.d(true));
                notificationsInboxFragment.g = (tcn) ((dor) obj2).get();
                notificationsInboxFragment.h = (y7n) ((dor) this.o).get();
                io6 io6Var = (io6) p28Var.l3.get();
                FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
                firebaseCrashlytics.getClass();
                notificationsInboxFragment.i = new l75(io6Var, firebaseCrashlytics, (byte) 1);
                break;
            default:
                ListMapViewComposeFragment listMapViewComposeFragment = (ListMapViewComposeFragment) obj;
                a.a(listMapViewComposeFragment, ((z28) obj4).d());
                listMapViewComposeFragment.viewModelFactory = e();
                p28 p28Var2 = (p28) obj3;
                listMapViewComposeFragment.telemetry = (ofy) p28Var2.c3.get();
                listMapViewComposeFragment.b = new i60(new kho((nx7) ((dor) this.e).get(), (ox7) ((dor) this.f).get(), (px7) ((dor) this.g).get(), (k28) this.p, p28Var2.e(), p28Var2.q1(), (ofy) p28Var2.c3.get(), (gmf) p28Var2.s9.get()), (xak) p28Var2.la.get(), (aqu) ((dor) obj2).get(), e(), il9.a(p28Var2.S8), (jiu) ((k28) this.q).get(), (r7s) p28Var2.d7.get(), (g4y) p28Var2.I3.get(), (xyb) p28Var2.ea.get(), (io6) p28Var2.x8.get(), (ofy) p28Var2.c3.get());
                listMapViewComposeFragment.c = il9.a(p28Var2.qa);
                break;
        }
    }

    public e18() {
        this.b = (byte) 2;
        this.l = new HashSet();
        this.m = new HashSet();
        this.c = new HashSet();
        this.n = new HashSet();
        this.d = new HashSet();
        this.e = new HashSet();
        this.f = new HashSet();
        this.g = new HashSet();
        this.h = new HashSet();
        this.i = new HashSet();
        this.j = new HashSet();
        this.k = new HashSet();
        this.o = new HashSet();
        this.p = new HashSet();
    }

    public e18(p28 p28Var, z28 z28Var, vo5 vo5Var, pk5 pk5Var) {
        this.b = (byte) 1;
        this.c = p28Var;
        this.n = z28Var;
        this.l = vo5Var;
        this.m = pk5Var;
        byte b = 29;
        this.d = gdw.a(new k28(p28Var, this, 1, b));
        this.o = new k28(p28Var, this, 0, b);
        this.e = gdw.a(new k28(p28Var, this, 2, b));
        this.f = gdw.a(new k28(p28Var, this, 3, b));
        this.g = gdw.a(new k28(p28Var, this, 4, b));
        this.p = new k28(p28Var, this, 5, b);
        this.q = new k28(p28Var, this, 8, b);
        this.h = gdw.a(new k28(p28Var, this, 7, b));
        this.i = il9.b(new k28(p28Var, this, 10, b));
        this.j = gdw.a(new k28(p28Var, this, 9, b));
        this.k = gdw.a(new k28(p28Var, this, 6, b));
    }
}
