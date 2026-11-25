package defpackage;

import com.alltrails.alltrails.R;
import com.alltrails.guides.ui.a;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yf implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ yf(evg evgVar, String str, String str2, String str3, String str4, x8g x8gVar, cpy cpyVar, int i) {
        this.b = (byte) 5;
        this.d = evgVar;
        this.g = str;
        this.h = str2;
        this.i = str3;
        this.e = str4;
        this.f = x8gVar;
        this.c = cpyVar;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x04eb  */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        wpn wpnVar;
        dol dolVar;
        Object nw1Var;
        or4 or4Var;
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        Object obj3 = this.c;
        Object obj4 = this.i;
        Object obj5 = this.h;
        Object obj6 = this.g;
        Object obj7 = this.f;
        Object obj8 = this.e;
        Object obj9 = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                zvz.u((apy) obj9, (String) obj6, (apy) obj8, (String) obj5, (apy) obj7, (String) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                nn1.h((w5x) obj9, (Function1) obj8, (Function1) obj7, (Function0) obj6, (Function1) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1572865));
                break;
            case 2:
                o7l o7lVar = (o7l) obj3;
                Function2 function2 = (Function2) obj9;
                cpy cpyVar = (cpy) obj8;
                cpy cpyVar2 = (cpy) obj7;
                Function2 function3 = (Function2) obj6;
                Function2 function4 = (Function2) obj5;
                Function2 function5 = (Function2) obj4;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    ia3 ia3Var = jy9.p;
                    o7l o7lVarV = szr.V(ut3.F0(phw.e(o7lVar, 1.0f), 24.0f), szr.L(wceVar), 14);
                    x05 x05VarA = v05.a(al6.d, ia3Var, wceVar, 48);
                    int iHashCode = Long.hashCode(wceVar.T);
                    q2q q2qVarP = wceVar.p();
                    o7l o7lVarF = e78.F(wceVar, o7lVarV);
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
                    if (function2 == null) {
                        wceVar.F0(1494658924);
                        z = false;
                    } else {
                        z = false;
                        wceVar.F0(1494658925);
                        function2.invoke(wceVar, 0);
                    }
                    wceVar.w(z);
                    l7l l7lVar = l7l.b;
                    e78.d(wceVar, phw.g(l7lVar, 16.0f));
                    vlf vlfVar = vlf.u;
                    vlfVar.y(cpyVar, null, new uhy(3), null, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 1002);
                    if (cpyVar2 == null) {
                        wceVar.F0(1494940001);
                        wceVar.w(false);
                        z2 = false;
                    } else {
                        wceVar.F0(1494940002);
                        e78.d(wceVar, phw.g(l7lVar, 16.0f));
                        uhy uhyVar = new uhy(3);
                        mx8 mx8Var = zfx.a;
                        vlfVar.I(cpyVar2, null, uhyVar, o29.d, null, 0, 0, null, null, null, wceVar, 0, 0, 1010);
                        z2 = false;
                        wceVar.w(false);
                    }
                    if (function3 == null) {
                        wceVar.F0(1495239585);
                        wceVar.w(z2);
                    } else {
                        wceVar.F0(1495239586);
                        e78.d(wceVar, phw.g(l7lVar, 24.0f));
                        function3.invoke(wceVar, 0);
                        wceVar.w(z2);
                    }
                    if (function4 == null) {
                        wceVar.F0(1495356610);
                        wceVar.w(z2);
                    } else {
                        wceVar.F0(1495356611);
                        e78.d(wceVar, phw.g(l7lVar, 8.0f));
                        function4.invoke(wceVar, 0);
                        wceVar.w(z2);
                    }
                    if (function5 == null) {
                        wceVar.F0(1495471682);
                        wceVar.w(z2);
                    } else {
                        wceVar.F0(1495471683);
                        e78.d(wceVar, phw.g(l7lVar, 8.0f));
                        function5.invoke(wceVar, 0);
                        wceVar.w(z2);
                    }
                    wceVar.w(true);
                } else {
                    wceVar.w0();
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                a.c((jdf) obj9, (Function0) obj8, (v8f) obj7, (sbf) obj6, (Function1) obj5, (Function1) obj4, (Function1) obj3, (rk5) obj, p45.i0(521));
                break;
            case 4:
                ((Integer) obj2).getClass();
                tb20.k((kpf) obj9, (e1i) obj8, (Function0) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(385));
                break;
            case 5:
                ((Integer) obj2).getClass();
                ((evg) obj9).u((String) obj6, (String) obj5, (String) obj4, (String) obj8, (x8g) obj7, (cpy) obj3, (rk5) obj, p45.i0(1572865));
                break;
            case 6:
                ((Integer) obj2).getClass();
                cm60.p((gti) obj9, (Function0) obj8, (Function0) obj7, (Function0) obj6, (Function0) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                ((ftj) obj9).c((Function1) obj8, (Function1) obj7, (Set) obj5, (String) obj6, (Function2) obj4, (Function2) obj3, (rk5) obj, p45.i0(1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                szi.n((tfg) obj9, (x8g) obj8, (cpy) obj7, (Function0) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                b3j.e((uad) obj9, (Function0) obj8, (o7l) obj3, (rgm) obj7, (gh5) obj6, (gh5) obj5, (gh5) obj4, (rk5) obj, p45.i0(9));
                break;
            case 10:
                wpn wpnVar2 = (wpn) obj9;
                w5x w5xVar = (w5x) obj8;
                Function1 function1 = (Function1) obj7;
                Function0 function0 = (Function0) obj6;
                w5x w5xVar2 = (w5x) obj5;
                w5x w5xVar3 = (w5x) obj4;
                w5x w5xVar4 = (w5x) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    j42 j42Var = new j42(18.0f, true, new b31((byte) 25));
                    ia3 ia3Var2 = jy9.p;
                    l7l l7lVar2 = l7l.b;
                    o7l o7lVarE = phw.e(l7lVar2, 1.0f);
                    x05 x05VarA2 = v05.a(j42Var, ia3Var2, wceVar2, 54);
                    int iHashCode2 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP2 = wceVar2.p();
                    o7l o7lVarF2 = e78.F(wceVar2, o7lVarE);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar2);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, x05VarA2, ik5.g);
                    h7z.f(wceVar2, q2qVarP2, ik5.f);
                    h7z.b(wceVar2, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar2, ik5.k);
                    h7z.f(wceVar2, o7lVarF2, ik5.d);
                    aqn aqnVar = (aqn) w5xVar.getValue();
                    if (aqnVar == null) {
                        wceVar2.F0(-1371845982);
                        wceVar2.w(false);
                    } else if (aqnVar instanceof xpn) {
                        wceVar2.F0(-1372881165);
                        bpy bpyVar = new bpy(R.string.observation_logbook_welcome_identify_cta);
                        bpy bpyVar2 = new bpy(R.string.observation_logbook_welcome_identify_cta);
                        zfx.a.getClass();
                        mx8 mx8Var2 = mx8.a;
                        z4r z4rVar = new z4r(bpyVar, bpyVar2, gx8.j, false, true);
                        wceVar2.F0(-1372881165);
                        boolean zH = wceVar2.h(function1);
                        Object objO0 = wceVar2.o0();
                        if (zH || objO0 == pk5Var) {
                            objO0 = new qhm(function1, (byte) 26);
                            wceVar2.R0(objO0);
                        }
                        zfx.b.getClass();
                        zfj.e(z4rVar, (Function0) objO0, ut3.H0(l7lVar2, y29.G, 0.0f, 2), wceVar2, 0);
                        wceVar2.w(false);
                        Unit unit = Unit.a;
                        wceVar2.w(false);
                    } else if (aqnVar instanceof ypn) {
                        wceVar2.F0(-1372291607);
                        z4r z4rVar2 = new z4r(new bpy(R.string.observation_logbook_get_unlimited_scans_cta), new bpy(R.string.observation_logbook_get_unlimited_scans_cta), chj.S(((ypn) aqnVar).b), false, false);
                        wceVar2.F0(-1372291607);
                        boolean zH2 = wceVar2.h(function0);
                        Object objO1 = wceVar2.o0();
                        if (zH2 || objO1 == pk5Var) {
                            objO1 = new k6k(function0, (byte) 23);
                            wceVar2.R0(objO1);
                        }
                        zfx.b.getClass();
                        zfj.e(z4rVar2, (Function0) objO1, ut3.H0(l7lVar2, y29.G, 0.0f, 2), wceVar2, 0);
                        wceVar2.w(false);
                        Unit unit2 = Unit.a;
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(-1371845982);
                        wceVar2.w(false);
                    }
                    boolean z3 = ((Boolean) w5xVar2.getValue()).booleanValue() || ((u1o) w5xVar3.getValue()).c;
                    i1r i1rVar = (i1r) w5xVar4.getValue();
                    boolean zJ = wceVar2.j(wpnVar2);
                    Object objO2 = wceVar2.o0();
                    if (zJ || objO2 == pk5Var) {
                        wpnVar = wpnVar2;
                        hrm hrmVar = new hrm(0, wpnVar, wpn.class, "onRetryConnectionClicked", "onRetryConnectionClicked()V", 0, (byte) 18);
                        wceVar2.R0(hrmVar);
                        objO2 = hrmVar;
                    } else {
                        wpnVar = wpnVar2;
                    }
                    dfh dfhVar = (dfh) objO2;
                    if (!((u1o) w5xVar3.getValue()).b) {
                        dfhVar = null;
                    }
                    boolean zJ2 = wceVar2.j(wpnVar);
                    Object objO3 = wceVar2.o0();
                    if (zJ2 || objO3 == pk5Var) {
                        ijm ijmVar = new ijm(1, wpnVar, wpn.class, "onOfflineToastShown", "onOfflineToastShown(Z)V", 0, (byte) 29);
                        wceVar2.R0(ijmVar);
                        objO3 = ijmVar;
                    }
                    dfh dfhVar2 = (dfh) objO3;
                    Object objO4 = wceVar2.o0();
                    if (objO4 == pk5Var) {
                        objO4 = new c3n((byte) 17);
                        wceVar2.R0(objO4);
                    }
                    tsi.h(z3, (Function0) objO4, l7lVar2, false, i1rVar, (Function0) dfhVar, null, (Function1) dfhVar2, wceVar2, 432, 72);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                break;
            case 11:
                e1i e1iVar = (e1i) obj9;
                Function1 function6 = (Function1) obj8;
                hpf hpfVar = (hpf) obj7;
                y3e y3eVar = (y3e) obj6;
                Function2 function7 = (Function2) obj5;
                Function0 function8 = (Function0) obj4;
                Function0 function9 = (Function0) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    iyi.c(e1iVar, null, 0.0f, 0.0f, 0.0f, szr.K(1135162075, wceVar3, new fm(function6, hpfVar, y3eVar, function7, function8, function9, (byte) 19)), wceVar3, 1572864, 60);
                } else {
                    wceVar3.w0();
                }
                break;
            case 12:
                ((Integer) obj2).getClass();
                d8j.m((izp) obj9, (Function1) obj8, (Function0) obj7, (Function1) obj6, (Function2) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 13:
                ((Integer) obj2).getClass();
                mri.i((r4q) obj9, (Function0) obj8, (Function1) obj7, (Function1) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(9));
                break;
            case 14:
                ((Integer) obj2).getClass();
                isi.w((foq) obj9, (Function0) obj8, (Function0) obj7, (Function0) obj6, (o7l) obj3, (Function1) obj5, (Function1) obj4, (rk5) obj, p45.i0(1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                ((w2l) obj9).I0((xvq) obj8, (o7l) obj3, (h62) obj7, (Function2) obj6, (Function0) obj5, (Function0) obj4, (rk5) obj, p45.i0(513));
                break;
            case 16:
                ((Integer) obj2).getClass();
                lwi.v((c6x) obj9, (Function0) obj8, (Function1) obj7, (Function1) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 17:
                dol dolVar2 = (dol) obj9;
                dss dssVar = (dss) obj8;
                Function0 function10 = (Function0) obj7;
                el20 el20Var = (el20) obj6;
                Function2 function11 = (Function2) obj5;
                Function1 function12 = (Function1) obj4;
                Function0 function13 = (Function0) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    boolean zH3 = wceVar4.h(function10) | wceVar4.j(dolVar2) | wceVar4.j(el20Var) | wceVar4.h(function11) | wceVar4.h(function12) | wceVar4.h(function13);
                    Object objO5 = wceVar4.o0();
                    if (zH3 || objO5 == pk5Var) {
                        dolVar = dolVar2;
                        nw1Var = new nw1(function10, dolVar, el20Var, function11, function12, function13);
                        wceVar4.R0(nw1Var);
                    } else {
                        dolVar = dolVar2;
                        nw1Var = objO5;
                    }
                    p45.h(dolVar, dssVar, null, null, null, null, null, null, null, (Function1) nw1Var, wceVar4, 0, 2044);
                } else {
                    wceVar4.w0();
                }
                break;
            case 18:
                ((Integer) obj2).getClass();
                fti.u((dol) obj9, (r3t) obj8, (i5t) obj7, (Function1) obj6, (Function0) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(49));
                break;
            case 19:
                ((Integer) obj2).getClass();
                gfj.D((osu) obj9, (lse) obj8, (o7l) obj3, (pqu) obj7, (qqu) obj6, (jru) obj5, (e1i) obj4, (rk5) obj, p45.i0(393));
                break;
            case 20:
                ((Integer) obj2).getClass();
                iaj.h((acv) obj9, (Function1) obj8, (Function1) obj7, (Function1) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 21:
                fqw fqwVar = (fqw) obj9;
                fqw fqwVar2 = (fqw) obj8;
                pr4 pr4Var = (pr4) obj7;
                bls blsVar = (bls) obj6;
                bls blsVar2 = (bls) obj5;
                uhl uhlVar = (uhl) obj4;
                pr4 pr4Var2 = (pr4) obj3;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                float fFloatValue = ((Float) obj2).floatValue();
                if (zBooleanValue) {
                    fqwVar.h(fqwVar.g() + fFloatValue);
                    fqwVar2.h(rjw.c(pr4Var2, blsVar, blsVar2, ((Number) pr4Var.l()).floatValue()));
                    float fG = fqwVar2.g();
                    or4Var = new or4(ixr.c(fqwVar.g(), blsVar.b, fG), fG);
                } else {
                    fqwVar2.h(fqwVar2.g() + fFloatValue);
                    fqwVar.h(rjw.c(pr4Var2, blsVar, blsVar2, ((Number) pr4Var.f()).floatValue()));
                    float fG2 = fqwVar.g();
                    or4Var = new or4(fG2, ixr.c(fqwVar2.g(), fG2, blsVar2.b));
                }
                Function1 function14 = (Function1) uhlVar.getValue();
                float f = blsVar.b;
                float f2 = blsVar2.b;
                float fFloatValue2 = ((Number) pr4Var2.f()).floatValue();
                float fFloatValue3 = ((Number) pr4Var2.l()).floatValue();
                function14.invoke(new or4(rjw.k(f, f2, or4Var.b, fFloatValue2, fFloatValue3), rjw.k(f, f2, or4Var.c, fFloatValue2, fFloatValue3)));
                break;
            case 22:
                ((Integer) obj2).getClass();
                egj.L((b7y) obj9, (Function0) obj8, (Function2) obj7, (Function1) obj6, (o7l) obj3, (Function1) obj5, (y3e) obj4, (rk5) obj, p45.i0(24577));
                break;
            case 23:
                ((Integer) obj2).getClass();
                pgj.t((b7y) obj9, (ycd) obj8, (Function1) obj7, (Function1) obj6, (Function1) obj5, (y3e) obj4, (Function2) obj3, (rk5) obj, p45.i0(1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                mri.u((tfg) obj9, (Function1) obj8, (tfg) obj7, (Function1) obj5, (String) obj6, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                o7l o7lVar2 = (o7l) obj3;
                d020 d020Var = (d020) obj9;
                Function0 function15 = (Function0) obj8;
                Function0 function16 = (Function0) obj7;
                Function0 function17 = (Function0) obj6;
                Function0 function18 = (Function0) obj5;
                Function0 function19 = (Function0) obj4;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    zfx.b.getClass();
                    j42 j42Var2 = new j42(y29.G, true, new b31((byte) 25));
                    o7l o7lVarN = yg8.n(phw.d(o7lVar2, 1.0f), py8.d.d(wceVar5), bb20.k);
                    boolean zJ3 = wceVar5.j(d020Var) | wceVar5.h(function15) | wceVar5.h(function16) | wceVar5.h(function17) | wceVar5.h(function18) | wceVar5.h(function19);
                    Object objO6 = wceVar5.o0();
                    if (zJ3 || objO6 == pk5Var) {
                        objO6 = new nw1(d020Var, function15, function16, function17, function18, function19, (byte) 14);
                        wceVar5.R0(objO6);
                    }
                    p45.d(o7lVarN, null, null, j42Var2, null, null, false, null, (Function1) objO6, wceVar5, 0, 494);
                } else {
                    wceVar5.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                iaj.N((cpy) obj9, (cpy) obj8, (cpy) obj7, (cpy) obj6, (cpy) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ yf(o7l o7lVar, Object obj, Object obj2, Object obj3, b4e b4eVar, b4e b4eVar2, b4e b4eVar3, byte b) {
        this.b = b;
        this.c = o7lVar;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = b4eVar;
        this.h = b4eVar2;
        this.i = b4eVar3;
    }

    public /* synthetic */ yf(apy apyVar, String str, apy apyVar2, String str2, apy apyVar3, String str3, o7l o7lVar, int i) {
        this.b = (byte) 0;
        this.d = apyVar;
        this.g = str;
        this.e = apyVar2;
        this.h = str2;
        this.f = apyVar3;
        this.i = str3;
        this.c = o7lVar;
    }

    public /* synthetic */ yf(Object obj, Object obj2, o7l o7lVar, Object obj3, Object obj4, Object obj5, Object obj6, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = o7lVar;
        this.f = obj3;
        this.g = obj4;
        this.h = obj5;
        this.i = obj6;
    }

    public /* synthetic */ yf(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, b4e b4eVar, Object obj6, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
        this.h = obj5;
        this.i = b4eVar;
        this.c = obj6;
    }

    public /* synthetic */ yf(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
        this.h = obj5;
        this.i = obj6;
        this.c = obj7;
    }

    public /* synthetic */ yf(Object obj, Function0 function0, b4e b4eVar, b4e b4eVar2, o7l o7lVar, Function1 function1, b4e b4eVar3, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = function0;
        this.f = b4eVar;
        this.g = b4eVar2;
        this.c = o7lVar;
        this.h = function1;
        this.i = b4eVar3;
    }

    public /* synthetic */ yf(Object obj, Function1 function1, Object obj2, Object obj3, String str, b4e b4eVar, Object obj4, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = function1;
        this.f = obj2;
        this.h = obj3;
        this.g = str;
        this.i = b4eVar;
        this.c = obj4;
    }
}
