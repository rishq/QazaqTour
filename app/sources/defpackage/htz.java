package defpackage;

import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class htz implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ htz(Function1 function1, Function0 function0, hqw hqwVar) {
        this.b = (byte) 3;
        this.c = function1;
        this.d = function0;
        this.e = hqwVar;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        uhl uhlVar;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        byte b2 = 16;
        Object obj4 = this.c;
        Object obj5 = this.e;
        Object obj6 = this.d;
        switch (b) {
            case 0:
                pi9 pi9Var = pi9.a;
                ln1.f0((to6) obj6, yn8.b, null, new zlm((xxu) obj5, (Function1) obj4, ((Integer) obj).intValue(), (String) obj2, null), 2);
                return Unit.a;
            case 1:
                yp8 yp8Var = (yp8) obj6;
                qk00 qk00Var = (qk00) obj5;
                Function1 function1 = (Function1) obj4;
                y05 y05Var = (y05) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                y05Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((wce) rk5Var).h(y05Var) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    bti.C(yp8Var, y05Var.b(1.0f, l7lVar, true), szr.K(734355233, wceVar, new fr(qk00Var, function1, (byte) 25)), wceVar, 384);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 2:
                tnt tntVar = (tnt) obj6;
                uw00 uw00Var = (uw00) obj5;
                uhl uhlVar2 = (uhl) obj4;
                aso asoVar = (aso) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((wce) rk5Var2).h(asoVar) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    zpu zpuVarA = ((aqu) tntVar.c).a((iqu) wceVar2.n(n7j.a), null);
                    ol20 ol20VarA = r7j.a(wceVar2);
                    if (ol20VarA == null) {
                        k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return null;
                    }
                    uad uadVar = (uad) s9j.A(ol20VarA, tos.a.b(uad.class), null, zpuVarA, ol20VarA instanceof ijf ? ((ijf) ol20VarA).getDefaultViewModelCreationExtras() : fw6.b);
                    ofy ofyVar = (ofy) tntVar.d;
                    su00 su00Var = (su00) uhlVar2.getValue();
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    boolean zJ = wceVar2.j(uw00Var);
                    Object objO0 = wceVar2.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new nu00(1, uw00Var, uw00.class, "onMapPinClick", "onMapPinClick(Lcom/alltrails/shared/flexmap/android/models/layers/MapPin;)V", 0, (byte) 4);
                        wceVar2.R0(objO0);
                    }
                    Function1 function2 = (Function1) ((dfh) objO0);
                    boolean zJ2 = wceVar2.j(uw00Var);
                    Object objO1 = wceVar2.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new ou00(0, uw00Var, uw00.class, "onMapClick", "onMapClick()V", 0, (byte) 6);
                        wceVar2.R0(objO1);
                    }
                    int i = uad.t;
                    wgj.A(uadVar, ofyVar, su00Var, asoVar, o7lVarD, function2, (Function0) ((dfh) objO1), wceVar2, 24584 | ((iIntValue2 << 9) & 7168));
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 3:
                Function1 function3 = (Function1) obj4;
                Function0 function0 = (Function0) obj6;
                hqw hqwVar = (hqw) obj5;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    Object objO2 = wceVar3.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new kht(hqwVar, (byte) 12);
                        wceVar3.R0(objO2);
                    }
                    uhj.r(384, wceVar3, eo1.F(l7lVar, (Function1) objO2), function0, function3);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 4:
                List<Pair> list = (List) obj6;
                uhl uhlVar3 = (uhl) obj5;
                uhl uhlVar4 = (uhl) obj4;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    for (Pair pair : list) {
                        i1r i1rVar = (i1r) pair.b;
                        UpsellTrigger upsellTrigger = (UpsellTrigger) pair.c;
                        o7l o7lVarE = phw.e(l7lVar, 1.0f);
                        boolean zH = wceVar4.h(uhlVar3) | wceVar4.f(i1rVar == null ? -1 : i1rVar.ordinal()) | wceVar4.j(upsellTrigger);
                        Object objO3 = wceVar4.o0();
                        if (zH || objO3 == pk5Var) {
                            uhlVar = uhlVar3;
                            objO3 = new sxs(i1rVar, upsellTrigger, uhlVar, uhlVar4, (byte) 12);
                            wceVar4.R0(objO3);
                        } else {
                            uhlVar = uhlVar3;
                        }
                        k71.b((Function0) objO3, o7lVarE, false, null, null, szr.K(138599114, wceVar4, new x9w(i1rVar, upsellTrigger, b2)), wceVar4, 196656, 28);
                        uhlVar3 = uhlVar;
                    }
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 5:
                Function0 function4 = (Function0) obj6;
                w820 w820Var = (w820) obj5;
                uhl uhlVar5 = (uhl) obj4;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    o7l o7lVarY = o41.Y(ut3.J0(ut3.H0(phw.e(l7lVar, 1.0f), 16.0f, 0.0f, 2), 0.0f, 12.0f, 0.0f, 0.0f, 13));
                    idu iduVarA = hdu.a(al6.h, jy9.l, wceVar5, 6);
                    int iHashCode = Long.hashCode(wceVar5.T);
                    q2q q2qVarP = wceVar5.p();
                    o7l o7lVarF = e78.F(wceVar5, o7lVarY);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar5.J0();
                    if (wceVar5.S) {
                        wceVar5.o(vuhVar);
                    } else {
                        wceVar5.U0();
                    }
                    h7z.f(wceVar5, iduVarA, ik5.g);
                    h7z.f(wceVar5, q2qVarP, ik5.f);
                    h7z.b(wceVar5, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar5, ik5.k);
                    h7z.f(wceVar5, o7lVarF, ik5.d);
                    shj.j(function4, c5q.x(w820Var, ((Boolean) uhlVar5.getValue()).booleanValue(), wceVar5, 0), null, wceVar5, 0);
                    wceVar5.w(true);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 6:
                wr20 wr20Var = (wr20) obj6;
                nr20 nr20Var = (nr20) obj5;
                zyu zyuVar = (zyu) obj4;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= ((wce) rk5Var6).i(zBooleanValue) ? 4 : 2;
                }
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    qri.B((ur20) wr20Var, nr20Var, yg8.Q(l7lVar, !zBooleanValue, new x5u(zyuVar, (byte) 4), wceVar6, 6), wceVar6, 0);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 7:
                w5x w5xVar = (w5x) obj6;
                lf7 lf7Var = (lf7) obj5;
                w5x w5xVar2 = (w5x) obj4;
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    gso gsoVar = ((qv20) w5xVar.getValue()).j;
                    if (gsoVar == null) {
                        wceVar7.F0(-844128128);
                        wceVar7.w(false);
                    } else {
                        wceVar7.F0(-844128127);
                        Object objO4 = wceVar7.o0();
                        if (objO4 == pk5Var) {
                            objO4 = pqw.b(new c000(w5xVar2, (byte) 1));
                            wceVar7.R0(objO4);
                        }
                        w5x w5xVar3 = (w5x) objO4;
                        boolean zH2 = wceVar7.h(lf7Var);
                        Object objO5 = wceVar7.o0();
                        if (zH2 || objO5 == pk5Var) {
                            objO5 = new f820(1, lf7Var, lf7.class, "onWaypointPageNavigationPillClick", "onWaypointPageNavigationPillClick(Lcom/alltrails/shared/ui/compose/components/paddle/PaddlePillDirection;)V", 0, (byte) 7);
                            wceVar7.R0(objO5);
                        }
                        Function1 function5 = (Function1) ((dfh) objO5);
                        WeakHashMap weakHashMap = p530.x;
                        o7l o7lVarJ0 = ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, uq50.j(wsy.a(wceVar7).g, wceVar7).a(), 7);
                        zfx.b.getClass();
                        float f = y29.A;
                        float f2 = y29.G;
                        float f3 = y29.C;
                        o7l o7lVarI0 = ut3.I0(o7lVarJ0, f3, f, f3, f2);
                        Object objO6 = wceVar7.o0();
                        if (objO6 == pk5Var) {
                            objO6 = new u03(w5xVar3, (byte) 23);
                            wceVar7.R0(objO6);
                        }
                        ghj.h(gsoVar, function5, ln1.Z(o7lVarI0, (Function1) objO6), wceVar7, 0);
                        wceVar7.w(false);
                    }
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 8:
                bgy bgyVar = (bgy) obj6;
                xxq xxqVar = (xxq) obj5;
                vrx vrxVar = (vrx) obj4;
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((agd) obj).getClass();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    t2j.g(bgyVar, null, wceVar8, 0);
                    if (xxqVar == null) {
                        wceVar8.F0(-527457683);
                    } else {
                        wceVar8.F0(-527457682);
                        t2j.o(xxqVar, null, wceVar8, 0);
                    }
                    wceVar8.w(false);
                    if (vrxVar == null) {
                        wceVar8.F0(-527401046);
                    } else {
                        wceVar8.F0(-527401045);
                        t2j.B(vrxVar, wceVar8, 0);
                    }
                    wceVar8.w(false);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            default:
                je30 je30Var = (je30) obj6;
                uwl uwlVar = (uwl) obj5;
                Function0 function6 = (Function0) obj4;
                zc30 zc30Var = (zc30) obj;
                rk5 rk5Var9 = (rk5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                zc30Var.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= ((wce) rk5Var9).h(zc30Var) ? 4 : 2;
                }
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    tfg tfgVar = je30Var.b;
                    int i2 = iIntValue9 & 14;
                    boolean zJ3 = wceVar9.j(uwlVar) | (i2 == 4);
                    Object objO7 = wceVar9.o0();
                    if (zJ3 || objO7 == pk5Var) {
                        objO7 = new gmu(uwlVar, zc30Var, (byte) 14);
                        wceVar9.R0(objO7);
                    }
                    Function1 function7 = (Function1) objO7;
                    boolean zJ4 = wceVar9.j(uwlVar) | (i2 == 4);
                    Object objO8 = wceVar9.o0();
                    if (zJ4 || objO8 == pk5Var) {
                        objO8 = new xp10(uwlVar, zc30Var, HttpConstants.CR);
                        wceVar9.R0(objO8);
                    }
                    c8j.r(0, wceVar9, tfgVar, null, (Function0) objO8, function6, function7);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ htz(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
    }
}
