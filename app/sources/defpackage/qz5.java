package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class qz5 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ b4e l;
    public final /* synthetic */ Object m;

    public /* synthetic */ qz5(ba9 ba9Var, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function1 function4, Function1 function5, Function0 function6, Function0 function7, Function0 function8, Function0 function9, int i) {
        this.c = ba9Var;
        this.d = function0;
        this.e = function1;
        this.f = function2;
        this.g = function3;
        this.l = function4;
        this.m = function5;
        this.h = function6;
        this.i = function7;
        this.j = function8;
        this.k = function9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v19 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object sfsVar;
        float f;
        a2k a2kVar;
        ?? r6;
        byte b = this.b;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        Object obj7 = this.k;
        Object obj8 = this.j;
        Object obj9 = this.i;
        Object obj10 = this.h;
        Object obj11 = this.m;
        b4e b4eVar = this.l;
        Object obj12 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                hvo.d((ba9) obj12, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (Function1) b4eVar, (Function1) obj11, (Function0) obj10, (Function0) obj9, (Function0) obj8, (Function0) obj7, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                si3.h((gjb) obj12, (ikb) obj6, (ekb) obj5, (gdb) obj4, (tmw) obj3, (ahz) obj10, (r6p) obj9, (pz1) obj8, (lse) obj7, (z7b) b4eVar, (acb) obj11, (rk5) obj, p45.i0(32769));
                return Unit.a;
            case 2:
                h6f h6fVar = (h6f) obj12;
                a2k a2kVar2 = (a2k) obj6;
                h4k h4kVar = (h4k) obj5;
                o5f o5fVar = (o5f) obj4;
                n5f n5fVar = (n5f) obj3;
                hqw hqwVar = (hqw) obj10;
                u1o u1oVar = (u1o) obj9;
                Function1 function1 = (Function1) b4eVar;
                f6f f6fVar = (f6f) obj8;
                Function2 function2 = (Function2) obj7;
                ks ksVar = (ks) obj11;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    int i = tks.a[h6fVar.ordinal()];
                    l7l l7lVar = l7l.b;
                    pk5 pk5Var = qk5.a;
                    if (i == 1) {
                        wceVar.F0(1161407283);
                        o7l o7lVarO = o41.O(phw.d(l7lVar, 1.0f));
                        x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                        int iHashCode = Long.hashCode(wceVar.T);
                        q2q q2qVarP = wceVar.p();
                        o7l o7lVarF = e78.F(wceVar, o7lVarO);
                        jk5.j0.getClass();
                        vuh vuhVar = ik5.b;
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, x05VarA, ik5.g);
                        h7z.f(wceVar, q2qVarP, ik5.f);
                        h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                        h7z.e(wceVar, ik5.k);
                        h7z.f(wceVar, o7lVarF, ik5.d);
                        tfg tfgVar = o5fVar.a;
                        boolean zH = wceVar.h(hqwVar) | wceVar.h(o5fVar) | wceVar.j(a2kVar2);
                        Object objO0 = wceVar.o0();
                        if (zH || objO0 == pk5Var) {
                            objO0 = new qks(o5fVar, hqwVar, a2kVar2, (byte) 0);
                            wceVar.R0(objO0);
                        }
                        Function1 function3 = (Function1) objO0;
                        boolean zJ = wceVar.j(a2kVar2);
                        Object objO1 = wceVar.o0();
                        if (zJ || objO1 == pk5Var) {
                            f = 1.0f;
                            sfsVar = new sfs(1, a2kVar2, a2k.class, "onAlertClick", "onAlertClick(Lcom/alltrails/infra/ui/compose/map/layer/menu/component/ComponentExistsInOtherDownloads$AlertType;)V", 0, (byte) 4);
                            a2kVar = a2kVar2;
                            wceVar.R0(sfsVar);
                        } else {
                            sfsVar = objO1;
                            a2kVar = a2kVar2;
                            f = 1.0f;
                        }
                        h4k h4kVar2 = h4k.w;
                        psg.k(h4kVar, tfgVar, n5fVar, function3, (Function1) ((dfh) sfsVar), null, wceVar, 8);
                        uvh uvhVar = new uvh(f, true);
                        boolean zH2 = wceVar.h(ksVar);
                        Object objO2 = wceVar.o0();
                        if (zH2 || objO2 == pk5Var) {
                            objO2 = new gr(ksVar, (byte) 22);
                            wceVar.R0(objO2);
                        }
                        psg.j(h4kVar, n5fVar, a2kVar, u1oVar, function1, f6fVar, uvhVar, function2, (Function0) objO2, wceVar, 8);
                        wceVar.w(true);
                        wceVar.w(false);
                    } else {
                        if (i != 2) {
                            throw yjx.p(wceVar, 1161405586, false);
                        }
                        wceVar.F0(1161448193);
                        o7l o7lVarT = e78.T(o41.O(szr.V(phw.d(l7lVar, 1.0f), szr.L(wceVar), 14)), "MapLayerMenu.HeatmapInfoContainer");
                        boolean zJ2 = wceVar.j(a2kVar2);
                        Object objO3 = wceVar.o0();
                        if (zJ2 || objO3 == pk5Var) {
                            r6 = 0;
                            pbs pbsVar = new pbs(0, a2kVar2, a2k.class, "onInfoClose", "onInfoClose()V", 0, (byte) 5);
                            wceVar.R0(pbsVar);
                            objO3 = pbsVar;
                        } else {
                            r6 = 0;
                        }
                        e9j.c(r6, r6, wceVar, o7lVarT, (Function0) ((dfh) objO3));
                        wceVar.w(r6);
                    }
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                szi.m((g6v) obj12, (z7b) obj4, (z7b) obj3, (Function0) obj6, (Function2) obj10, (Function2) obj9, (y3e) obj8, (Function1) b4eVar, (Function1) obj11, (Function0) obj5, (gh5) obj7, (rk5) obj, p45.i0(1));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                zfj.D((w820) obj12, (Function1) b4eVar, (Function1) obj11, (Function1) obj10, (Function1) obj9, (Function2) obj8, (Function1) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ qz5(gjb gjbVar, ikb ikbVar, ekb ekbVar, gdb gdbVar, tmw tmwVar, ahz ahzVar, r6p r6pVar, pz1 pz1Var, lse lseVar, z7b z7bVar, acb acbVar, int i) {
        this.c = gjbVar;
        this.d = ikbVar;
        this.e = ekbVar;
        this.f = gdbVar;
        this.g = tmwVar;
        this.h = ahzVar;
        this.i = r6pVar;
        this.j = pz1Var;
        this.k = lseVar;
        this.l = z7bVar;
        this.m = acbVar;
    }

    public /* synthetic */ qz5(h6f h6fVar, a2k a2kVar, h4k h4kVar, o5f o5fVar, n5f n5fVar, hqw hqwVar, u1o u1oVar, Function1 function1, f6f f6fVar, Function2 function2, ks ksVar) {
        this.c = h6fVar;
        this.d = a2kVar;
        this.e = h4kVar;
        this.f = o5fVar;
        this.g = n5fVar;
        this.h = hqwVar;
        this.i = u1oVar;
        this.l = function1;
        this.j = f6fVar;
        this.k = function2;
        this.m = ksVar;
    }

    public /* synthetic */ qz5(g6v g6vVar, z7b z7bVar, z7b z7bVar2, Function0 function0, Function2 function2, Function2 function3, y3e y3eVar, Function1 function1, Function1 function4, Function0 function5, gh5 gh5Var, int i) {
        this.c = g6vVar;
        this.f = z7bVar;
        this.g = z7bVar2;
        this.d = function0;
        this.h = function2;
        this.i = function3;
        this.j = y3eVar;
        this.l = function1;
        this.m = function4;
        this.e = function5;
        this.k = gh5Var;
    }

    public /* synthetic */ qz5(w820 w820Var, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function2 function5, Function1 function6, Function0 function0, Function0 function7, Function0 function8, Function0 function9, int i) {
        this.c = w820Var;
        this.l = function1;
        this.m = function2;
        this.h = function3;
        this.i = function4;
        this.j = function5;
        this.k = function6;
        this.d = function0;
        this.e = function7;
        this.f = function8;
        this.g = function9;
    }
}
