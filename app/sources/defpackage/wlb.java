package defpackage;

import com.qazaqtour.model.MapIdentifier;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wlb implements a4e {
    public final /* synthetic */ tfg b;
    public final /* synthetic */ tfg c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ deb e;
    public final /* synthetic */ Function0 f;
    public final /* synthetic */ Function0 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ Function1 i;
    public final /* synthetic */ ygz j;
    public final /* synthetic */ Function1 k;
    public final /* synthetic */ Function1 l;
    public final /* synthetic */ Function0 m;
    public final /* synthetic */ Function0 n;
    public final /* synthetic */ Function1 o;
    public final /* synthetic */ osy p;
    public final /* synthetic */ lse q;
    public final /* synthetic */ Function2 r;
    public final /* synthetic */ Function2 s;

    public wlb(tfg tfgVar, tfg tfgVar2, Function1 function1, deb debVar, Function0 function0, Function0 function2, boolean z, Function1 function3, ygz ygzVar, Function1 function4, Function1 function5, Function0 function6, Function0 function7, Function1 function8, osy osyVar, lse lseVar, Function2 function9, Function2 function10) {
        this.b = tfgVar;
        this.c = tfgVar2;
        this.d = function1;
        this.e = debVar;
        this.f = function0;
        this.g = function2;
        this.h = z;
        this.i = function3;
        this.j = ygzVar;
        this.k = function4;
        this.l = function5;
        this.m = function6;
        this.n = function7;
        this.o = function8;
        this.p = osyVar;
        this.q = lseVar;
        this.r = function9;
        this.s = function10;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        exh exhVar = (exh) obj;
        int iIntValue = ((Number) obj2).intValue();
        rk5 rk5Var = (rk5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (((wce) rk5Var).h(exhVar) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
        }
        wce wceVar = (wce) rk5Var;
        if (wceVar.t0(i & 1, (i & 147) != 146)) {
            olb olbVar = (olb) this.b.b.get(iIntValue);
            wceVar.F0(280783745);
            zfx.b.getClass();
            o7l o7lVarF0 = ut3.F0(l7l.b, y29.E);
            Function1 function1 = this.d;
            boolean zH = wceVar.h(function1) | wceVar.j(olbVar);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new x5(function1, olbVar, (byte) 22);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = oy2.C(o7lVarF0, this.c, (Function0) objO0);
            if (olbVar != null) {
                if (olbVar instanceof glb) {
                    wceVar.F0(280982423);
                    glb glbVar = (glb) olbVar;
                    flb flbVar = glbVar.a;
                    String str = glbVar.b;
                    cpy cpyVar = glbVar.c;
                    boolean z = glbVar.d;
                    Function1 function2 = this.i;
                    boolean zH2 = wceVar.h(function2);
                    Object objO1 = wceVar.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new lp5(function2, (byte) 1);
                        wceVar.R0(objO1);
                    }
                    Function1 function3 = (Function1) objO1;
                    ygz ygzVar = this.j;
                    boolean zJ = wceVar.j(ygzVar);
                    Object objO2 = wceVar.o0();
                    if (zJ || objO2 == pk5Var) {
                        objO2 = new ulb(ygzVar, (byte) 0);
                        wceVar.R0(objO2);
                    }
                    Function1 function4 = (Function1) objO2;
                    boolean zJ2 = wceVar.j(ygzVar);
                    Object objO3 = wceVar.o0();
                    if (zJ2 || objO3 == pk5Var) {
                        objO3 = new ulb(ygzVar, (byte) 1);
                        wceVar.R0(objO3);
                    }
                    nw4.j(flbVar, str, cpyVar, this.e, this.f, this.g, this.h, function3, function4, (Function1) objO3, this.k, this.l, this.m, z, this.n, wceVar, 0);
                    wceVar = wceVar;
                    wceVar.w(false);
                    Unit unit = Unit.a;
                } else {
                    g1s g1sVarU = null;
                    if (olbVar instanceof jlb) {
                        wceVar.F0(282386661);
                        mok mokVarC = rj3.c(jy9.c, false);
                        int iHashCode = Long.hashCode(wceVar.T);
                        q2q q2qVarP = wceVar.p();
                        o7l o7lVarF = e78.F(wceVar, o7lVarC);
                        jk5.j0.getClass();
                        vuh vuhVar = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVarC, ik5.g);
                        h7z.f(wceVar, q2qVarP, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF, ik5.d);
                        ss4.j.d(((jlb) olbVar).a, null, wceVar, 384);
                        wceVar.w(true);
                        wceVar.w(false);
                        Unit unit2 = Unit.a;
                    } else if (olbVar instanceof ilb) {
                        wceVar.F0(282619161);
                        gsv gsvVar = gsv.o;
                        ffp ffpVar = ((ilb) olbVar).a;
                        Function1 function5 = this.o;
                        boolean zH3 = wceVar.h(function5);
                        Object objO4 = wceVar.o0();
                        if (zH3 || objO4 == pk5Var) {
                            objO4 = new lp5(function5, (byte) 2);
                            wceVar.R0(objO4);
                        }
                        gsvVar.n(ffpVar, (Function1) objO4, o7lVarC, wceVar, 3072);
                        wceVar.w(false);
                        Unit unit3 = Unit.a;
                    } else if (olbVar instanceof nlb) {
                        wceVar.F0(282926309);
                        bx9 bx9Var = biw.a;
                        vlf.c.s(false, szr.K(-947746761, wceVar, new bz5(o7lVarC, (byte) 1)), wceVar, 48, 1);
                        wceVar = wceVar;
                        wceVar.w(false);
                        Unit unit4 = Unit.a;
                    } else if (olbVar instanceof mlb) {
                        wceVar.F0(283202240);
                        Object objO5 = wceVar.o0();
                        if (objO5 == pk5Var) {
                            objO5 = isg.y(h.b, wceVar);
                            wceVar.R0(objO5);
                        }
                        to6 to6Var = (to6) objO5;
                        boolean zH4 = wceVar.h(olbVar);
                        osy osyVar = this.p;
                        boolean zH5 = zH4 | wceVar.h(osyVar);
                        Object objO6 = wceVar.o0();
                        if (zH5 || objO6 == pk5Var) {
                            tc5 tc5Var = ((mlb) olbVar).c;
                            MapIdentifier mapIdentifier = tc5Var != null ? tc5Var.toMapIdentifier() : null;
                            if (osyVar != null && mapIdentifier != null) {
                                qin qinVar = new qin(osyVar.c(mapIdentifier), new xi50(a29.w, (byte) 20), (byte) 0);
                                un9 un9Var = un9.a;
                                g1sVarU = oo3.U(cn1.i(new qin(qinVar.z(new Pair(un9Var, un9Var), new rbc((byte) 26)), new xi50(a29.x, (byte) 20), (byte) 0)), to6Var, i5w.b, pm9.c);
                            }
                            objO6 = g1sVarU == null ? al6.O(pm9.c) : g1sVarU;
                            wceVar.R0(objO6);
                        }
                        dl5.w((mlb) olbVar, this.j, (pm9) ut3.d0((c6x) objO6, wceVar, 0).getValue(), o7lVarC, wceVar, 8);
                        wceVar.w(false);
                        Unit unit5 = Unit.a;
                    } else if (olbVar instanceof hlb) {
                        wceVar.F0(284953089);
                        v6p v6pVar = ((hlb) olbVar).a;
                        Function2 function6 = this.r;
                        boolean zH6 = wceVar.h(function6) | wceVar.j(olbVar);
                        Object objO7 = wceVar.o0();
                        if (zH6 || objO7 == pk5Var) {
                            objO7 = new vlb(function6, olbVar, (byte) 0);
                            wceVar.R0(objO7);
                        }
                        Function0 function0 = (Function0) objO7;
                        Function2 function7 = this.s;
                        boolean zH7 = wceVar.h(function7) | wceVar.j(olbVar);
                        Object objO8 = wceVar.o0();
                        if (zH7 || objO8 == pk5Var) {
                            objO8 = new vlb(function7, olbVar, (byte) 1);
                            wceVar.R0(objO8);
                        }
                        s2j.m(v6pVar, this.q, function0, (Function0) objO8, o7lVarC, wceVar, 8, 0);
                        wceVar = wceVar;
                        wceVar.w(false);
                        Unit unit6 = Unit.a;
                    }
                }
                wceVar.w(false);
            }
            throw yjx.p(wceVar, 2087274218, false);
        }
        wceVar.w0();
        return Unit.a;
    }
}
