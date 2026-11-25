package defpackage;

import android.view.View;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.infra.deeplink.navtypes.ResultEntryPoint;
import com.qazaqtour.shared.premium.upsell.ui.embedded.g;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class psi implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ psi(Function0 function0, boq boqVar, uhl uhlVar) {
        this.b = (byte) 17;
        this.d = function0;
        this.c = boqVar;
        this.e = uhlVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        byte b2 = 9;
        pk5 pk5Var = qk5.a;
        Object obj3 = this.d;
        Object obj4 = this.e;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                tsi.d((i1r) obj5, (Function0) obj3, (Function0) obj4, (rk5) obj, p45.i0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                d3j.c((gh5) obj5, (o7l) obj3, (r7w) obj4, (rk5) obj, p45.i0(55));
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((ftj) obj5).b((vie) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                break;
            case 3:
                String str = (String) obj5;
                Function2 function2 = (Function2) obj3;
                uhl uhlVar = (uhl) obj4;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (!wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wceVar.w0();
                } else if (str != null && function2 != null) {
                    Object objD = d6e.d(-1189601081, -492369756, wceVar);
                    if (objD == pk5Var) {
                        objD = new pfx();
                        wceVar.R0(objD);
                    }
                    wceVar.w(false);
                    pfx pfxVar = (pfx) objD;
                    wceVar.w(false);
                    boolean zH = wceVar.h(function2);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new xsj(function2, uhlVar, (byte) 1);
                        wceVar.R0(objO0);
                    }
                    Function1 function1 = (Function1) objO0;
                    function1.getClass();
                    tth tthVar = new tth();
                    function1.invoke(tthVar);
                    chj.e(str, null, tthVar, pfxVar, wceVar, 0, 6);
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                mcj.e((adk) obj5, (Function1) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                break;
            case 5:
                gh5 gh5Var = (gh5) obj5;
                gh5 gh5Var2 = (gh5) obj3;
                uhl uhlVar2 = (uhl) obj4;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    gh5Var.invoke((View) uhlVar2.getValue(), wceVar2, 0);
                    gh5Var2.invoke(wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                break;
            case 6:
                w5x w5xVar = (w5x) obj5;
                Function1 function3 = (Function1) obj3;
                gh5 gh5Var3 = (gh5) obj4;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    coj.n(w5xVar, function3, wceVar3, 0);
                    gh5Var3.invoke(wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                break;
            case 7:
                ((Integer) obj2).getClass();
                jfl.a((f7v) obj5, (Function1) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                break;
            case 8:
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                ln1.f0((to6) obj5, null, null, new cbc(fFloatValue, (gbv) obj3, (nml) obj4, (Continuation) null), 3);
                break;
            case 9:
                ((Integer) obj2).getClass();
                shj.j((Function0) obj3, (ufx) obj5, (o7l) obj4, (rk5) obj, p45.i0(1));
                break;
            case 10:
                Function1 function4 = (Function1) obj5;
                lwl lwlVar = (lwl) obj3;
                Function2 function5 = (Function2) obj4;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    Unit unit = Unit.a;
                    boolean zH2 = wceVar4.h(function4);
                    Object objO1 = wceVar4.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new k5a(function4, (byte) 27);
                        wceVar4.R0(objO1);
                    }
                    d0f.i(unit, null, (Function1) objO1, wceVar4, 6);
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    g42 g42Var = al6.d;
                    ia3 ia3Var = jy9.o;
                    x05 x05VarA = v05.a(g42Var, ia3Var, wceVar4, 0);
                    int iHashCode = Long.hashCode(wceVar4.T);
                    q2q q2qVarP = wceVar4.p();
                    o7l o7lVarF = e78.F(wceVar4, o7lVarE);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar4, x05VarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar4, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar4, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar4, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar4, o7lVarF, wa1Var4);
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    zfx.b.getClass();
                    float f = y29.C;
                    float f2 = y29.G;
                    o7l o7lVarJ0 = ut3.J0(o7lVarE2, f2, f, f2, 0.0f, 8);
                    Function2 function6 = function5;
                    idu iduVarA = hdu.a(al6.b, jy9.m, wceVar4, 48);
                    int iHashCode2 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP2 = wceVar4.p();
                    o7l o7lVarF2 = e78.F(wceVar4, o7lVarJ0);
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, iduVarA, wa1Var);
                    h7z.f(wceVar4, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar4, wa1Var3, wceVar4, qa0Var);
                    h7z.f(wceVar4, o7lVarF2, wa1Var4);
                    vlf.u.y(new bpy(R.string.navigator_bottom_sheet_navigation_settings), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar4, 24576, 0, 1006);
                    e78.d(wceVar4, new uvh(1.0f, true));
                    vlf vlfVar = vlf.j;
                    mx8 mx8Var = mx8.a;
                    bx8 bx8Var = bx8.D;
                    String strD0 = uq50.d0(wceVar4, R.string.close_button_content_description);
                    String strD1 = uq50.d0(wceVar4, R.string.close_button_content_description);
                    a8g a8gVar = a8g.SMALL;
                    boolean zH3 = wceVar4.h(function4);
                    Object objO2 = wceVar4.o0();
                    if (zH3 || objO2 == pk5Var) {
                        objO2 = new bwl(function4, (byte) 3);
                        wceVar4.R0(objO2);
                    }
                    vlfVar.r(bx8Var, strD0, strD1, null, false, a8gVar, null, null, (Function0) ((dfh) objO2), wceVar4, 196608, 216);
                    wceVar4.w(true);
                    o7l o7lVarF0 = ut3.F0(phw.e(l7lVar, 1.0f), f2);
                    x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar4, 0);
                    int iHashCode3 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP3 = wceVar4.p();
                    o7l o7lVarF3 = e78.F(wceVar4, o7lVarF0);
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, x05VarA2, wa1Var);
                    h7z.f(wceVar4, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar4, wa1Var3, wceVar4, qa0Var);
                    h7z.f(wceVar4, o7lVarF3, wa1Var4);
                    wceVar4.F0(-464111630);
                    for (awl awlVar : lwlVar.b.b) {
                        uhs uhsVarD = awlVar.d();
                        int iA = awlVar.a();
                        int iC = awlVar.c();
                        boolean zIsEnabled = awlVar.isEnabled();
                        Function2 function7 = function6;
                        boolean zH4 = wceVar4.h(function7);
                        Object objO3 = wceVar4.o0();
                        if (zH4 || objO3 == pk5Var) {
                            objO3 = new vx(function7, (byte) 5);
                            wceVar4.R0(objO3);
                        }
                        zti.o(uhsVarD, iA, iC, zIsEnabled, (Function2) objO3, awlVar.b(), wceVar4, 0);
                        function6 = function7;
                    }
                    jwo.r(wceVar4, false, true, true);
                } else {
                    wceVar4.w0();
                }
                break;
            case 11:
                ((Integer) obj2).getClass();
                f2m.c((n2m) obj5, (Function0) obj3, (gh5) obj4, (rk5) obj, p45.i0(1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                f6j.e((dhm) obj5, (Function0) obj3, (Function0) obj4, (rk5) obj, p45.i0(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                f6j.r((String) obj5, (bpy) obj3, (o7l) obj4, (rk5) obj, p45.i0(385));
                break;
            case 14:
                ((Integer) obj2).getClass();
                f6j.s((lb10) obj5, (lb10) obj3, (o7l) obj4, (rk5) obj, p45.i0(385));
                break;
            case 15:
                lko lkoVar = (lko) obj5;
                ipo ipoVar = (ipo) obj3;
                Function1 function8 = (Function1) obj4;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    boolean zJ = wceVar5.j(ipoVar);
                    Object objO4 = wceVar5.o0();
                    if (zJ || objO4 == pk5Var) {
                        hsk hskVar = new hsk(1, ipoVar, ipo.class, "onOverlayEvent", "onOverlayEvent(Lcom/qazaqtour/overlays/ui/OverlayUiEvent;)V", 0, (byte) 26);
                        wceVar5.R0(hskVar);
                        objO4 = hskVar;
                    }
                    z7j.b(lkoVar, (Function1) ((dfh) objO4), function8, wceVar5, 0);
                } else {
                    wceVar5.w0();
                }
                break;
            case 16:
                ((Integer) obj2).getClass();
                z7j.b((lko) obj5, (Function1) obj3, (Function1) obj4, (rk5) obj, p45.i0(1));
                break;
            case 17:
                Function0 function0 = (Function0) obj3;
                boq boqVar = (boq) obj5;
                w5x w5xVar2 = (w5x) obj4;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    foq foqVar = (foq) w5xVar2.getValue();
                    boolean zH5 = wceVar6.h(function0) | wceVar6.j(boqVar);
                    Object objO5 = wceVar6.o0();
                    if (zH5 || objO5 == pk5Var) {
                        objO5 = new nam(function0, boqVar, b2);
                        wceVar6.R0(objO5);
                    }
                    Function0 function9 = (Function0) objO5;
                    boolean zJ2 = wceVar6.j(boqVar);
                    Object objO6 = wceVar6.o0();
                    if (zJ2 || objO6 == pk5Var) {
                        tam tamVar = new tam(0, boqVar, boq.class, "onRetryClick", "onRetryClick()V", 0, (byte) 15);
                        wceVar6.R0(tamVar);
                        objO6 = tamVar;
                    }
                    isi.v(foqVar, function9, (Function0) ((dfh) objO6), null, null, null, wceVar6, 0);
                } else {
                    wceVar6.w0();
                }
                break;
            case 18:
                jom jomVar = (jom) obj5;
                Function1 function10 = (Function1) obj3;
                npm npmVar = (npm) obj4;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    bgm.e(jomVar, function10, null, szr.K(1952384783, wceVar7, new w5l(npmVar, (byte) 6)), wceVar7, 3072, 4);
                } else {
                    wceVar7.w0();
                }
                break;
            case 19:
                ((Integer) obj2).getClass();
                ((blm) obj5).e((plm) obj4, (Function0) obj3, (rk5) obj, p45.i0(393));
                break;
            case 20:
                ((Integer) obj2).getClass();
                gfj.j((mom) obj5, (Function0) obj3, (o7l) obj4, (rk5) obj, p45.i0(1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                ((g) obj5).a((mom) obj3, (o7l) obj4, (rk5) obj, p45.i0(433));
                break;
            case 22:
                ako akoVar = (ako) obj5;
                Function1 function11 = (Function1) obj3;
                uhl uhlVar3 = (uhl) obj4;
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    zjo zjoVar = (zjo) akoVar;
                    zfx.b.getClass();
                    o7l o7lVarJ1 = ut3.J0(ut3.H0(l7lVar, y29.G, 0.0f, 2), 0.0f, y29.E, 0.0f, 0.0f, 13);
                    WeakHashMap weakHashMap = p530.x;
                    o7l o7lVarJ2 = ut3.J0(o7lVarJ1, 0.0f, 0.0f, 0.0f, uq50.j(wsy.a(wceVar8).m, wceVar8).a(), 7);
                    Object objO7 = wceVar8.o0();
                    if (objO7 == pk5Var) {
                        objO7 = new edc(uhlVar3, (byte) 22);
                        wceVar8.R0(objO7);
                    }
                    r9j.h(zjoVar, function11, eo1.F(o7lVarJ2, (Function1) objO7), wceVar8, 0);
                } else {
                    wceVar8.w0();
                }
                break;
            case 23:
                ((Integer) obj2).getClass();
                gfj.f((List) obj5, (Function1) obj3, (Function1) obj4, (rk5) obj, p45.i0(1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                gfj.F((vun) obj5, (Function0) obj3, (Function0) obj4, (rk5) obj, p45.i0(1));
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                pgj.l((jrn) obj5, (Function0) obj3, (Function0) obj4, (rk5) obj, p45.i0(9));
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                aij.b((o7) obj5, (Function0) obj3, (Function0) obj4, (rk5) obj, p45.i0(9));
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                dol dolVar = (dol) obj3;
                emn emnVar = (emn) obj4;
                gmn gmnVar = (gmn) obj;
                Long l = (Long) obj2;
                long jLongValue = l.longValue();
                gmnVar.getClass();
                String path = gmnVar.a.getPath();
                path.getClass();
                ((htn) obj5).G6(jLongValue, path, true);
                xwn xwnVar = new xwn(l, ResultEntryPoint.Camera, (String) null, false, (String) null, 28);
                x4h x4hVar = x4h.E;
                dolVar.getClass();
                dolVar.b.y(xwnVar, x4hVar);
                emnVar.s.a(Intrinsics.f(emnVar.x.a(), jxm.c));
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                mri.f((ojl) obj5, (Function1) obj3, (Function1) obj4, (rk5) obj, p45.i0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                qri.f((mjl) obj5, (Function1) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ psi(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ psi(Object obj, Object obj2, Function0 function0, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.e = obj2;
        this.d = function0;
    }

    public /* synthetic */ psi(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ psi(Function0 function0, ufx ufxVar, o7l o7lVar, int i) {
        this.b = (byte) 9;
        this.d = function0;
        this.c = ufxVar;
        this.e = o7lVar;
    }
}
