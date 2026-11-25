package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k4m implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ k4m(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v21, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v2, types: [vlf] */
    /* JADX WARN: Type inference failed for: r15v12, types: [hz8, tfx] */
    /* JADX WARN: Type inference failed for: r1v44, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r28v0 */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r3v43, types: [tfx, x09] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        vok vokVar;
        ?? r28;
        wa1 wa1Var;
        uoy uoyVarE;
        boolean z;
        double dJ;
        int i;
        byte b = this.b;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                swi.c((zhl) obj4, (gh5) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 1:
                k330 k330Var = (k330) obj4;
                NavigatorComposeFragment navigatorComposeFragment = (NavigatorComposeFragment) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zJ = wceVar.j(navigatorComposeFragment);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new n7m(navigatorComposeFragment, (byte) 28);
                        wceVar.R0(objO0);
                    }
                    f6j.y(k330Var, (Function0) objO0, null, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                r2j.i((d17) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 3:
                uhs uhsVar = (uhs) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                uhsVar.getClass();
                ((aum) obj4).R(new w3m(uhsVar, !zBooleanValue));
                ((s6m) ((t6m) obj3)).e(uhsVar);
                return Unit.a;
            case 4:
                boq boqVar = (boq) obj4;
                w5x w5xVar = (w5x) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    foq foqVar = (foq) w5xVar.getValue();
                    boolean zJ2 = wceVar2.j(boqVar);
                    Object objO1 = wceVar2.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new gv1(boqVar, (byte) 2);
                        wceVar2.R0(objO1);
                    }
                    Function0 function0 = (Function0) objO1;
                    boolean zJ3 = wceVar2.j(boqVar);
                    Object objO2 = wceVar2.o0();
                    if (zJ3 || objO2 == pk5Var) {
                        objO2 = new gv1(boqVar, (byte) 3);
                        wceVar2.R0(objO2);
                    }
                    Function0 function1 = (Function0) objO2;
                    boolean zJ4 = wceVar2.j(boqVar);
                    Object objO3 = wceVar2.o0();
                    if (zJ4 || objO3 == pk5Var) {
                        tam tamVar = new tam(0, boqVar, boq.class, "onPhotoClick", "onPhotoClick()V", 0, (byte) 16);
                        wceVar2.R0(tamVar);
                        objO3 = tamVar;
                    }
                    Function0 function2 = (Function0) ((dfh) objO3);
                    boolean zJ5 = wceVar2.j(boqVar);
                    Object objO4 = wceVar2.o0();
                    if (zJ5 || objO4 == pk5Var) {
                        hsk hskVar = new hsk(1, boqVar, boq.class, "onAttributionClick", "onAttributionClick(Ljava/lang/String;)V", 0, (byte) 28);
                        wceVar2.R0(hskVar);
                        objO4 = hskVar;
                    }
                    isi.w(foqVar, function0, function1, function2, null, (Function1) ((dfh) objO4), null, wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 5:
                npm npmVar = (npm) obj4;
                t6m t6mVar = (t6m) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    o7l o7lVarH0 = ut3.H0(phw.e(l7lVar, 1.0f), y29.G, 0.0f, 2);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar3.T);
                    q2q q2qVarP = wceVar3.p();
                    o7l o7lVarF = e78.F(wceVar3, o7lVarH0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, mokVarC, ik5.g);
                    h7z.f(wceVar3, q2qVarP, ik5.f);
                    h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar3, ik5.k);
                    h7z.f(wceVar3, o7lVarF, ik5.d);
                    tfg tfgVar = npmVar.d;
                    tfg tfgVar2 = tfgVar.b.size() >= 2 ? tfgVar : null;
                    if (tfgVar2 == null) {
                        wceVar3.F0(-1154321916);
                        wceVar3.w(false);
                    } else {
                        List list = tfgVar2.b;
                        wceVar3.F0(-1154321915);
                        o7l o7lVarO = o41.O(l7lVar);
                        vpm vpmVar = (vpm) list.get(0);
                        vpm vpmVar2 = (vpm) list.get(1);
                        boolean zJ6 = wceVar3.j(t6mVar);
                        Object objO5 = wceVar3.o0();
                        if (zJ6 || objO5 == pk5Var) {
                            objO5 = new pam(t6mVar, (byte) 6);
                            wceVar3.R0(objO5);
                        }
                        cqm.c(vpmVar, vpmVar2, (Function0) objO5, o7lVarO, wceVar3, 0);
                        wceVar3.w(false);
                    }
                    wceVar3.w(true);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                iaj.K((vie) obj4, (vie) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                iaj.t((tfg) obj4, (Integer) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 8:
                plm plmVar = (plm) obj4;
                uhl uhlVar = (uhl) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (!wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    wceVar4.w0();
                } else if (((qlm) uhlVar.getValue()).b(xkm.UserPoint)) {
                    wceVar4.F0(-156065415);
                    e0t e0tVar = e0t.d;
                    vie vieVar = ((qlm) uhlVar.getValue()).e;
                    x6d x6dVar = alm.a;
                    Object objO6 = wceVar4.o0();
                    if (objO6 == pk5Var) {
                        objO6 = new i1m((byte) 15);
                        wceVar4.R0(objO6);
                    }
                    Function1 function3 = (Function1) objO6;
                    boolean zJ7 = wceVar4.j(plmVar);
                    Object objO7 = wceVar4.o0();
                    if (zJ7 || objO7 == pk5Var) {
                        objO7 = new qyj(plmVar, (byte) 23);
                        wceVar4.R0(objO7);
                    }
                    e0tVar.o(vieVar, x6dVar, function3, null, (Function1) objO7, null, null, false, wceVar4, 384, 488);
                    wceVar4.w(false);
                } else {
                    wceVar4.F0(-155729065);
                    wceVar4.w(false);
                }
                return Unit.a;
            case 9:
                aum aumVar = (aum) obj4;
                w5x w5xVar2 = (w5x) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    d17 d17Var = (d17) w5xVar2.getValue();
                    boolean zJ8 = wceVar5.j(aumVar);
                    Object objO8 = wceVar5.o0();
                    if (zJ8 || objO8 == pk5Var) {
                        ijm ijmVar = new ijm(1, aumVar, aum.class, "receiveMessage", "receiveMessage(Lcom/qazaqtour/navigator/statecontainer/NavigatorMessageHandler$Message;)V", 0, (byte) 4);
                        wceVar5.R0(ijmVar);
                        objO8 = ijmVar;
                    }
                    r2j.i(d17Var, (Function1) ((dfh) objO8), wceVar5, 0);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 10:
                t2a t2aVar = (t2a) obj4;
                n3l n3lVar = (n3l) obj3;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                ?? r13 = vlf.u;
                ?? r1 = (wce) rk5Var6;
                if (r1.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    o7l o7lVarV0 = ut3.V0(l7lVar, czg.Max);
                    x05 x05VarA = v05.a(al6.d, jy9.o, r1, 0);
                    int iHashCode2 = Long.hashCode(r1.T);
                    q2q q2qVarP2 = r1.p();
                    o7l o7lVarF2 = e78.F(r1, o7lVarV0);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    r1.J0();
                    if (r1.S) {
                        r1.o(vuhVar2);
                    } else {
                        r1.U0();
                    }
                    wa1 wa1Var2 = ik5.g;
                    h7z.f(r1, x05VarA, wa1Var2);
                    wa1 wa1Var3 = ik5.f;
                    h7z.f(r1, q2qVarP2, wa1Var3);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    wa1 wa1Var4 = ik5.j;
                    h7z.b(r1, numValueOf, wa1Var4);
                    qa0 qa0Var = ik5.k;
                    h7z.e(r1, qa0Var);
                    wa1 wa1Var5 = ik5.d;
                    h7z.f(r1, o7lVarF2, wa1Var5);
                    DecimalFormat decimalFormat = w0a.a;
                    vok vokVar2 = t2aVar.d;
                    if (n3lVar != null) {
                        vokVar = vokVar2;
                        r28 = 0;
                        double dAbs = Math.abs(t2aVar.a - n3lVar.a);
                        int[] iArr = v0a.a;
                        int i2 = iArr[vokVar.ordinal()];
                        if (i2 != 1) {
                            if (i2 == 2) {
                                dJ = n3l.i(dAbs);
                            } else {
                                k530.a();
                            }
                            return null;
                        }
                        dJ = n3l.j(dAbs);
                        float f = (float) dJ;
                        int i3 = iArr[vokVar.ordinal()];
                        if (i3 == 1) {
                            i = R.string.nav_elevation_scrub_indicator_distance_from_you_miles;
                        } else {
                            if (i3 != 2) {
                                k530.a();
                                return null;
                            }
                            i = R.string.nav_elevation_scrub_indicator_distance_from_you_kilometers;
                        }
                        String str = w0a.a.format(Float.valueOf(f));
                        str.getClass();
                        uoyVarE = dpy.e(i, new apy(str));
                        wa1Var = wa1Var4;
                    } else {
                        vokVar = vokVar2;
                        r28 = 0;
                        wa1Var = wa1Var4;
                        uoyVarE = null;
                    }
                    vok vokVar3 = vokVar;
                    uoy uoyVarB = w0a.b(t2aVar.g, vokVar3);
                    uoy uoyVarC = w0a.c(t2aVar.h, vokVar3);
                    cpy[] cpyVarArr = new cpy[1];
                    cpyVarArr[r28] = dpy.f(String.valueOf((int) t2aVar.c));
                    uoy uoyVarE2 = dpy.e(R.string.nav_elevation_scrub_indicator_grade, cpyVarArr);
                    if (uoyVarE == null) {
                        r1.F0(853688205);
                        ?? r12 = r28;
                        r1.w(r12);
                        z = r12 == true ? 1 : 0;
                    } else {
                        r1.F0(853688206);
                        viy viyVar = viy.Size100;
                        mx8 mx8Var = zfx.a;
                        r13.J(uoyVarE, null, null, o29.d, viyVar, 0, 0, null, Boolean.TRUE, tbi.a(tbi.d), r1, 100687872, 230);
                        z = false;
                        rj3.a(yg8.n(phw.e(phw.g(ut3.H0(l7lVar, 0.0f, 4.0f, 1), 1.0f), 1.0f), hz8.d.d(r1), bb20.k), r1, 0);
                        Unit unit = Unit.a;
                        r1.w(false);
                    }
                    ohy ohyVar = t2aVar.f;
                    if (ohyVar == null) {
                        r1.F0(854462368);
                        r1.w(z);
                    } else {
                        r1.F0(854462369);
                        idu iduVarA = hdu.a(new j42(2.5f, true, new b31((byte) 25)), jy9.m, r1, 54);
                        int iHashCode3 = Long.hashCode(r1.T);
                        q2q q2qVarP3 = r1.p();
                        o7l o7lVarF3 = e78.F(r1, l7lVar);
                        r1.J0();
                        if (r1.S) {
                            r1.o(vuhVar2);
                        } else {
                            r1.U0();
                        }
                        h7z.f(r1, iduVarA, wa1Var2);
                        h7z.f(r1, q2qVarP3, wa1Var3);
                        u.A(iHashCode3, r1, wa1Var, r1, qa0Var);
                        h7z.f(r1, o7lVarF3, wa1Var5);
                        zfx.b.getClass();
                        o7l o7lVarN = phw.n(l7lVar, y29.D);
                        long jD = x09.d.d(r1);
                        float f2 = y29.k;
                        rj3.a(yg8.n(uq50.m(o7lVarN, 1.0f, jD, pwt.b(f2)), ohyVar.a, pwt.b(f2)), r1, 0);
                        r13.J(ohyVar.b, null, null, l29.d, viy.Size100, 0, 0, null, Boolean.TRUE, tbi.a(tbi.d), r1, 100687872, 230);
                        r1.w(true);
                        Unit unit2 = Unit.a;
                        r1.w(false);
                    }
                    viy viyVar2 = viy.Size100;
                    mx8 mx8Var2 = zfx.a;
                    l29 l29Var = l29.d;
                    tbi tbiVar = tbi.d;
                    tbi tbiVarA = tbi.a(tbiVar);
                    Boolean bool = Boolean.TRUE;
                    r13.J(uoyVarB, null, null, l29Var, viyVar2, 0, 0, null, bool, tbiVarA, r1, 100687872, 230);
                    r13.J(uoyVarC, null, null, l29Var, viyVar2, 0, 0, null, bool, tbi.a(tbiVar), r1, 100687872, 230);
                    r13.J(uoyVarE2, null, null, l29Var, viyVar2, 0, 0, null, bool, tbi.a(tbiVar), r1, 100687872, 230);
                    r1.w(true);
                } else {
                    r1.w0();
                }
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                ((hqm) obj4).e((drm) obj3, (rk5) obj, p45.i0(57));
                return Unit.a;
            case 12:
                pu20 pu20Var = (pu20) obj4;
                a9m a9mVar = (a9m) obj3;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var7;
                if (wceVar6.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    o7l o7lVarC = cpm.c(phw.e(l7lVar, 1.0f), wceVar6);
                    x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar6, 0);
                    int iHashCode4 = Long.hashCode(wceVar6.T);
                    q2q q2qVarP4 = wceVar6.p();
                    o7l o7lVarF4 = e78.F(wceVar6, o7lVarC);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar6.J0();
                    if (wceVar6.S) {
                        wceVar6.o(vuhVar3);
                    } else {
                        wceVar6.U0();
                    }
                    h7z.f(wceVar6, x05VarA2, ik5.g);
                    h7z.f(wceVar6, q2qVarP4, ik5.f);
                    h7z.b(wceVar6, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar6, ik5.k);
                    h7z.f(wceVar6, o7lVarF4, ik5.d);
                    mu20.g(pu20Var, a9mVar, null, wceVar6, 0);
                    mu20.f(pu20Var, a9mVar, null, wceVar6, 0);
                    wceVar6.w(true);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 13:
                wr20 wr20Var = (wr20) obj4;
                a9m a9mVar2 = (a9m) obj3;
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var8;
                if (wceVar7.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    o7l o7lVarV = szr.V(cpm.c(phw.e(l7lVar, 1.0f), wceVar7), szr.L(wceVar7), 14);
                    x05 x05VarA3 = v05.a(al6.d, jy9.o, wceVar7, 0);
                    int iHashCode5 = Long.hashCode(wceVar7.T);
                    q2q q2qVarP5 = wceVar7.p();
                    o7l o7lVarF5 = e78.F(wceVar7, o7lVarV);
                    jk5.j0.getClass();
                    vuh vuhVar4 = ik5.b;
                    wceVar7.J0();
                    if (wceVar7.S) {
                        wceVar7.o(vuhVar4);
                    } else {
                        wceVar7.U0();
                    }
                    h7z.f(wceVar7, x05VarA3, ik5.g);
                    h7z.f(wceVar7, q2qVarP5, ik5.f);
                    h7z.b(wceVar7, Integer.valueOf(iHashCode5), ik5.j);
                    h7z.e(wceVar7, ik5.k);
                    h7z.f(wceVar7, o7lVarF5, ik5.d);
                    qri.G(wr20Var, a9mVar2, null, wceVar7, 0);
                    qri.F(wr20Var, a9mVar2, null, wceVar7, 0);
                    wceVar7.w(true);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 14:
                ((Integer) obj2).getClass();
                uhj.h((jpo) obj4, (Function1) obj3, (rk5) obj, p45.i0(57));
                return Unit.a;
            case 15:
                ((Integer) obj2).getClass();
                rwm.a((lxm) obj4, (gh5) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 16:
                ((Integer) obj2).getClass();
                ((bzm) obj4).e((k0n) obj3, (rk5) obj, p45.i0(57));
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                fti.a((bfo) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                ((ss4) obj4).l((uhl) obj3, (rk5) obj, p45.i0(55));
                return Unit.a;
            case 19:
                ((Integer) obj2).getClass();
                gfj.e((vun) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                egj.z((yon) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                ((rxn) obj4).e((myn) obj3, (rk5) obj, p45.i0(57));
                return Unit.a;
            case 22:
                ((Integer) obj2).getClass();
                isi.c((hyn) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                ((chg) obj4).n((aws) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 24:
                ((Integer) obj2).getClass();
                swi.d((a1o) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                s2j.k((mvo) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                f6j.m((x8g) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                tho.b((ArrayList) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                baj.m((List) obj4, (zko) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                baj.E((w1t) obj4, (zko) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ k4m(Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
