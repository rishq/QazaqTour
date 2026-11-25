package defpackage;

import android.text.SpannableString;
import com.alltrails.alltrails.ui.areas.AreaTrailListActivity;
import com.alltrails.alltrails.ui.settings.advanced.AdvancedSettingsFragment;
import com.mapbox.maps.MapView;
import com.mapbox.maps.MapboxMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class vc implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vc(Function1 function1, xsk xskVar) {
        this.b = (byte) 24;
        this.d = function1;
        this.c = xskVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        l7l l7lVar = l7l.b;
        int i = 0;
        byte b2 = 1;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                cvt.a((wvs) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                zvz.v((apy) obj4, (SpannableString) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                cd2.a((um) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 3:
                t6w t6wVar = (t6w) obj4;
                Function1 function1 = (Function1) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar, 0);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarD);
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
                    v5g.p("Expanded", "Fills the remaining height. Tap a row to push a nested screen.", wceVar, 54);
                    float f = y29.C;
                    j42 j42Var = new j42(f, true, new b31((byte) 25));
                    float f2 = y29.G;
                    cso csoVar = new cso(f2, f, f2, ((fp9) ((nqw) t6wVar.c).getValue()).b + f);
                    boolean zH = wceVar.h(function1);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new qq(function1, b2);
                        wceVar.R0(objO0);
                    }
                    p45.d(null, null, csoVar, j42Var, null, null, false, null, (Function1) objO0, wceVar, 0, 491);
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 4:
                qw8 qw8Var = (qw8) obj4;
                jw8 jw8Var = (jw8) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    int i2 = ((kw8) qw8Var).a;
                    Object objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        ha haVar = new ha(0, jw8Var, jw8.class, "goBack", "goBack()V", 0, (byte) 7);
                        wceVar2.R0(haVar);
                        objO1 = haVar;
                    }
                    v5g.m(i2, (Function0) ((dfh) objO1), wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 5:
                AdvancedSettingsFragment advancedSettingsFragment = (AdvancedSettingsFragment) obj4;
                uhl uhlVar = (uhl) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    int i3 = fw.a[((cw) uhlVar.getValue()).ordinal()];
                    if (i3 == 1) {
                        wceVar3.F0(1237544370);
                        wceVar3.w(false);
                    } else if (i3 == 2) {
                        wceVar3.F0(1237546115);
                        advancedSettingsFragment.W(wceVar3, 0);
                        wceVar3.w(false);
                    } else {
                        if (i3 != 3) {
                            throw yjx.p(wceVar3, 1237542842, false);
                        }
                        wceVar3.F0(1237548454);
                        advancedSettingsFragment.Z(wceVar3, 0);
                        wceVar3.w(false);
                    }
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                zx.a((Function2) obj4, (Function2) obj3, (rk5) obj, p45.i0(7));
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                hj30.a((m8g) obj4, (o7l) obj3, (rk5) obj, p45.i0(55));
                return Unit.a;
            case 8:
                ((Integer) obj2).getClass();
                pjf.q((j90) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 9:
                String str = (String) obj4;
                uhl uhlVar2 = (uhl) obj3;
                MapView mapView = (MapView) obj2;
                ((gj9) obj).getClass();
                mapView.getClass();
                MapboxMap mapboxMapDeprecated = mapView.getMapboxMapDeprecated();
                mapboxMapDeprecated.getStyle(new w90(str, uhlVar2));
                return new as(mapboxMapDeprecated.subscribeStyleLoaded(new v90(mapboxMapDeprecated, str, uhlVar2, false ? (byte) 1 : (byte) 0)), str, mapboxMapDeprecated, b2);
            case 10:
                ((Integer) obj2).getClass();
                ((c01) obj4).e((n01) obj3, (rk5) obj, p45.i0(57));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                u84.f((p01) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 12:
                float fFloatValue = ((Float) obj).floatValue();
                ((z11) obj4).a(fFloatValue, ((Float) obj2).floatValue());
                ((bls) obj3).b = fFloatValue;
                return Unit.a;
            case 13:
                float fFloatValue2 = ((Float) obj).floatValue();
                float fFloatValue3 = ((Float) obj2).floatValue();
                d21 d21Var = ((y11) obj4).a;
                d21Var.i.h(fFloatValue2);
                d21Var.j.h(fFloatValue3);
                ((bls) obj3).b = fFloatValue2;
                return Unit.a;
            case 14:
                ((Integer) obj2).getClass();
                o2o.s((ycd) obj4, (Function1) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 15:
                our ourVar = (our) obj4;
                Function0 function0 = (Function0) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    keh.f(ourVar, null, null, null, szr.K(-732138656, wceVar4, new kn(function0, b2)), wceVar4, 24576, 14);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 16:
                uor uorVar = (uor) obj4;
                Function0 function2 = (Function0) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    tor.c(uorVar, function2, null, wceVar5, 0, 4);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 17:
                yho yhoVar = (yho) obj4;
                Function1 function3 = (Function1) obj3;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    tho.f(yhoVar, function3, phw.e(l7lVar, 1.0f), wceVar6, 384);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 18:
                xq1 xq1Var = (xq1) obj4;
                cr1 cr1Var = (cr1) obj3;
                int iIntValue7 = ((Integer) obj).intValue();
                int iIntValue8 = ((Integer) obj2).intValue();
                List list = xq1Var.a;
                mko mkoVarN = waj.N(list, (qlo) cr1Var.a.get(iIntValue7));
                if (mkoVarN == null) {
                    return Unit.a;
                }
                qlo qloVar = (qlo) cr1Var.a.get(iIntValue8);
                list.getClass();
                qloVar.getClass();
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i = -1;
                    } else if (waj.Z((mko) it.next()) != qloVar) {
                        i++;
                    }
                }
                Integer numValueOf = i >= 0 ? Integer.valueOf(i) : null;
                if (numValueOf == null) {
                    return Unit.a;
                }
                xq1Var.c.t1(iIntValue7, iIntValue8);
                xq1Var.d.invoke(new iho(mkoVarN.a), numValueOf);
                return Unit.a;
            case 19:
                ((Integer) obj2).getClass();
                wq60.b((xq1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                cd2.c((cv1) obj4, (Function0) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                ((oy1) obj4).e((qy1) obj3, (rk5) obj, p45.i0(57));
                return Unit.a;
            case 22:
                AreaTrailListActivity areaTrailListActivity = (AreaTrailListActivity) obj4;
                v2y v2yVar = areaTrailListActivity.w;
                w5x w5xVar = (w5x) obj3;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                int i4 = AreaTrailListActivity.A;
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    areaTrailListActivity.u = ghj.P(new vwl[0], wceVar7);
                    b42 b42Var = (b42) w5xVar.getValue();
                    u22 u22Var = (u22) ((a42) v2yVar.getValue()).q.getValue();
                    n32 n32Var = (n32) ((a42) v2yVar.getValue()).r.getValue();
                    dol dolVar = areaTrailListActivity.u;
                    if (dolVar == null) {
                        Intrinsics.l("navHostController");
                        throw null;
                    }
                    c0f.c(b42Var, u22Var, n32Var, dolVar, wceVar7, 0);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                d0f.b((a32) obj4, (u22) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 24:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                str2.getClass();
                str3.getClass();
                ((Function1) obj3).invoke(new ue2(str2, str3, ((xsk) obj4).c));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                ((wk2) obj4).e((al2) obj3, (rk5) obj, p45.i0(57));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                ((n93) obj4).g((r93) obj3, (rk5) obj, p45.i0(57));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                gh5 gh5Var = (gh5) obj4;
                Object obj5 = (th3) obj3;
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    gh5Var.invoke(obj5, wceVar8, 0);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                eg4.b((gj3) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            default:
                fhx fhxVar = (fhx) obj;
                b96 b96Var = (b96) obj2;
                return ((mok) obj4).b(fhxVar, fhxVar.j(Unit.a, new gh5(true, -431986394, new hk3((gh5) obj3, new ik3(fhxVar, b96Var.a), false ? (byte) 1 : (byte) 0))), b96Var.a);
        }
    }

    public /* synthetic */ vc(Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ vc(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
