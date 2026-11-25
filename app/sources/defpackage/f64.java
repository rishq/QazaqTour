package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class f64 implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ List c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public f64(List list, to6 to6Var, List list2, uhl uhlVar) {
        this.b = (byte) 0;
        this.c = list;
        this.e = to6Var;
        this.d = list2;
        this.f = uhlVar;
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
    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        byte b = this.b;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        Object obj5 = this.f;
        Object obj6 = this.e;
        Object obj7 = this.d;
        List list = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                exh exhVar = (exh) obj;
                int iIntValue = ((Number) obj2).intValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                to6 to6Var = (to6) obj6;
                if ((iIntValue2 & 6) == 0) {
                    i = iIntValue2 | (((wce) rk5Var).h(exhVar) ? 4 : 2);
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(i & 1, (i & 147) != 146)) {
                    vfn vfnVar = (vfn) list.get(iIntValue);
                    wceVar.F0(814096012);
                    ss4 ss4Var = ss4.q;
                    vfnVar.getClass();
                    apy apyVar = new apy("phosphor-icons/figma");
                    boolean zJ = wceVar.j(to6Var) | wceVar.j(vfnVar);
                    Object objO0 = wceVar.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new e64(to6Var, (uhl) obj5, vfnVar, b2);
                        wceVar.R0(objO0);
                    }
                    ss4Var.p(apyVar, (Function0) objO0, null, wceVar, 3072);
                    if (iIntValue != iz4.i((List) obj7)) {
                        wceVar.F0(814354520);
                        jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(814423712);
                        wceVar.w(false);
                    }
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                iwh iwhVar = (iwh) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                q5f q5fVar = (q5f) obj5;
                if ((iIntValue4 & 6) == 0) {
                    i2 = iIntValue4 | (((wce) rk5Var2).h(iwhVar) ? 4 : 2);
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= ((wce) rk5Var2).f(iIntValue3) ? 32 : 16;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
                    p5f p5fVar = (p5f) ((tfg) list).b.get(iIntValue3);
                    wceVar2.F0(-253581506);
                    ith ithVar = p5fVar.b;
                    lsy lsyVar = (lsy) ((Function1) obj7).invoke(p5fVar);
                    o7l o7lVarT = e78.T((o7l) obj6, "GridMenu.Tile");
                    boolean zH = wceVar2.h(q5fVar) | wceVar2.h(p5fVar);
                    Object objO1 = wceVar2.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new d6f(q5fVar, p5fVar, (byte) 0);
                        wceVar2.R0(objO1);
                    }
                    Function0 function0 = (Function0) objO1;
                    boolean zH2 = wceVar2.h(q5fVar) | wceVar2.h(p5fVar);
                    Object objO2 = wceVar2.o0();
                    if (zH2 || objO2 == pk5Var) {
                        objO2 = new d6f(q5fVar, p5fVar, (byte) 1);
                        wceVar2.R0(objO2);
                    }
                    r9j.d(ithVar, function0, o7lVarT, lsyVar, (Function0) objO2, wceVar2, 0);
                    wceVar2.w(false);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                exh exhVar2 = (exh) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                rk5 rk5Var3 = (rk5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                p8v p8vVar = (p8v) obj6;
                if ((iIntValue6 & 6) == 0) {
                    i3 = iIntValue6 | (((wce) rk5Var3).h(exhVar2) ? 4 : 2);
                } else {
                    i3 = iIntValue6;
                }
                if ((iIntValue6 & 48) == 0) {
                    i3 |= ((wce) rk5Var3).f(iIntValue5) ? 32 : 16;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(i3 & 1, (i3 & 147) != 146)) {
                    sxo sxoVar = (sxo) list.get(iIntValue5);
                    wceVar3.F0(-1866594303);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar3, 0);
                    int iHashCode = Long.hashCode(wceVar3.T);
                    q2q q2qVarP = wceVar3.p();
                    o7l o7lVarF = e78.F(wceVar3, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar3.J0();
                    if (wceVar3.S) {
                        wceVar3.o(vuhVar);
                    } else {
                        wceVar3.U0();
                    }
                    h7z.f(wceVar3, x05VarA, ik5.g);
                    h7z.f(wceVar3, q2qVarP, ik5.f);
                    h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar3, ik5.k);
                    h7z.f(wceVar3, o7lVarF, ik5.d);
                    unm unmVar = (unm) obj7;
                    yhz yhzVarA = txo.a(sxoVar, (vok) unmVar.c, ((Set) unmVar.d).contains(Long.valueOf(sxoVar.a)), (Context) wceVar3.n(AndroidCompositionLocals_androidKt.b));
                    float f = y29.G;
                    o7l o7lVarG0 = ut3.G0(l7lVar, f, y29.D);
                    boolean zH3 = wceVar3.h(p8vVar) | wceVar3.j(sxoVar);
                    Object objO3 = wceVar3.o0();
                    if (zH3 || objO3 == pk5Var) {
                        objO3 = new gvo(p8vVar, sxoVar, (byte) 0);
                        wceVar3.R0(objO3);
                    }
                    Function0 function1 = (Function0) objO3;
                    boolean zH4 = wceVar3.h(p8vVar) | wceVar3.j(sxoVar);
                    Object objO4 = wceVar3.o0();
                    if (zH4 || objO4 == pk5Var) {
                        objO4 = new gvo(p8vVar, sxoVar, (byte) 1);
                        wceVar3.R0(objO4);
                    }
                    waj.D(yhzVarA, o7lVarG0, 0.0f, 0.0f, null, function1, null, (Function0) objO4, wceVar3, 0, 92);
                    if (iIntValue5 < ((qvo) obj5).d.size() - 1) {
                        wceVar3.F0(1212192364);
                        jy9.t.C(ut3.H0(l7lVar, f, 0.0f, 2), null, 0.0f, wceVar3, 0, 6);
                        wceVar3.w(false);
                    } else {
                        wceVar3.F0(1212317294);
                        wceVar3.w(false);
                    }
                    wceVar3.w(true);
                    wceVar3.w(false);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                exh exhVar3 = (exh) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                rk5 rk5Var4 = (rk5) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                Function1 function2 = (Function1) obj6;
                Function1 function3 = (Function1) obj7;
                if ((iIntValue8 & 6) == 0) {
                    i4 = iIntValue8 | (((wce) rk5Var4).h(exhVar3) ? 4 : 2);
                } else {
                    i4 = iIntValue8;
                }
                if ((iIntValue8 & 48) == 0) {
                    i4 |= ((wce) rk5Var4).f(iIntValue7) ? 32 : 16;
                }
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(i4 & 1, (i4 & 147) != 146)) {
                    yhz yhzVar = (yhz) list.get(iIntValue7);
                    wceVar4.F0(421859849);
                    boolean zH5 = wceVar4.h(function3) | wceVar4.h(yhzVar);
                    Object objO5 = wceVar4.o0();
                    if (zH5 || objO5 == pk5Var) {
                        objO5 = new a5s(function3, yhzVar, (byte) 0);
                        wceVar4.R0(objO5);
                    }
                    Function0 function4 = (Function0) objO5;
                    boolean zH6 = wceVar4.h(function2) | wceVar4.h(yhzVar);
                    Object objO6 = wceVar4.o0();
                    if (zH6 || objO6 == pk5Var) {
                        objO6 = new a5s(function2, yhzVar, (byte) 1);
                        wceVar4.R0(objO6);
                    }
                    waj.C(yhzVar, null, function4, null, (Function0) objO6, wceVar4, 0, 10);
                    if (iIntValue7 < ((tfg) obj5).b.size() - 1) {
                        wceVar4.F0(422094239);
                        jy9 jy9Var = jy9.t;
                        zfx.b.getClass();
                        jy9Var.D(ut3.H0(l7lVar, 0.0f, y29.E, 1), null, 0.0f, wceVar4, 0, 6);
                        wceVar4.w(false);
                    } else {
                        wceVar4.F0(422223106);
                        zfx.b.getClass();
                        jwo.t(l7lVar, y29.K, wceVar4, false);
                    }
                    wceVar4.w(false);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 4:
                exh exhVar4 = (exh) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                rk5 rk5Var5 = (rk5) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                brx brxVar = (brx) obj7;
                if ((iIntValue10 & 6) == 0) {
                    i5 = (((wce) rk5Var5).h(exhVar4) ? 4 : 2) | iIntValue10;
                } else {
                    i5 = iIntValue10;
                }
                if ((iIntValue10 & 48) == 0) {
                    i5 |= ((wce) rk5Var5).f(iIntValue9) ? 32 : 16;
                }
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(i5 & 1, (i5 & 147) != 146)) {
                    mrx mrxVar = (mrx) list.get(iIntValue9);
                    wceVar5.F0(1807962136);
                    if (mrxVar != null) {
                        boolean z = mrxVar instanceof krx;
                        l7l l7lVar2 = l7l.b;
                        if (z) {
                            wceVar5.F0(-80202288);
                            krx krxVar = (krx) mrxVar;
                            vqx vqxVar = krxVar.a;
                            arx arxVar = krxVar.b;
                            Function0 function5 = brxVar.a;
                            zfx.b.getClass();
                            float f2 = y29.G;
                            q2j.z(vqxVar, arxVar, function5, exh.a(exhVar4, phw.e(ut3.J0(l7lVar2, f2, f2, f2, 0.0f, 8), 1.0f), null, 7), wceVar5, 0);
                            wceVar5.w(false);
                        } else if (mrxVar instanceof irx) {
                            wceVar5.F0(-80181665);
                            c8j.y(szr.K(1411188304, wceVar5, new erx(exhVar4, mrxVar, brxVar, b2)), wceVar5, 6);
                            wceVar5.w(false);
                        } else if (mrxVar instanceof jrx) {
                            wceVar5.F0(-80147169);
                            jrx jrxVar = (jrx) mrxVar;
                            r2j.g(jrxVar.a, jrxVar.b, (onu) obj5, brxVar.c, brxVar.b, exh.a(exhVar4, l7lVar2, null, 7), wceVar5, 0);
                            wceVar5.w(false);
                        } else if (mrxVar instanceof lrx) {
                            wceVar5.F0(-80133607);
                            kc30 kc30Var = ((lrx) mrxVar).a;
                            Function0 function6 = brxVar.f;
                            zfx.b.getClass();
                            float f3 = y29.G;
                            hc30.a(kc30Var, function6, exh.a(exhVar4, ut3.J0(l7lVar2, f3, f3, f3, 0.0f, 8), null, 7), wceVar5, 0);
                            wceVar5.w(false);
                        }
                        wceVar5.w(false);
                    }
                    throw yjx.p(wceVar5, -80225973, false);
                }
                wceVar5.w0();
                return Unit.a;
            default:
                exh exhVar5 = (exh) obj;
                int iIntValue11 = ((Number) obj2).intValue();
                rk5 rk5Var6 = (rk5) obj3;
                int iIntValue12 = ((Number) obj4).intValue();
                if ((iIntValue12 & 6) == 0) {
                    i6 = iIntValue12 | (((wce) rk5Var6).h(exhVar5) ? 4 : 2);
                } else {
                    i6 = iIntValue12;
                }
                if ((iIntValue12 & 48) == 0) {
                    i6 |= ((wce) rk5Var6).f(iIntValue11) ? 32 : 16;
                }
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(i6 & 1, (i6 & 147) != 146)) {
                    yhz yhzVar2 = (yhz) list.get(iIntValue11);
                    wceVar6.F0(-511647788);
                    s2j.K(yhzVar2, (Function1) obj7, (Function2) obj6, (Function1) obj5, wceVar6, 0);
                    wceVar6.w(false);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ f64(List list, Object obj, Object obj2, Object obj3, byte b) {
        this.b = b;
        this.c = list;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
    }
}
