package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uw00 extends bl20 implements iu00, qt00 {
    public final aq4 A;
    public pw00 B;
    public final spu c;
    public final by00 d;
    public final hys e;
    public final euw f;
    public final yuf g;
    public final unm h;
    public final zv00 i;
    public final x46 j;
    public final k77 k;
    public final mxt l;
    public final dl m;
    public final g830 n;
    public final s9 o;
    public final ofy p;
    public final euw q;
    public final e6x r;
    public final g1s s;
    public final sm3 t;
    public final eh4 u;
    public final g1s v;
    public y1x w;
    public y1x x;
    public pz00 y;
    public final aq4 z;

    public uw00(spu spuVar, by00 by00Var, hys hysVar, euw euwVar, yuf yufVar, unm unmVar, zv00 zv00Var, x46 x46Var, k77 k77Var, mxt mxtVar, dl dlVar, g830 g830Var, s9 s9Var, ofy ofyVar, y28 y28Var) {
        Object fctVar;
        ft00 ft00Var;
        by00Var.getClass();
        g830Var.getClass();
        s9Var.getClass();
        ofyVar.getClass();
        y28Var.getClass();
        this.c = spuVar;
        this.d = by00Var;
        this.e = hysVar;
        this.f = euwVar;
        this.g = yufVar;
        this.h = unmVar;
        this.i = zv00Var;
        this.j = x46Var;
        this.k = k77Var;
        this.l = mxtVar;
        this.m = dlVar;
        this.n = g830Var;
        this.o = s9Var;
        this.p = ofyVar;
        String str = (String) spuVar.b.h("TripAssistantAnalyticsContextKey");
        Continuation continuation = null;
        if (str != null) {
            try {
                ect ectVar = gct.c;
                t8h t8hVar = u8h.d;
                fctVar = (ft00) t8hVar.b(jq6.i0(t8hVar.b, tos.b(ft00.class)), str);
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            Throwable thB = gct.b(fctVar);
            if (thB != null) {
                tfj.k(this.p.a(), "TripAssistantViewModel", "Could not decode the Trip Assistant analytics context", thB, null, null, 24);
            }
            ft00Var = (ft00) (fctVar instanceof fct ? null : fctVar);
        } else {
            ft00Var = null;
        }
        this.q = new euw(ft00Var, (hz0) y28Var.a.b.T2.get());
        e6x e6xVarO = al6.O(rv00.a);
        this.r = e6xVarO;
        this.s = oo3.s(e6xVarO);
        sm3 sm3VarI = ut3.I(-2, null, null, 6);
        this.t = sm3VarI;
        this.u = j740.S(sm3VarI);
        g830 g830Var2 = this.n;
        yfe yfeVar = yfe.b;
        g830Var2.getClass();
        this.v = oo3.U(((zif) g830Var2.a).a(yfeVar), a930.G(this), new t4x(5000L, Long.MAX_VALUE), Boolean.FALSE);
        spu spuVar2 = this.c;
        spuVar2.getClass();
        String str2 = (String) spuVar2.b.h("extra_task_id");
        this.z = new aq4();
        this.A = new aq4();
        this.B = str2 == null ? pw00.AwaitingView : pw00.SkipPassThrough;
        zv00 zv00Var2 = this.i;
        mr4 mr4VarG = a930.G(this);
        zv00Var2.getClass();
        byte b = 2;
        byte b2 = 1;
        if (!zv00Var2.f) {
            zv00Var2.f = true;
            byte b3 = 4;
            uq50.O(new ced(j740.v(new xdd(new cgu(new qs00(zv00Var2, continuation, b3)), new jnz(zv00Var2, continuation, b3), (byte) 1)), new h7x((Object) zv00Var2, continuation, (byte) 27), (byte) 2), mr4VarG);
        }
        x46 x46Var2 = this.j;
        mr4 mr4VarG2 = a930.G(this);
        x46Var2.getClass();
        byte b4 = 3;
        if (!x46Var2.b) {
            x46Var2.b = true;
            uq50.O(new ced(j740.v(new xdd(new cgu(new qs00(x46Var2, continuation, b)), new jnz(x46Var2, continuation, b4), (byte) 1)), new h7x((Object) x46Var2, continuation, (byte) 26), (byte) 2), mr4VarG2);
        }
        mxt mxtVar2 = this.l;
        mr4 mr4VarG3 = a930.G(this);
        mxtVar2.getClass();
        ln1.f0(mr4VarG3, null, null, new qs00(mxtVar2, continuation, b2), 3);
        dl dlVar2 = this.m;
        mr4 mr4VarG4 = a930.G(this);
        dlVar2.getClass();
        ln1.f0(mr4VarG4, null, null, new qs00(dlVar2, continuation, b4), 3);
        if (str2 == null) {
            return;
        }
        B6(str2, null, null, new sw00(this, str2, continuation, b2));
    }

    public final void B6(String str, Boolean bool, qu00 qu00Var, Function1 function1) {
        y1x y1xVar = this.w;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        e6x e6xVar = this.r;
        e6xVar.getClass();
        e6xVar.m(null, rv00.a);
        this.m.w(null);
        this.w = ln1.f0(a930.G(this), null, null, new x61(this, function1, str, bool, qu00Var, (Continuation) null), 3);
    }

    @Override // defpackage.iu00
    public final void E1(tfg tfgVar) {
        Object value;
        pu00 pu00Var;
        yt00 yt00Var;
        hys hysVar = this.e;
        hysVar.getClass();
        e6x e6xVar = (e6x) hysVar.d;
        do {
            value = e6xVar.getValue();
            pu00Var = (pu00) value;
            pu00Var.getClass();
            yt00Var = pu00Var.h;
            if (yt00Var instanceof wt00) {
                yt00Var = null;
            }
        } while (!e6xVar.k(value, pu00.a(pu00.a(pu00Var, null, null, null, tfgVar, null, null, null, null, 247), null, null, null, null, null, null, null, yt00Var, ModuleDescriptor.MODULE_VERSION)));
    }

    @Override // defpackage.iu00
    public final void M3(String str) {
        Object value;
        pu00 pu00Var;
        yt00 yt00Var;
        hys hysVar = this.e;
        hysVar.getClass();
        e6x e6xVar = (e6x) hysVar.d;
        do {
            value = e6xVar.getValue();
            pu00Var = (pu00) value;
            pu00Var.getClass();
            yt00Var = pu00Var.h;
            if (yt00Var instanceof wt00) {
                yt00Var = null;
            }
        } while (!e6xVar.k(value, pu00.a(pu00.a(pu00Var, null, null, null, null, str, null, null, null, 239), null, null, null, null, null, null, null, yt00Var, ModuleDescriptor.MODULE_VERSION)));
    }

    @Override // defpackage.iu00
    public final void P1(dw00 dw00Var) {
        dw00 dw00Var2;
        dw00Var.getClass();
        hys hysVar = this.e;
        hysVar.getClass();
        e6x e6xVar = (e6x) hysVar.d;
        while (true) {
            Object value = e6xVar.getValue();
            pu00 pu00Var = (pu00) value;
            pu00Var.getClass();
            dw00Var2 = dw00Var;
            if (e6xVar.k(value, pu00.a(pu00Var, null, null, null, null, null, dw00Var2, null, null, 223))) {
                break;
            } else {
                dw00Var = dw00Var2;
            }
        }
        int i = qw00.b[dw00Var2.ordinal()];
        euw euwVar = this.q;
        if (i == 1) {
            ((hz0) euwVar.c).b(new ix00((ae0) euwVar.d, (Long) euwVar.e, (Long) euwVar.f));
            return;
        }
        if (i == 2) {
            ((hz0) euwVar.c).b(new sz00((ae0) euwVar.d, (Long) euwVar.e, (Long) euwVar.f));
        } else {
            if (i == 3 || i == 4) {
                return;
            }
            k530.a();
        }
    }

    @Override // defpackage.iu00
    public final void R5() {
        this.A.a(new h0x(this, (byte) 25));
    }

    @Override // defpackage.qt00
    public final void Z2(String str) {
        Boolean boolValueOf;
        e6x e6xVar = this.k.a;
        Object value = e6xVar.getValue();
        ut00 ut00Var = value instanceof ut00 ? (ut00) value : null;
        if (ut00Var != null) {
            boolean z = ut00Var.a;
            e6xVar.m(null, st00.a);
            boolValueOf = Boolean.valueOf(z);
        } else {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            pz00 pz00Var = this.y;
            Integer numValueOf = pz00Var != null ? Integer.valueOf(pz00Var.e.size()) : null;
            pz00 pz00Var2 = this.y;
            String str2 = pz00Var2 != null ? pz00Var2.a : null;
            euw euwVar = this.q;
            euwVar.getClass();
            ((hz0) euwVar.c).b(new jx00(numValueOf != null ? Long.valueOf(numValueOf.intValue()) : null, (ae0) euwVar.d, str, zBooleanValue, (Long) euwVar.e, (Long) euwVar.f, str2));
        }
    }

    @Override // defpackage.iu00
    public final void d(String str) {
        hys hysVar = this.e;
        hysVar.getClass();
        e6x e6xVar = (e6x) hysVar.d;
        while (true) {
            Object value = e6xVar.getValue();
            pu00 pu00Var = (pu00) value;
            pu00Var.getClass();
            yt00 yt00Var = pu00Var.h;
            if (yt00Var instanceof wt00) {
                yt00Var = null;
            }
            yt00 yt00Var2 = yt00Var;
            String str2 = str;
            if (e6xVar.k(value, pu00.a(pu00.a(pu00Var, str2, null, null, null, null, null, null, null, 254), null, null, null, null, null, null, null, yt00Var2, ModuleDescriptor.MODULE_VERSION))) {
                return;
            } else {
                str = str2;
            }
        }
    }

    @Override // defpackage.iu00
    public final void d1(guy guyVar) {
        hys hysVar = this.e;
        hysVar.getClass();
        e6x e6xVar = (e6x) hysVar.d;
        while (true) {
            Object value = e6xVar.getValue();
            pu00 pu00Var = (pu00) value;
            pu00Var.getClass();
            yt00 yt00Var = pu00Var.h;
            if (yt00Var instanceof wt00) {
                yt00Var = null;
            }
            guy guyVar2 = guyVar;
            if (e6xVar.k(value, pu00.a(pu00.a(pu00Var, null, guyVar2, null, null, null, null, null, null, 253), null, null, null, null, null, null, null, yt00Var, ModuleDescriptor.MODULE_VERSION))) {
                return;
            } else {
                guyVar = guyVar2;
            }
        }
    }

    @Override // defpackage.qt00
    public final void e1() {
        this.k.a.m(null, tt00.a);
    }

    @Override // defpackage.iu00
    public final void k0() {
        Object value;
        pu00 pu00VarA;
        e6x e6xVar = (e6x) this.e.d;
        do {
            value = e6xVar.getValue();
            pu00VarA = (pu00) value;
            pu00VarA.getClass();
            dw00 next = pu00VarA.f.next();
            if (next != null) {
                pu00VarA = pu00.a(pu00VarA, null, null, null, null, null, next, null, null, 223);
            }
        } while (!e6xVar.k(value, pu00VarA));
    }

    @Override // defpackage.qt00
    public final void m3(boolean z) {
        this.k.a.m(null, new ut00(z));
    }

    @Override // defpackage.iu00
    public final void r3() {
        hys hysVar = this.e;
        e6x e6xVar = (e6x) hysVar.d;
        pu00 pu00VarA = pu00.a(pu00.i, null, null, null, null, null, null, (String) hysVar.c, null, 191);
        e6xVar.getClass();
        e6xVar.m(null, pu00VarA);
    }

    @Override // defpackage.iu00
    public final void s(tfg tfgVar) {
        Object value;
        pu00 pu00Var;
        yt00 yt00Var;
        hys hysVar = this.e;
        hysVar.getClass();
        e6x e6xVar = (e6x) hysVar.d;
        do {
            value = e6xVar.getValue();
            pu00Var = (pu00) value;
            pu00Var.getClass();
            yt00Var = pu00Var.h;
            if (yt00Var instanceof wt00) {
                yt00Var = null;
            }
        } while (!e6xVar.k(value, pu00.a(pu00.a(pu00Var, null, null, tfgVar, null, null, null, null, null, 251), null, null, null, null, null, null, null, yt00Var, ModuleDescriptor.MODULE_VERSION)));
    }

    @Override // defpackage.qt00
    public final void u2() {
        this.k.a.m(null, rt00.a);
    }

    @Override // defpackage.qt00
    public final void v1() {
        this.k.a.m(null, tt00.a);
    }

    @Override // defpackage.iu00
    public final void x0() {
        this.e.d();
    }
}
