package defpackage;

import android.content.Context;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.guides.GuideActivity;
import com.alltrails.guides.ui.a;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zfc implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zfc(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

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
        vuh vuhVar;
        wce wceVar;
        boolean z;
        ofj ofjVar;
        wce wceVar2;
        int i;
        byte b = this.b;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                e250.n((agc) obj5, (onx) obj4, (List) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                Function0 function0 = (Function0) obj5;
                Function1 function1 = (Function1) obj4;
                Function0 function2 = (Function0) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var;
                if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar3, 0);
                    int iHashCode = Long.hashCode(wceVar3.T);
                    q2q q2qVarP = wceVar3.p();
                    o7l o7lVarF = e78.F(wceVar3, o7lVarE);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar2);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, x05VarA, ik5.g);
                    h7z.f(wceVar3, q2qVarP, ik5.f);
                    h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar3, ik5.k);
                    h7z.f(wceVar3, o7lVarF, ik5.d);
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    float f = y29.G;
                    si3.p(ut3.J0(o7lVarE2, f, f, f, 0.0f, 8), wceVar3, 0);
                    si3.j(ut3.J0(phw.e(l7lVar, 1.0f), f, f, f, 0.0f, 8), wceVar3, 0);
                    boolean zH = wceVar3.h(function0) | wceVar3.h(function1);
                    Object objO0 = wceVar3.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new p07(function0, function1, (byte) 2);
                        wceVar3.R0(objO0);
                    }
                    Function0 function3 = (Function0) objO0;
                    boolean zH2 = wceVar3.h(function2) | wceVar3.h(function1);
                    Object objO1 = wceVar3.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new p07(function2, function1, (byte) 3);
                        wceVar3.R0(objO1);
                    }
                    si3.k(function3, (Function0) objO1, ut3.I0(phw.e(l7lVar, 1.0f), f, f, f, y29.H), wceVar3, 0);
                    wceVar3.w(true);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 2:
                GuideActivity guideActivity = (GuideActivity) obj5;
                w5x w5xVar = (w5x) obj4;
                w5x w5xVar2 = (w5x) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i2 = GuideActivity.C;
                wce wceVar4 = (wce) rk5Var2;
                if (wceVar4.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    jdf jdfVar = (jdf) w5xVar.getValue();
                    boolean zJ = wceVar4.j(guideActivity);
                    Object objO2 = wceVar4.o0();
                    if (zJ || objO2 == pk5Var) {
                        q2e q2eVar = new q2e(0, guideActivity, GuideActivity.class, "backButtonCallback", "backButtonCallback()V", 0, (byte) 9);
                        wceVar4.R0(q2eVar);
                        objO2 = q2eVar;
                    }
                    Function0 function4 = (Function0) ((dfh) objO2);
                    idf idfVarH = guideActivity.H();
                    sbf sbfVar = (sbf) w5xVar2.getValue();
                    idf idfVarH2 = guideActivity.H();
                    boolean zJ2 = wceVar4.j(idfVarH2);
                    Object objO3 = wceVar4.o0();
                    if (zJ2 || objO3 == pk5Var) {
                        objO3 = new rud(1, idfVarH2, idf.class, "setScrollState", "setScrollState(Lcom/alltrails/guides/ui/GuideScrollState;)V", 0, (byte) 21);
                        wceVar4.R0(objO3);
                    }
                    Function1 function5 = (Function1) ((dfh) objO3);
                    idf idfVarH3 = guideActivity.H();
                    boolean zJ3 = wceVar4.j(idfVarH3);
                    Object objO4 = wceVar4.o0();
                    if (zJ3 || objO4 == pk5Var) {
                        objO4 = new rud(1, idfVarH3, idf.class, "logGuidePageAnalyticsEvent", "logGuidePageAnalyticsEvent(Lcom/alltrails/guides/ui/analytics/GuidePageAnalyticsContext;)V", 0, (byte) 22);
                        wceVar4.R0(objO4);
                    }
                    Function1 function6 = (Function1) ((dfh) objO4);
                    idf idfVarH4 = guideActivity.H();
                    boolean zJ4 = wceVar4.j(idfVarH4);
                    Object objO5 = wceVar4.o0();
                    if (zJ4 || objO5 == pk5Var) {
                        objO5 = new rud(1, idfVarH4, idf.class, "onGuideSectionItemViewed", "onGuideSectionItemViewed(Ljava/util/List;)V", 0, (byte) 23);
                        wceVar4.R0(objO5);
                    }
                    a.c(jdfVar, function4, idfVarH, sbfVar, function5, function6, (Function1) ((dfh) objO5), wceVar4, 520);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                e250.t((o7l) obj5, (Function0) obj4, (w8g) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                ta20.k((dgf) obj5, (c4e) obj4, (o7l) obj3, (rk5) obj, p45.i0(385));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                cd2.o((q3c) obj5, (k7w) obj4, (e1i) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                k4q.r((cpy) obj5, (xfx) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                mwr.q((lsf) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 8:
                ((Integer) obj2).getClass();
                mwr.y((String) obj5, (String) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                ((e0t) obj5).r((f8g) obj4, (o7l) obj3, (rk5) obj, p45.i0(385));
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                si3.q((String) obj5, (gh5) obj4, (gh5) obj3, (rk5) obj, p45.i0(433));
                return Unit.a;
            case 11:
                ((Integer) obj2).getClass();
                z0v.q((eqg) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 12:
                String str = (String) obj5;
                uhl uhlVar = (uhl) obj4;
                String str2 = (String) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                ka3 ka3Var = jy9.g;
                wce wceVar5 = (wce) rk5Var3;
                if (wceVar5.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    ka3 ka3Var2 = jy9.c;
                    mok mokVarC = rj3.c(ka3Var2, false);
                    int iHashCode2 = Long.hashCode(wceVar5.T);
                    q2q q2qVarP2 = wceVar5.p();
                    o7l o7lVarF2 = e78.F(wceVar5, o7lVarD);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar5.J0();
                    if (wceVar5.S) {
                        wceVar5.o(vuhVar3);
                    } else {
                        wceVar5.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar5, mokVarC, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar5, q2qVarP2, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar5, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar5, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar5, o7lVarF2, wa1Var4);
                    fk3 fk3Var = fk3.a;
                    if (str == null) {
                        wceVar5.F0(-1371474800);
                        wceVar5.w(false);
                        wceVar = wceVar5;
                        vuhVar = vuhVar3;
                    } else {
                        wceVar5.F0(-1371474799);
                        bx9 bx9Var = AndroidCompositionLocals_androidKt.b;
                        pcg pcgVar = new pcg((Context) wceVar5.n(bx9Var));
                        pcgVar.c = str;
                        pcgVar.g = str;
                        eu3 eu3Var = eu3.ENABLED;
                        pcgVar.o = eu3Var;
                        rcg rcgVarA = pcgVar.a();
                        String strD0 = uq50.d0(wceVar5, R.string.photo_content_description);
                        yh6 yh6Var = ofj.g;
                        o7l o7lVarB = fk3Var.b(l7lVar);
                        boolean zH3 = wceVar5.h(uhlVar);
                        Object objO6 = wceVar5.o0();
                        if (zH3 || objO6 == pk5Var) {
                            objO6 = new edc(uhlVar, (byte) 8);
                            wceVar5.R0(objO6);
                        }
                        vuhVar = vuhVar3;
                        p45.c(rcgVarA, strD0, o7lVarB, (Function1) objO6, yh6Var, wceVar5, 1572864, 4008);
                        wceVar = wceVar5;
                        if (str2 == null) {
                            wceVar.F0(-1281063593);
                            z = false;
                            wceVar.w(false);
                        } else {
                            wceVar.F0(-1281063592);
                            pcg pcgVar2 = new pcg((Context) wceVar.n(bx9Var));
                            pcgVar2.c = str2;
                            pcgVar2.g = str2;
                            pcgVar2.o = eu3Var;
                            p45.c(pcgVar2.a(), null, fk3Var.a(phw.n(l7lVar, 224.0f), ka3Var), null, ofj.h, wceVar, 1572912, 4024);
                            z = false;
                            wceVar.w(false);
                            Unit unit = Unit.a;
                        }
                        wceVar.w(z);
                    }
                    int i3 = apg.a[((yof) uhlVar.getValue()).ordinal()];
                    boolean z2 = true;
                    if (i3 == 1) {
                        wceVar.F0(-459840495);
                        bx9 bx9Var2 = biw.a;
                        jy9.G.G(0, wceVar, fk3Var.b(l7lVar), false);
                        wceVar.w(false);
                    } else if (i3 == 2) {
                        wceVar.F0(-459835863);
                        o7l o7lVarB2 = fk3Var.b(l7lVar);
                        mx8 mx8Var = zfx.a;
                        o7l o7lVarN = yg8.n(o7lVarB2, vy8.d.d(wceVar), bb20.k);
                        mok mokVarC2 = rj3.c(ka3Var2, false);
                        int iHashCode3 = Long.hashCode(wceVar.T);
                        q2q q2qVarP3 = wceVar.p();
                        o7l o7lVarF3 = e78.F(wceVar, o7lVarN);
                        wceVar.J0();
                        if (wceVar.S) {
                            wceVar.o(vuhVar);
                        } else {
                            wceVar.U0();
                        }
                        h7z.f(wceVar, mokVarC2, wa1Var);
                        h7z.f(wceVar, q2qVarP3, wa1Var2);
                        u.A(iHashCode3, wceVar, wa1Var3, wceVar, qa0Var);
                        h7z.f(wceVar, o7lVarF3, wa1Var4);
                        ofj ofjVar2 = ofj.p;
                        zfx.a.getClass();
                        mx8 mx8Var2 = mx8.a;
                        ofjVar2.r(ex8.n, uq50.d0(wceVar, R.string.no_photos_content_description), fk3Var.a(l7lVar, ka3Var), m8g.ExtraLarge, wceVar, 3072, 16);
                        z2 = true;
                        wceVar.w(true);
                        wceVar.w(false);
                    } else {
                        if (i3 != 3) {
                            throw yjx.p(wceVar, -459842525, false);
                        }
                        wceVar.F0(-459816127);
                        wceVar.w(false);
                        z2 = true;
                    }
                    wceVar.w(z2);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 13:
                xrg xrgVar = (xrg) obj5;
                pog pogVar = (pog) obj4;
                o7l o7lVar = (o7l) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var4;
                if (wceVar6.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    e3o e3oVar = e3o.u;
                    bpy bpyVar = new bpy(((trg) xrgVar).a);
                    c39 c39Var = c39.SHORT;
                    boolean zJ5 = wceVar6.j(pogVar);
                    Object objO7 = wceVar6.o0();
                    if (zJ5 || objO7 == pk5Var) {
                        sog sogVar = new sog(0, pogVar, pog.class, "onDismissToast", "onDismissToast()V", 0, (byte) 5);
                        wceVar6.R0(sogVar);
                        objO7 = sogVar;
                    }
                    e3oVar.g(bpyVar, (Function0) ((dfh) objO7), o7lVar, c39Var, null, null, null, null, null, null, null, false, wceVar6, 3072, 0, 4080);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 14:
                eqh eqhVar = (eqh) obj5;
                tj2 tj2Var = (tj2) obj4;
                w5x w5xVar3 = (w5x) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var5;
                if (wceVar7.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    tfg tfgVar = ((fqh) w5xVar3.getValue()).a;
                    bpy bpyVar2 = new bpy(R.string.landmark_lens_share_photo_title);
                    zfx.a.getClass();
                    mx8 mx8Var3 = mx8.a;
                    k3w k3wVar = new k3w(new tjf(bpyVar2, null, new qjf(new bpy(R.string.landmark_lens_button_close_content_description), new bpy(R.string.landmark_lens_button_close_click_label))), tfgVar, 0, 0, 0.0f, 252);
                    boolean zJ6 = wceVar7.j(eqhVar);
                    Object objO8 = wceVar7.o0();
                    if (zJ6 || objO8 == pk5Var) {
                        xef xefVar = new xef(1, eqhVar, eqh.class, "onShareItemClick", "onShareItemClick(Lcom/alltrails/infra/file/sharing/ui/model/ShareDestination;)V", 0, (byte) 19);
                        wceVar7.R0(xefVar);
                        objO8 = xefVar;
                    }
                    u2j.p(k3wVar, (Function1) ((dfh) objO8), null, false, tj2Var, null, szr.K(-1242690370, wceVar7, new cqh(w5xVar3, (byte) 0)), wceVar7, 1572864, 44);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 15:
                ((Integer) obj2).getClass();
                tb20.o((q0k) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 16:
                ((Integer) obj2).getClass();
                hj30.r((ith) obj5, (o7l) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                ((d3i) obj5).a((jk8) obj4, (o7l) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 18:
                ((Integer) obj2).getClass();
                ((d3i) obj5).a((jk8) obj4, (o7l) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 19:
                ((Integer) obj2).getClass();
                d0f.h((j7i) obj5, (l8i) obj4, (Function0) obj3, (rk5) obj, p45.i0(7));
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                yei.a((bfi) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                u8o.o((efi) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 22:
                ((Integer) obj2).getClass();
                nat.t((wm9) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                ((chg) obj5).q((xji) obj4, (fj) obj3, (rk5) obj, p45.i0(393));
                return Unit.a;
            case 24:
                w5x w5xVar4 = (w5x) obj5;
                uhl uhlVar2 = (uhl) obj4;
                w5x w5xVar5 = (w5x) obj3;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var6;
                if (wceVar8.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    zel zelVar = ((zi) w5xVar4.getValue()).f;
                    if (zelVar.c) {
                        wceVar8.F0(367053737);
                        psg.n(zelVar.a, ((mek) uhlVar2.getValue()).f.a.isSatelliteLayer(), null, wceVar8, 0);
                        wceVar8.w(false);
                    } else {
                        wceVar8.F0(367296870);
                        wceVar8.w(false);
                    }
                    s7j.q(((puq) w5xVar5.getValue()).a, ((puq) w5xVar5.getValue()).c, null, false, null, new duh(new gf30(8.0d), 1), wceVar8, 199680, 20);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                tb20.r((vli) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                cb60.j((vli) obj5, (Function1) obj4, (Function0) obj3, (rk5) obj, p45.i0(385));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ((Integer) obj2).getClass();
                cb60.k((vli) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                gti gtiVar = (gti) obj5;
                Function0 function7 = (Function0) obj4;
                Function0 function8 = (Function0) obj3;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar9 = (wce) rk5Var7;
                if (wceVar9.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    wq60.l(gtiVar.b, function7, null, function8, wceVar9, 0, 4);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            default:
                e19 e19Var = e19.d;
                bti btiVar = (bti) obj5;
                Function0 function9 = (Function0) obj4;
                Function0 function10 = (Function0) obj3;
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                ofj ofjVar3 = ofj.p;
                wce wceVar10 = (wce) rk5Var8;
                if (wceVar10.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    l7l l7lVar2 = l7l.b;
                    o7l o7lVarF0 = ut3.F0(phw.v(phw.e(l7lVar2, 1.0f), 3), 16.0f);
                    g42 g42Var = al6.d;
                    ia3 ia3Var = jy9.o;
                    x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar10, 0);
                    int iHashCode4 = Long.hashCode(wceVar10.T);
                    q2q q2qVarP4 = wceVar10.p();
                    o7l o7lVarF4 = e78.F(wceVar10, o7lVarF0);
                    jk5.j0.getClass();
                    vuh vuhVar4 = ik5.b;
                    wceVar10.J0();
                    if (wceVar10.S) {
                        wceVar10.o(vuhVar4);
                    } else {
                        wceVar10.U0();
                    }
                    wa1 wa1Var5 = ik5.g;
                    h7z.f(wceVar10, x05VarA2, wa1Var5);
                    wa1 wa1Var6 = ik5.f;
                    h7z.f(wceVar10, q2qVarP4, wa1Var6);
                    Integer numValueOf2 = Integer.valueOf(iHashCode4);
                    wa1 wa1Var7 = ik5.j;
                    h7z.b(wceVar10, numValueOf2, wa1Var7);
                    qa0 qa0Var2 = ik5.k;
                    h7z.e(wceVar10, qa0Var2);
                    wa1 wa1Var8 = ik5.d;
                    h7z.f(wceVar10, o7lVarF4, wa1Var8);
                    idu iduVarA = hdu.a(al6.b, jy9.l, wceVar10, 48);
                    int iHashCode5 = Long.hashCode(wceVar10.T);
                    q2q q2qVarP5 = wceVar10.p();
                    o7l o7lVarF5 = e78.F(wceVar10, l7lVar2);
                    wceVar10.J0();
                    if (wceVar10.S) {
                        wceVar10.o(vuhVar4);
                    } else {
                        wceVar10.U0();
                    }
                    h7z.f(wceVar10, iduVarA, wa1Var5);
                    h7z.f(wceVar10, q2qVarP5, wa1Var6);
                    u.A(iHashCode5, wceVar10, wa1Var7, wceVar10, qa0Var2);
                    h7z.f(wceVar10, o7lVarF5, wa1Var8);
                    if (btiVar != null) {
                        if (btiVar instanceof ati) {
                            wceVar10.F0(579501252);
                            mx8 mx8Var4 = mx8.a;
                            bx8 bx8Var = bx8.G;
                            mx8 mx8Var5 = zfx.a;
                            ofjVar3.o(bx8Var, null, phw.n(l7lVar2, 32.0f), m8g.ExtraLarge, e19Var, wceVar10, 3504, 0);
                            wceVar10.w(false);
                            Unit unit2 = Unit.a;
                            wceVar2 = wceVar10;
                            ofjVar = ofjVar3;
                            i = 0;
                        } else if (btiVar instanceof zsi) {
                            wceVar10.F0(579902733);
                            l8g l8gVar = new l8g(R.drawable.ic_denali_hand_waving);
                            mx8 mx8Var6 = zfx.a;
                            ofjVar3.g(l8gVar, null, phw.n(l7lVar2, 32.0f), m8g.ExtraLarge, e19Var, wceVar10, 3504, 0);
                            ofjVar = ofjVar3;
                            wceVar2 = wceVar10;
                            i = 0;
                            wceVar2.w(false);
                            Unit unit3 = Unit.a;
                        }
                        e78.d(wceVar2, phw.r(l7lVar2, 12.0f));
                        uvh uvhVar = new uvh(1.0f, true);
                        x05 x05VarA3 = v05.a(g42Var, ia3Var, wceVar2, i);
                        int iHashCode6 = Long.hashCode(wceVar2.T);
                        q2q q2qVarP6 = wceVar2.p();
                        o7l o7lVarF6 = e78.F(wceVar2, uvhVar);
                        wceVar2.J0();
                        if (wceVar2.S) {
                            wceVar2.o(vuhVar4);
                        } else {
                            wceVar2.U0();
                        }
                        h7z.f(wceVar2, x05VarA3, wa1Var5);
                        h7z.f(wceVar2, q2qVarP6, wa1Var6);
                        u.A(iHashCode6, wceVar2, wa1Var7, wceVar2, qa0Var2);
                        h7z.f(wceVar2, o7lVarF6, wa1Var8);
                        vlf vlfVar = vlf.u;
                        vlfVar.y(dpy.f(btiVar.X()), null, null, e19Var, riy.Size300, null, null, 0, 0, null, wceVar2, 24576, 0, 998);
                        e78.d(wceVar2, phw.g(l7lVar2, 4.0f));
                        vlfVar.C(dpy.f(btiVar.R()), tiy.Size100, null, null, null, e19Var, 0, 0, null, wceVar2, 48, 0, 988);
                        wceVar2.w(true);
                        e78.d(wceVar2, phw.r(l7lVar2, 10.0f));
                        boolean zH4 = wceVar2.h(function10);
                        Object objO9 = wceVar2.o0();
                        if (zH4 || objO9 == pk5Var) {
                            objO9 = new hua(function10, (byte) 23);
                            wceVar2.R0(objO9);
                        }
                        o7l o7lVarC = u2j.C(b.c(l7lVar2, false, null, null, (Function0) objO9, 15), "live_share_alert_close_icon", wceVar2);
                        zfx.a.getClass();
                        mx8 mx8Var7 = mx8.a;
                        ofjVar.o(bx8.D, "Close Alert", o7lVarC, m8g.ExtraSmall, e19Var, wceVar2, 3120, 0);
                        wceVar2.w(true);
                        if (btiVar instanceof zsi) {
                            jwo.q(wceVar2, 974883517, l7lVar2, 16.0f, wceVar2);
                            jy9 jy9Var = jy9.r;
                            xp3 xp3Var = xp3.SMALL;
                            bpy bpyVar3 = new bpy(R.string.live_share_check_button);
                            b19 b19Var = b19.d;
                            zp3 zp3Var = new zp3(b19Var, b19Var);
                            float f2 = bq3.a;
                            jy9Var.v(bpyVar3, null, function9, zp3Var, bq3.a(e19Var.d(wceVar2), 0L, 0L, 0L, wceVar2, 14), xp3Var, true, u2j.C(phw.e(l7lVar2, 1.0f), "live_share_alert_update_button", wceVar2), null, false, null, null, 0, 0, wceVar2, 1769520, 0, 32512);
                            wceVar2.w(false);
                        } else {
                            wceVar2.F0(975789740);
                            wceVar2.w(false);
                        }
                        wceVar2.w(true);
                    }
                    throw yjx.p(wceVar10, 1404164658, false);
                }
                wceVar10.w0();
                return Unit.a;
        }
    }

    public /* synthetic */ zfc(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
