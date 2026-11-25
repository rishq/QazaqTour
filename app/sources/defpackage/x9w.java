package defpackage;

import android.os.Parcelable;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.review.flow.ui.ReviewFlowConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class x9w implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ x9w(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:253:0x0969  */
    /* JADX WARN: Code duplicated, block: B:255:0x098d  */
    /* JADX WARN: Code duplicated, block: B:257:0x0991  */
    /* JADX WARN: Code duplicated, block: B:260:0x09bf  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v36 */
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
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        ?? r3;
        fk3 fk3Var;
        boolean zH;
        Object objO0;
        Object obj4;
        byte b = this.b;
        byte b2 = 29;
        byte b3 = 6;
        byte b4 = 19;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        byte b5 = 16;
        byte b6 = 1;
        Object obj5 = this.d;
        Object obj6 = this.c;
        boolean z2 = false;
        switch (b) {
            case 0:
                yi10 yi10Var = (yi10) obj6;
                Function0 function0 = (Function0) obj5;
                Function0 function1 = (Function0) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                function1.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((wce) rk5Var).j(function1) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    coj.f(yi10Var, function0, function1, wceVar, (iIntValue << 6) & 896);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                fqw fqwVar = (fqw) obj6;
                uhl uhlVar = (uhl) obj5;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    elv elvVar = elv.r;
                    or4 or4Var = new or4(0.0f, 5.0f);
                    Object objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new rc1(fqwVar, (byte) 4);
                        wceVar2.R0(objO1);
                    }
                    elvVar.K(0.0f, or4Var, 4, (Function1) objO1, null, null, wceVar2, 28038, 96);
                    vlf vlfVar = vlf.u;
                    vlfVar.I(new apy("Position: " + fqwVar.g()), null, null, null, null, 0, 0, null, null, null, wceVar2, 0, 0, 1022);
                    or4 or4Var2 = new or4(0.0f, 0.0f);
                    or4 or4Var3 = new or4(0.0f, 5.0f);
                    Object objO2 = wceVar2.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new hip(uhlVar, (byte) 29);
                        wceVar2.R0(objO2);
                    }
                    elvVar.z(or4Var2, or4Var3, 4, (Function1) objO2, null, null, wceVar2, 28032, 96);
                    vlfVar.I(new apy("Position: " + ((pr4) uhlVar.getValue())), null, null, null, null, 0, 0, null, null, null, wceVar2, 0, 0, 1022);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                onq onqVar = (onq) obj6;
                o7l o7lVar = (o7l) obj5;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    u2j.l(onqVar, o7lVar, wceVar3, 0, 0);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                nix nixVar = (nix) obj6;
                Function0 function2 = (Function0) obj5;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                jy9 jy9Var = jy9.t;
                ((ek3) obj).getClass();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    j42 j42Var = new j42(y29.G, true, new b31((byte) 25));
                    ia3 ia3Var = jy9.o;
                    x05 x05VarA = v05.a(j42Var, ia3Var, wceVar4, 0);
                    int iHashCode = Long.hashCode(wceVar4.T);
                    q2q q2qVarP = wceVar4.p();
                    o7l o7lVarF = e78.F(wceVar4, l7lVar);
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
                    isi.h(nixVar, wceVar4, 0);
                    jy9Var.C(null, null, 0.0f, wceVar4, 0, 7);
                    x05 x05VarA2 = v05.a(new j42(y29.E, true, new b31((byte) 25)), ia3Var, wceVar4, 0);
                    int iHashCode2 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP2 = wceVar4.p();
                    o7l o7lVarF2 = e78.F(wceVar4, l7lVar);
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, x05VarA2, wa1Var);
                    h7z.f(wceVar4, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar4, wa1Var3, wceVar4, qa0Var);
                    h7z.f(wceVar4, o7lVarF2, wa1Var4);
                    wceVar4.F0(911859166);
                    Iterator it = nixVar.f.b.iterator();
                    while (it.hasNext()) {
                        isi.e((mix) it.next(), wceVar4, 8);
                    }
                    wceVar4.w(false);
                    wceVar4.w(true);
                    jy9Var.C(null, null, 0.0f, wceVar4, 0, 7);
                    isi.f(nixVar, function2, wceVar4, 0);
                    wceVar4.w(true);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 4:
                omx omxVar = (omx) obj6;
                Function1 function3 = (Function1) obj5;
                aso asoVar = (aso) obj;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                asoVar.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ((wce) rk5Var5).h(asoVar) ? 4 : 2;
                }
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    boolean z3 = omxVar.g;
                    ceq ceqVar = omxVar.b;
                    boolean zH2 = wceVar5.h(function3);
                    Object objO3 = wceVar5.o0();
                    Object obj7 = objO3;
                    if (zH2 || objO3 == pk5Var) {
                        vlx vlxVar = new vlx(function3, (byte) 4);
                        wceVar5.R0(vlxVar);
                        obj7 = vlxVar;
                    }
                    ypr yprVarO = r9j.O(z3, (Function0) obj7, 0.0f, wceVar5, 12);
                    o7l o7lVarE0 = ut3.E0(l7lVar, asoVar);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode3 = Long.hashCode(wceVar5.T);
                    q2q q2qVarP3 = wceVar5.p();
                    o7l o7lVarF3 = e78.F(wceVar5, o7lVarE0);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar5.J0();
                    if (wceVar5.S) {
                        wceVar5.o(vuhVar2);
                    } else {
                        wceVar5.U0();
                    }
                    wa1 wa1Var5 = ik5.g;
                    h7z.f(wceVar5, mokVarC, wa1Var5);
                    wa1 wa1Var6 = ik5.f;
                    h7z.f(wceVar5, q2qVarP3, wa1Var6);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    wa1 wa1Var7 = ik5.j;
                    h7z.b(wceVar5, numValueOf2, wa1Var7);
                    qa0 qa0Var2 = ik5.k;
                    h7z.e(wceVar5, qa0Var2);
                    wa1 wa1Var8 = ik5.d;
                    h7z.f(wceVar5, o7lVarF3, wa1Var8);
                    o7l o7lVarV = szr.V(f9j.y(phw.d(l7lVar, 1.0f), yprVarO), szr.L(wceVar5), 14);
                    float f = y29.G;
                    o7l o7lVarH0 = ut3.H0(o7lVarV, f, 0.0f, 2);
                    x05 x05VarA3 = v05.a(al6.d, jy9.p, wceVar5, 48);
                    int iHashCode4 = Long.hashCode(wceVar5.T);
                    q2q q2qVarP4 = wceVar5.p();
                    o7l o7lVarF4 = e78.F(wceVar5, o7lVarH0);
                    wceVar5.J0();
                    if (wceVar5.S) {
                        wceVar5.o(vuhVar2);
                    } else {
                        wceVar5.U0();
                    }
                    h7z.f(wceVar5, x05VarA3, wa1Var5);
                    h7z.f(wceVar5, q2qVarP4, wa1Var6);
                    u.A(iHashCode4, wceVar5, wa1Var7, wceVar5, qa0Var2);
                    h7z.f(wceVar5, o7lVarF4, wa1Var8);
                    e78.d(wceVar5, phw.g(l7lVar, f));
                    byte b7 = 5;
                    if (ceqVar == null) {
                        z = false;
                    } else {
                        if (ceqVar instanceof beq) {
                            wceVar5.F0(-1913785749);
                            ybc ybcVar = omxVar.h;
                            if (ybcVar == null) {
                                wceVar5.F0(-1913737638);
                                r3 = 0;
                                wceVar5.w(false);
                            } else {
                                wceVar5.F0(-1913737637);
                                j740.b(y05.a, ybcVar.c, null, null, null, null, szr.K(1410707913, wceVar5, new x9w(ybcVar, function3, b7)), wceVar5, 1572870, 30);
                                r3 = 0;
                                wceVar5.w(false);
                            }
                            s7j.p((beq) ceqVar, function3, omxVar.f, wceVar5, r3);
                            wceVar5.w(r3);
                        } else {
                            z = false;
                            if (ceqVar instanceof aeq) {
                                wceVar5.F0(-1912542804);
                                lwi.A(wceVar5, 0);
                                wceVar5.w(false);
                            }
                        }
                        wceVar5.w(true);
                        ka3 ka3Var = jy9.d;
                        fk3Var = fk3.a;
                        upr.b(z3, yprVarO, fk3Var.a(l7lVar, ka3Var), 0L, 0L, wceVar5, 64);
                        if (omxVar.d) {
                            wceVar5.F0(-690184476);
                            e3o e3oVar = e3o.u;
                            cpy bpyVar = new bpy(R.string.manage_subscription_change_failure_toast);
                            c39 c39Var = c39.SHORT;
                            owy owyVar = mwy.b;
                            o7l o7lVarA = fk3Var.a(l7lVar, jy9.j);
                            zH = wceVar5.h(function3);
                            objO0 = wceVar5.o0();
                            if (zH) {
                                vlx vlxVar2 = new vlx(function3, b7);
                                wceVar5.R0(vlxVar2);
                                obj4 = vlxVar2;
                            } else {
                                obj4 = objO0;
                                if (objO0 == pk5Var) {
                                    vlx vlxVar3 = new vlx(function3, b7);
                                    wceVar5.R0(vlxVar3);
                                    obj4 = vlxVar3;
                                }
                            }
                            e3oVar.f(bpyVar, (Function0) obj4, o7lVarA, c39Var, null, null, null, null, owyVar, null, null, false, wceVar5, 100666368, 0, 3824);
                            wceVar5.w(false);
                        } else {
                            wceVar5.F0(-689782344);
                            wceVar5.w(false);
                        }
                        wceVar5.w(true);
                    }
                    wceVar5.F0(-892975292);
                    wceVar5.w(z);
                    wceVar5.w(true);
                    ka3 ka3Var2 = jy9.d;
                    fk3Var = fk3.a;
                    upr.b(z3, yprVarO, fk3Var.a(l7lVar, ka3Var2), 0L, 0L, wceVar5, 64);
                    if (omxVar.d) {
                        wceVar5.F0(-690184476);
                        e3o e3oVar2 = e3o.u;
                        cpy bpyVar2 = new bpy(R.string.manage_subscription_change_failure_toast);
                        c39 c39Var2 = c39.SHORT;
                        owy owyVar2 = mwy.b;
                        o7l o7lVarA2 = fk3Var.a(l7lVar, jy9.j);
                        zH = wceVar5.h(function3);
                        objO0 = wceVar5.o0();
                        if (zH) {
                            obj4 = objO0;
                            if (objO0 == pk5Var) {
                                vlx vlxVar4 = new vlx(function3, b7);
                                wceVar5.R0(vlxVar4);
                                obj4 = vlxVar4;
                            }
                        } else {
                            vlx vlxVar5 = new vlx(function3, b7);
                            wceVar5.R0(vlxVar5);
                            obj4 = vlxVar5;
                        }
                        e3oVar2.f(bpyVar2, (Function0) obj4, o7lVarA2, c39Var2, null, null, null, null, owyVar2, null, null, false, wceVar5, 100666368, 0, 3824);
                        wceVar5.w(false);
                    } else {
                        wceVar5.F0(-689782344);
                        wceVar5.w(false);
                    }
                    wceVar5.w(true);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 5:
                ybc ybcVar2 = (ybc) obj6;
                Function1 function4 = (Function1) obj5;
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    qc5 qc5Var = new qc5(ybcVar2.e, ybcVar2.b, ybcVar2.a, nc5.a, ybcVar2.c);
                    o7l o7lVarJ0 = ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.G, 7);
                    boolean zH3 = wceVar6.h(function4);
                    Object objO4 = wceVar6.o0();
                    if (zH3 || objO4 == pk5Var) {
                        objO4 = new vlx(function4, z2 ? (byte) 1 : (byte) 0);
                        wceVar6.R0(objO4);
                    }
                    Function0 function5 = (Function0) objO4;
                    boolean zH4 = wceVar6.h(function4);
                    Object objO5 = wceVar6.o0();
                    if (zH4 || objO5 == pk5Var) {
                        objO5 = new vlx(function4, b6);
                        wceVar6.R0(objO5);
                    }
                    nn1.e(qc5Var, function5, o7lVarJ0, (Function0) objO5, null, wceVar6, 0);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 6:
                rux ruxVar = (rux) obj6;
                Function0 function6 = (Function0) obj5;
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    zfx.b.getClass();
                    float f2 = y29.G;
                    j42 j42Var2 = new j42(f2, true, new b31((byte) 25));
                    o7l o7lVarH1 = ut3.H0(l7lVar, f2, 0.0f, 2);
                    x05 x05VarA4 = v05.a(j42Var2, jy9.o, wceVar7, 0);
                    int iHashCode5 = Long.hashCode(wceVar7.T);
                    q2q q2qVarP5 = wceVar7.p();
                    o7l o7lVarF5 = e78.F(wceVar7, o7lVarH1);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar7.J0();
                    if (wceVar7.S) {
                        wceVar7.o(vuhVar3);
                    } else {
                        wceVar7.U0();
                    }
                    wa1 wa1Var9 = ik5.g;
                    h7z.f(wceVar7, x05VarA4, wa1Var9);
                    wa1 wa1Var10 = ik5.f;
                    h7z.f(wceVar7, q2qVarP5, wa1Var10);
                    Integer numValueOf3 = Integer.valueOf(iHashCode5);
                    wa1 wa1Var11 = ik5.j;
                    h7z.b(wceVar7, numValueOf3, wa1Var11);
                    qa0 qa0Var3 = ik5.k;
                    h7z.e(wceVar7, qa0Var3);
                    wa1 wa1Var12 = ik5.d;
                    h7z.f(wceVar7, o7lVarF5, wa1Var12);
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    idu iduVarA = hdu.a(al6.h, jy9.l, wceVar7, 6);
                    int iHashCode6 = Long.hashCode(wceVar7.T);
                    q2q q2qVarP6 = wceVar7.p();
                    o7l o7lVarF6 = e78.F(wceVar7, o7lVarE);
                    wceVar7.J0();
                    if (wceVar7.S) {
                        wceVar7.o(vuhVar3);
                    } else {
                        wceVar7.U0();
                    }
                    h7z.f(wceVar7, iduVarA, wa1Var9);
                    h7z.f(wceVar7, q2qVarP6, wa1Var10);
                    u.A(iHashCode6, wceVar7, wa1Var11, wceVar7, qa0Var3);
                    h7z.f(wceVar7, o7lVarF6, wa1Var12);
                    vlf.u.y(new bpy(R.string.surface_type_title), null, null, null, riy.Size400, null, null, 0, 0, null, wceVar7, 24576, 0, 1006);
                    vlf vlfVar2 = vlf.j;
                    mx8 mx8Var = mx8.a;
                    vlfVar2.r(bx8.D, cy3.h(R.string.terrain_modal_content_description, 0, wceVar7), cy3.h(R.string.terrain_modal_click_label, 0, wceVar7), null, false, a8g.SMALL, null, null, function6, wceVar7, 196608, 216);
                    wceVar7.w(true);
                    b3j.j(ruxVar, null, wceVar7, 0, 2);
                    wceVar7.w(true);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 7:
                o2y o2yVar = (o2y) obj6;
                Function1 function7 = (Function1) obj5;
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    syi.l(new apy("Customize triggered sync tasks"), null, false, false, szr.K(2105100527, wceVar8, new c2y(o2yVar, function7)), wceVar8, 24576, 14);
                    jy9 jy9Var2 = jy9.r;
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    apy apyVar = new apy("Trigger Sync");
                    boolean z4 = o2yVar.b;
                    boolean zH5 = wceVar8.h(function7);
                    Object objO6 = wceVar8.o0();
                    if (zH5 || objO6 == pk5Var) {
                        objO6 = new vlx(function7, b3);
                        wceVar8.R0(objO6);
                    }
                    jy9Var2.y(apyVar, null, (Function0) objO6, o7lVarE2, null, z4, false, null, null, 0, 0, wceVar8, 3120, 4048);
                    vlf vlfVar3 = vlf.u;
                    vlfVar3.J(new apy("Most Recent Sync"), null, null, null, null, 0, 0, null, null, null, wceVar8, 0, 1022);
                    l2y l2yVar = o2yVar.c;
                    if (l2yVar == null) {
                        vlfVar3.I(jg3.d(wceVar8, 1551292093, "No sync captured yet"), null, null, null, null, 0, 0, null, null, null, wceVar8, 0, 0, 1022);
                        wceVar8.w(false);
                    } else {
                        List list = l2yVar.d.b;
                        wceVar8.F0(1551400345);
                        zfx.b.getClass();
                        x05 x05VarA5 = v05.a(new j42(y29.A, true, new b31((byte) 25)), jy9.o, wceVar8, 0);
                        int iHashCode7 = Long.hashCode(wceVar8.T);
                        q2q q2qVarP7 = wceVar8.p();
                        o7l o7lVarF7 = e78.F(wceVar8, l7lVar);
                        jk5.j0.getClass();
                        vuh vuhVar4 = ik5.b;
                        wceVar8.J0();
                        if (wceVar8.S) {
                            wceVar8.o(vuhVar4);
                        } else {
                            wceVar8.U0();
                        }
                        h7z.f(wceVar8, x05VarA5, ik5.g);
                        h7z.f(wceVar8, q2qVarP7, ik5.f);
                        h7z.b(wceVar8, Integer.valueOf(iHashCode7), ik5.j);
                        h7z.e(wceVar8, ik5.k);
                        h7z.f(wceVar8, o7lVarF7, ik5.d);
                        syi.m(new apy("Status"), new apy(l2yVar.a), null, null, wceVar8, 0, 12);
                        syi.m(new apy("Started at"), dpy.f(l2yVar.b), null, null, wceVar8, 0, 12);
                        syi.m(new apy("Duration"), new apy(l2yVar.c), null, null, wceVar8, 0, 12);
                        wceVar8.w(true);
                        if (list.isEmpty()) {
                            wceVar8.F0(1551973876);
                            wceVar8.w(false);
                        } else {
                            wceVar8.F0(1551801857);
                            syi.l(new apy(d6e.h(list.size(), "Tasks (", ")")), null, true, false, szr.K(-540629138, wceVar8, new r1x(l2yVar, (byte) 11)), wceVar8, 24960, 10);
                            wceVar8.w(false);
                        }
                        wceVar8.w(false);
                    }
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 8:
                k6y k6yVar = (k6y) obj6;
                o6y o6yVar = (o6y) obj5;
                rk5 rk5Var9 = (rk5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((agd) obj).getClass();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    Iterator it2 = k6yVar.a.b.iterator();
                    while (it2.hasNext()) {
                        elv.s.J((p6y) it2.next(), o6yVar, null, wceVar9, 3072, 4);
                    }
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 9:
                p2v p2vVar = (p2v) obj6;
                ooz oozVar = (ooz) obj5;
                rk5 rk5Var10 = (rk5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    e0t.r.z(p2vVar, oozVar.f(), null, wceVar10, 0, 4);
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case 10:
                TrailDetailsFragment trailDetailsFragment = (TrailDetailsFragment) obj6;
                ReviewFlowConfig reviewFlowConfig = (ReviewFlowConfig) obj5;
                rk5 rk5Var11 = (rk5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                wtz wtzVar = TrailDetailsFragment.A2;
                ((od1) obj).getClass();
                wce wceVar11 = (wce) rk5Var11;
                if (wceVar11.t0(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    aqu aquVar = trailDetailsFragment.M;
                    if (aquVar == null) {
                        Intrinsics.l("savedStateViewModelFactory");
                        throw null;
                    }
                    boolean zJ = wceVar11.j(trailDetailsFragment);
                    Object objO7 = wceVar11.o0();
                    if (zJ || objO7 == pk5Var) {
                        objO7 = new qtz(trailDetailsFragment, (byte) 0);
                        wceVar11.R0(objO7);
                    }
                    Function0 function8 = (Function0) objO7;
                    boolean zJ2 = wceVar11.j(trailDetailsFragment);
                    Object objO8 = wceVar11.o0();
                    if (zJ2 || objO8 == pk5Var) {
                        objO8 = new qtz(trailDetailsFragment, (byte) 3);
                        wceVar11.R0(objO8);
                    }
                    Parcelable.Creator<ReviewFlowConfig> creator = ReviewFlowConfig.CREATOR;
                    iaj.B(reviewFlowConfig, aquVar, function8, (Function0) objO8, null, null, null, null, wceVar11, 0);
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
            case 11:
                hqw hqwVar = (hqw) obj5;
                ook ookVar = (ook) obj;
                znk znkVar = (znk) obj2;
                ookVar.getClass();
                znkVar.getClass();
                jdq jdqVarS = znkVar.S(((b96) obj3).a);
                hqwVar.h(Math.max(hqwVar.g(), jdqVarS.c));
                return ook.w0(ookVar, jdqVarS.b, (int) (((Number) ((hb1) obj6).e()).floatValue() * jdqVarS.c), new wwz(jdqVarS, (byte) 0));
            case 12:
                b300 b300Var = (b300) obj6;
                Function1 function9 = (Function1) obj5;
                jdu jduVar = (jdu) obj;
                rk5 rk5Var12 = (rk5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                jduVar.getClass();
                if ((iIntValue12 & 6) == 0) {
                    iIntValue12 |= ((wce) rk5Var12).h(jduVar) ? 4 : 2;
                }
                wce wceVar12 = (wce) rk5Var12;
                if (!wceVar12.t0(iIntValue12 & 1, (iIntValue12 & 19) != 18)) {
                    wceVar12.w0();
                } else if (b300Var instanceof x200) {
                    wceVar12.F0(-826955870);
                    ne neVar = ((x200) b300Var).a;
                    boolean zH6 = wceVar12.h(function9);
                    Object objO9 = wceVar12.o0();
                    if (zH6 || objO9 == pk5Var) {
                        objO9 = new itz(function9, (byte) 19);
                        wceVar12.R0(objO9);
                    }
                    z0v.a(neVar, (Function0) objO9, jduVar.b(l7lVar, jy9.n), wceVar12, 0);
                    wceVar12.w(false);
                } else {
                    wceVar12.F0(-826655077);
                    wceVar12.w(false);
                }
                return Unit.a;
            case 13:
                jm00 jm00Var = (jm00) obj6;
                hoz hozVar = (hoz) obj5;
                rk5 rk5Var13 = (rk5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar13 = (wce) rk5Var13;
                if (wceVar13.t0(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    zfx.b.getClass();
                    float f3 = y29.E;
                    syi.u((hm00) jm00Var, hozVar, f3, ut3.J0(l7l.b, 0.0f, f3, 0.0f, y29.G, 5), true, wceVar13, 24576, 0);
                } else {
                    wceVar13.w0();
                }
                return Unit.a;
            case 14:
                pnq pnqVar = (pnq) obj6;
                Function1 function10 = (Function1) obj5;
                rk5 rk5Var14 = (rk5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar14 = (wce) rk5Var14;
                if (wceVar14.t0(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    s2j.L(pnqVar, function10, wceVar14, 0);
                } else {
                    wceVar14.w0();
                }
                return Unit.a;
            case 15:
                exx exxVar = (exx) obj6;
                Function0 function11 = (Function0) obj5;
                o7l o7lVar2 = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar2.getClass();
                wce wceVar15 = (wce) ((rk5) obj2);
                wceVar15.F0(619286936);
                Object objO10 = wceVar15.o0();
                Object obj8 = objO10;
                if (objO10 == pk5Var) {
                    to6 to6VarY = isg.y(h.b, wceVar15);
                    wceVar15.R0(to6VarY);
                    obj8 = to6VarY;
                }
                to6 to6Var = (to6) obj8;
                j39 j39Var = (j39) wceVar15.n(lm5.h);
                exxVar.getClass();
                float fX0 = j39Var.x0(80.0f);
                boolean zJ3 = wceVar15.j(exxVar);
                Object objO11 = wceVar15.o0();
                Object obj9 = objO11;
                if (zJ3 || objO11 == pk5Var) {
                    tc00 tc00Var = new tc00(exxVar, (byte) 7);
                    wceVar15.R0(tc00Var);
                    obj9 = tc00Var;
                }
                o7l o7lVarF8 = eo1.F(o7lVar2, (Function1) obj9);
                Object objO12 = wceVar15.o0();
                Object obj10 = objO12;
                if (objO12 == pk5Var) {
                    gl00 gl00Var = new gl00(b4);
                    wceVar15.R0(gl00Var);
                    obj10 = gl00Var;
                }
                o7l o7lVarZ = ln1.Z(o7lVarF8, (Function1) obj10);
                boolean zJ4 = wceVar15.j(exxVar);
                Object objO13 = wceVar15.o0();
                Object obj11 = objO13;
                if (zJ4 || objO13 == pk5Var) {
                    x4u x4uVar = new x4u(exxVar, (byte) 22);
                    wceVar15.R0(x4uVar);
                    obj11 = x4uVar;
                }
                o7l o7lVarS = vbh.S(o7lVarZ, (y3e) obj11);
                lbo lboVar = lbo.Vertical;
                boolean zJ5 = wceVar15.j(to6Var) | wceVar15.j(exxVar);
                Object objO14 = wceVar15.o0();
                Object obj12 = objO14;
                if (zJ5 || objO14 == pk5Var) {
                    zd00 zd00Var = new zd00(to6Var, exxVar, b5);
                    wceVar15.R0(zd00Var);
                    obj12 = zd00Var;
                }
                qr9 qr9VarB = or9.b(wceVar15, (Function1) obj12);
                boolean zJ6 = wceVar15.j(exxVar) | wceVar15.e(fX0) | wceVar15.j(to6Var) | wceVar15.h(function11);
                Object objO15 = wceVar15.o0();
                if (zJ6 || objO15 == pk5Var) {
                    r2a r2aVar = new r2a(exxVar, fX0, to6Var, function11, (Continuation) null);
                    wceVar15.R0(r2aVar);
                    objO15 = r2aVar;
                }
                o7l o7lVarA3 = or9.a(o7lVarS, qr9VarB, lboVar, false, null, false, null, (y3e) objO15, false, 188);
                wceVar15.w(false);
                return o7lVarA3;
            case 16:
                i1r i1rVar = (i1r) obj6;
                UpsellTrigger upsellTrigger = (UpsellTrigger) obj5;
                rk5 rk5Var15 = (rk5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                boolean z5 = (iIntValue15 & 17) != 16;
                int i = iIntValue15 & 1;
                wce wceVar16 = (wce) rk5Var15;
                if (wceVar16.t0(i, z5)) {
                    go10.j(i1rVar, upsellTrigger, null, false, wceVar16, 0, 12);
                } else {
                    wceVar16.w0();
                }
                return Unit.a;
            case 17:
                uhl uhlVar2 = (uhl) obj6;
                uhl uhlVar3 = (uhl) obj5;
                rk5 rk5Var16 = (rk5) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar17 = (wce) rk5Var16;
                if (wceVar17.t0(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    for (ccc cccVar : ccc.getEntries()) {
                        o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
                        boolean zF = wceVar17.f(cccVar.ordinal());
                        Object objO16 = wceVar17.o0();
                        if (zF || objO16 == pk5Var) {
                            objO16 = new wrr(cccVar, uhlVar2, uhlVar3, b2);
                            wceVar17.R0(objO16);
                        }
                        k71.b((Function0) objO16, o7lVarE3, false, null, null, szr.K(-1376342134, wceVar17, new x4u(cccVar, (byte) 26)), wceVar17, 196656, 28);
                    }
                } else {
                    wceVar17.w0();
                }
                return Unit.a;
            default:
                ou20 ou20Var = (ou20) obj6;
                hu20 hu20Var = (hu20) obj5;
                ((Boolean) obj).getClass();
                rk5 rk5Var17 = (rk5) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                wce wceVar18 = (wce) rk5Var17;
                if (wceVar18.t0(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    mu20.d(ou20Var, hu20Var, null, wceVar18, 0);
                } else {
                    wceVar18.w0();
                }
                return Unit.a;
        }
    }
}
