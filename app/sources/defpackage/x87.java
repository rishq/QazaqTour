package defpackage;

import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.shared.premium.upsell.ui.embedded.EmbeddedUpsell;
import io.ktor.server.application.Application;
import io.ktor.server.engine.EmbeddedServer;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x87 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ x87(nr7 nr7Var, Function1 function1, t77 t77Var) {
        this.b = (byte) 6;
        this.d = nr7Var;
        this.e = function1;
        this.c = t77Var;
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
        Function1 function1;
        Integer num;
        byte b = this.b;
        l7l l7lVar = l7l.b;
        Continuation continuation = null;
        pk5 pk5Var = qk5.a;
        byte b2 = 3;
        boolean z = false;
        boolean z2 = true;
        Object obj3 = this.e;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                t77 t77Var = (t77) obj5;
                h99 h99Var = (h99) obj4;
                r87 r87Var = (r87) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zJ = wceVar.j(t77Var);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        h87 h87Var = new h87(0, t77Var, t77.class, "onRetryLoadStaticMap", "onRetryLoadStaticMap()V", 0, (byte) 11);
                        wceVar.R0(h87Var);
                        objO0 = h87Var;
                    }
                    dfh dfhVar = (dfh) objO0;
                    String strD0 = uq50.d0(wceVar, R.string.trail_details_static_map_title);
                    String strD1 = uq50.d0(wceVar, R.string.trail_details_expand_static_map_label);
                    boolean zJ2 = wceVar.j(t77Var) | wceVar.h(r87Var);
                    Object objO1 = wceVar.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new y87(t77Var, r87Var, (byte) 0);
                        wceVar.R0(objO1);
                    }
                    Function0 function0 = (Function0) objO1;
                    Function0 function2 = (Function0) dfhVar;
                    gh5 gh5VarK = szr.K(1408415302, wceVar, new vr(t77Var, r87Var, HttpConstants.CR));
                    boolean zJ3 = wceVar.j(t77Var);
                    Object objO2 = wceVar.o0();
                    if (zJ3 || objO2 == pk5Var) {
                        objO2 = new z64(t77Var, (byte) 22);
                        wceVar.R0(objO2);
                    }
                    u8o.f(h99Var, function0, function2, null, null, gh5VarK, null, (Function1) objO2, strD0, strD1, 0.0f, wceVar, 196608, 1112);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                wq60.m((w5x) obj5, (rie) obj4, (lf7) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                wv7.e((e2v) obj5, (o6v) obj4, (Function0) obj3, (rk5) obj, p45.i0(73));
                return Unit.a;
            case 3:
                tfg tfgVar = (tfg) obj5;
                Function1 function3 = (Function1) obj4;
                rj7 rj7Var = (rj7) obj3;
                fhx fhxVar = (fhx) obj;
                b96 b96Var = (b96) obj2;
                fhxVar.getClass();
                int iH = b96.h(b96Var.a);
                int size = tfgVar.b.size();
                int i = size > 0 ? iH / size : iH;
                int iN = i - fhxVar.N(y29.C);
                els elsVar = new els();
                elsVar.b = CollectionsKt.d0(f8x.getEntries());
                if (b96.d(b96Var.a)) {
                    Iterator it = f8x.getEntries().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            f8x f8xVar = (f8x) it.next();
                            List listJ = fhxVar.j(f8xVar, new gh5(z2, -1480061097, new hk3(tfgVar, f8xVar, (byte) 28)));
                            ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
                            Iterator it2 = listJ.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(((znk) it2.next()).S(e96.b(0, 0, 0, 0, 15)));
                                it2 = it2;
                                function3 = function3;
                            }
                            function1 = function3;
                            if (!arrayList.isEmpty()) {
                                Iterator it3 = arrayList.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        if (((jdq) it3.next()).b > iN) {
                                            function3 = function1;
                                            z2 = true;
                                        }
                                    }
                                }
                            }
                            elsVar.b = f8xVar;
                        } else {
                            function1 = function3;
                        }
                    }
                } else {
                    function1 = function3;
                    elsVar.b = CollectionsKt.U(f8x.getEntries());
                }
                gh5 gh5Var = new gh5(true, -831938494, new fe(tfgVar, size, rj7Var, elsVar));
                long jA = b96.a(b96Var.a, i, i, 0, 0, 12);
                List listJ2 = fhxVar.j(hhx.Placement, gh5Var);
                ArrayList arrayList2 = new ArrayList(jz4.q(10, listJ2));
                Iterator it4 = listJ2.iterator();
                while (it4.hasNext()) {
                    arrayList2.add(((znk) it4.next()).S(jA));
                }
                Iterator it5 = arrayList2.iterator();
                if (it5.hasNext()) {
                    Integer numValueOf = Integer.valueOf(((jdq) it5.next()).c);
                    while (true) {
                        num = numValueOf;
                        while (true) {
                            if (it5.hasNext()) {
                                numValueOf = Integer.valueOf(((jdq) it5.next()).c);
                                if (num.compareTo(numValueOf) < 0) {
                                }
                            }
                        }
                    }
                } else {
                    num = null;
                }
                int iIntValue2 = num != null ? num.intValue() : 0;
                function1.invoke(Integer.valueOf(iIntValue2));
                return ook.w0(fhxVar, iH, iIntValue2, new vj7(arrayList2, i, (byte) 0));
            case 4:
                ehu ehuVar = (ehu) obj5;
                bpy bpyVar = (bpy) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    vlf.u.J(bpyVar, null, null, (xfx) obj4, ehuVar.getStyle(), 2, 0, null, null, null, wceVar2, 196608, 966);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                j62.u((gl7) obj5, (owy) obj4, (Function0) obj3, (rk5) obj, p45.i0(65));
                return Unit.a;
            case 6:
                nr7 nr7Var = (nr7) obj4;
                Function1 function4 = (Function1) obj3;
                t77 t77Var2 = (t77) obj5;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    hpf hpfVar = nr7Var.b;
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    boolean zH = wceVar3.h(function4);
                    Object objO3 = wceVar3.o0();
                    if (zH || objO3 == pk5Var) {
                        objO3 = new qq(function4, (byte) 27);
                        wceVar3.R0(objO3);
                    }
                    o7l o7lVarN0 = cn3.n0(o7lVarD, (Function1) objO3);
                    boolean zJ4 = wceVar3.j(t77Var2);
                    Object objO4 = wceVar3.o0();
                    if (zJ4 || objO4 == pk5Var) {
                        objO4 = new uu1(t77Var2, (byte) 14);
                        wceVar3.R0(objO4);
                    }
                    y3e y3eVar = (y3e) objO4;
                    boolean zJ5 = wceVar3.j(t77Var2);
                    Object objO5 = wceVar3.o0();
                    if (zJ5 || objO5 == pk5Var) {
                        objO5 = new e87(t77Var2);
                        wceVar3.R0(objO5);
                    }
                    doj.k(hpfVar, y3eVar, o7lVarN0, null, (Function2) objO5, null, null, null, false, szr.K(-146347214, wceVar3, new fr(nr7Var, t77Var2, b2)), wceVar3, 805306368, 488);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                nw4.g((rj7) obj5, (lf7) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 8:
                t05 t05Var = (t05) obj5;
                q510 q510Var = (q510) obj4;
                gh5 gh5Var2 = (gh5) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    s2j.i(t05Var, q510Var, null, gh5Var2, wceVar4, 0, 4);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 9:
                ((Integer) obj2).getClass();
                p9q.l((Function0) obj5, (Function0) obj4, (Function0) obj3, (rk5) obj, p45.i0(7));
                return Unit.a;
            case 10:
                wo9 wo9Var = (wo9) obj5;
                List list = (List) obj4;
                Function1 function5 = (Function1) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    c0f.h(wo9Var, list, function5, null, wceVar5, 0);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 11:
                ssq ssqVar = (ssq) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                ssqVar.getClass();
                ((ke20) obj5).a.g(ssqVar.b, ssqVar.c);
                ln1.f0((to6) obj4, null, null, new nw9((hb1) obj3, fFloatValue, continuation, z ? (byte) 1 : (byte) 0), 3);
                return Unit.a;
            case 12:
                ((Integer) obj2).getClass();
                ((e0t) obj5).J((ty9) obj4, (Function0) obj3, (rk5) obj, p45.i0(393));
                return Unit.a;
            case 13:
                return EmbeddedServer.toDynamicModuleOrNull$lambda$30((EmbeddedServer) obj5, (String) obj4, (Function1) obj3, (Application) obj, (ClassLoader) obj2);
            case 14:
                ((Integer) obj2).getClass();
                c6a.b((EmbeddedUpsell.FeatureManaged) obj5, (Function2) obj4, (gh5) obj3, (rk5) obj, p45.i0(439));
                return Unit.a;
            case 15:
                ((Integer) obj2).getClass();
                j62.k((dk2) obj5, (Function2) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 16:
                ((Integer) obj2).getClass();
                cvt.g((tfg) obj5, (a4e) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 17:
                ((Integer) obj2).getClass();
                uf30.v((c7b) obj5, (Function1) obj4, (vhi) obj3, (rk5) obj, p45.i0(513));
                return Unit.a;
            case 18:
                tfg tfgVar2 = (tfg) obj5;
                Integer num2 = (Integer) obj4;
                uab uabVar = (uab) obj3;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    hbb.l(tfgVar2, num2, uabVar, null, wceVar6, 0, 8);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 19:
                poh pohVar = (poh) obj5;
                q3c q3cVar = (q3c) obj4;
                Function0 function6 = (Function0) obj3;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode = Long.hashCode(wceVar7.T);
                    q2q q2qVarP = wceVar7.p();
                    o7l o7lVarF = e78.F(wceVar7, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar7.J0();
                    if (wceVar7.S) {
                        wceVar7.o(vuhVar);
                    } else {
                        wceVar7.U0();
                    }
                    h7z.f(wceVar7, mokVarC, ik5.g);
                    h7z.f(wceVar7, q2qVarP, ik5.f);
                    h7z.b(wceVar7, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar7, ik5.k);
                    h7z.f(wceVar7, o7lVarF, ik5.d);
                    ooh oohVar = (ooh) pohVar;
                    uwm.m(oohVar, q3cVar, function6, null, wceVar7, 0);
                    if (oohVar.d) {
                        wceVar7.F0(-74227576);
                        doj.r(wceVar7, 6);
                        wceVar7.w(false);
                    } else {
                        wceVar7.F0(-74150696);
                        wceVar7.w(false);
                    }
                    wceVar7.w(true);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                rgb.c((vgb) obj5, (gxs) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                oy2.n((q4i) obj5, (oy5) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 22:
                ((Integer) obj2).getClass();
                ((ss4) obj5).d((dlb) obj4, (o7l) obj3, (rk5) obj, p45.i0(385));
                return Unit.a;
            case 23:
                ((Integer) obj2).getClass();
                oie.s((eeb) obj5, (g1s) obj4, (ycd) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 24:
                iac iacVar = (iac) obj5;
                uhl uhlVar = (uhl) obj4;
                Function1 function7 = (Function1) obj3;
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                    boolean zH2 = wceVar8.h(function7);
                    Object objO6 = wceVar8.o0();
                    if (zH2 || objO6 == pk5Var) {
                        objO6 = new bq5(uhlVar, function7);
                        wceVar8.R0(objO6);
                    }
                    wac.d(iacVar, zBooleanValue, (Function0) objO6, wceVar8, 0);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((Integer) obj2).getClass();
                fbc.a((iac) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((Integer) obj2).getClass();
                ((egc) obj5).L((aa3) obj4, (Function1) obj3, (rk5) obj, p45.i0(385));
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                mfc mfcVar = (mfc) obj5;
                w5x w5xVar = (w5x) obj4;
                uhl uhlVar2 = (uhl) obj3;
                rk5 rk5Var9 = (rk5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    bec becVar = (bec) w5xVar.getValue();
                    if (Intrinsics.f(becVar, zdc.b)) {
                        wceVar9.F0(-777687934);
                        boolean zJ6 = wceVar9.j(mfcVar);
                        Object objO7 = wceVar9.o0();
                        if (zJ6 || objO7 == pk5Var) {
                            adb adbVar = new adb(1, mfcVar, mfc.class, "onAction", "onAction(Lcom/qazaqtour/shared/premium/upsell/ui/featurebenefits/FeatureBenefitsScreen$Action;)V", 0, (byte) 21);
                            wceVar9.R0(adbVar);
                            objO7 = adbVar;
                        }
                        uf30.h(0, wceVar9, null, (Function1) ((dfh) objO7));
                        wceVar9.w(false);
                    } else {
                        if (!(becVar instanceof aec)) {
                            throw yjx.p(wceVar9, -777690538, false);
                        }
                        wceVar9.F0(-777682926);
                        egc egcVar = egc.m;
                        aa3 aa3Var = ((aec) becVar).b;
                        boolean zJ7 = wceVar9.j(mfcVar);
                        Object objO8 = wceVar9.o0();
                        if (zJ7 || objO8 == pk5Var) {
                            adb adbVar2 = new adb(1, mfcVar, mfc.class, "onAction", "onAction(Lcom/qazaqtour/shared/premium/upsell/ui/featurebenefits/FeatureBenefitsScreen$Action;)V", 0, (byte) 22);
                            wceVar9.R0(adbVar2);
                            objO8 = adbVar2;
                        }
                        egcVar.L(aa3Var, (Function1) ((dfh) objO8), wceVar9, 384);
                        wceVar9.w(false);
                    }
                    if (((Boolean) uhlVar2.getValue()).booleanValue()) {
                        wceVar9.F0(1661839966);
                        ae9 ae9Var = new ae9(R.string.manage_subscription_generic_error_dialog_title, R.string.manage_subscription_generic_error_dialog_description);
                        Object objO9 = wceVar9.o0();
                        if (objO9 == pk5Var) {
                            objO9 = new ki7(uhlVar2, (byte) 18);
                            wceVar9.R0(objO9);
                        }
                        Function0 function8 = (Function0) objO9;
                        Object objO10 = wceVar9.o0();
                        if (objO10 == pk5Var) {
                            objO10 = new ki7(uhlVar2, (byte) 19);
                            wceVar9.R0(objO10);
                        }
                        fti.A(ae9Var, function8, (Function0) objO10, wceVar9, 432);
                        wceVar9.w(false);
                    } else {
                        wceVar9.F0(1662367555);
                        wceVar9.w(false);
                    }
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                ((chg) obj5).B((mfc) obj4, (Function1) obj3, (rk5) obj, p45.i0(393));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                e250.m((List) obj5, (onx) obj4, (List) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ x87(Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ x87(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
    }
}
