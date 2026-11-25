package defpackage;

import com.qazaqtour.qazaqtour.ui.homepage.c;
import com.qazaqtour.shared.premium.upsell.ui.embedded.EmbeddedUpsell;
import io.ktor.server.application.Application;
import io.ktor.server.engine.EmbeddedServer;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class lk7 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ lk7(tfg tfgVar, a4e a4eVar) {
        this.b = (byte) 19;
        this.c = tfgVar;
        this.d = a4eVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        wce wceVar;
        byte b = this.b;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        byte b2 = 2;
        boolean z = false;
        final byte b3 = 1;
        Object obj3 = this.d;
        Object obj4 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                nn1.p((qu7) obj4, (Function1) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 1:
                ((Integer) obj2).getClass();
                zi3.b((qj7) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 2:
                ((Integer) obj2).getClass();
                oie.j((oy5) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 3:
                ((Integer) obj2).getClass();
                k48.a((o48) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 4:
                ((Integer) obj2).getClass();
                coj.e((v48) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 5:
                ((Integer) obj2).getClass();
                yqk.p((s48) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 6:
                ((Integer) obj2).getClass();
                hj30.g((ftg) obj4, (o7l) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 7:
                ((Integer) obj2).getClass();
                sm30.f((Double) obj4, (n3l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 8:
                ((Integer) obj2).getClass();
                ((dk8) obj4).e((File) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 9:
                ejy ejyVar = (ejy) obj4;
                qjy qjyVar = (qjy) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zH = wceVar2.h(ejyVar);
                    Object objO0 = wceVar2.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = pqw.b(new ui7(0, ejyVar, ejy.class, "data", "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;", 0, (byte) 22));
                        wceVar2.R0(objO0);
                    }
                    lr8.a(qjyVar, (djy) ((w5x) objO0).getValue(), wceVar2, 0);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 10:
                ((Integer) obj2).getClass();
                lr8.a((qjy) obj4, (djy) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 11:
                tfx tfxVar = (tfx) obj4;
                gh5 gh5Var = (gh5) obj3;
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var2;
                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    eo1.h(null, pwt.b(24.0f), ((ufx) tfxVar).a(wceVar3, 0).a, 0L, null, 8.0f, szr.K(-1430969127, wceVar3, new ux(gh5Var, (byte) 7)), wceVar3, 1769472, 25);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 12:
                ((Integer) obj2).getClass();
                eg4.h((s600) obj4, (Function0) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 13:
                ((Integer) obj2).getClass();
                cm60.l((ul10) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 14:
                ((Integer) obj2).getClass();
                ((do9) obj4).e((fo9) obj3, (rk5) obj, p45.i0(57));
                return Unit.a;
            case 15:
                ((Integer) obj2).getClass();
                hj30.d((x1a) obj4, (o7l) obj3, (rk5) obj, p45.i0(49));
                return Unit.a;
            case 16:
                return EmbeddedServer.dynamicModule$lambda$26((EmbeddedServer) obj4, (String) obj3, (Application) obj, (ClassLoader) obj2);
            case 17:
                List list = (List) obj4;
                gh5 gh5Var2 = (gh5) obj3;
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var3;
                if (wceVar4.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    wceVar4.F0(-1668722999);
                    List<EmbeddedUpsell.SelfManaged> list2 = list;
                    int iA = rjk.a(jz4.q(10, list2));
                    if (iA < 16) {
                        iA = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
                    for (EmbeddedUpsell.SelfManaged selfManaged : list2) {
                        ceh cehVarB = tos.a.b(selfManaged.getClass());
                        wceVar4.A0(556008675, selfManaged);
                        fhv fhvVarD = c6a.d(selfManaged, wceVar4, 0);
                        wceVar4.w(false);
                        linkedHashMap.put(cehVarB, fhvVarD);
                    }
                    wceVar4.w(false);
                    isg.b(c6a.a.a(linkedHashMap), gh5Var2, wceVar4, 0);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 18:
                tn5 tn5Var = (tn5) obj4;
                Function0 function0 = (Function0) obj3;
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var4;
                if (wceVar5.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    o7l o7lVarD = ut3.H0(l7lVar, 0.0f, y29.C, 1).d(new e0g(jy9.p));
                    ny20 ny20Var = tn5Var.d;
                    boolean zH2 = wceVar5.h(function0);
                    Object objO1 = wceVar5.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new aj(function0, (byte) 24);
                        wceVar5.R0(objO1);
                    }
                    szi.A(ny20Var, (Function0) objO1, o7lVarD, wceVar5, 0);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 19:
                tfg tfgVar = (tfg) obj4;
                a4e a4eVar = (a4e) obj3;
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var5;
                if (wceVar6.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    boolean zH3 = wceVar6.h(tfgVar) | wceVar6.h(a4eVar);
                    Object objO2 = wceVar6.o0();
                    if (zH3 || objO2 == pk5Var) {
                        objO2 = new b6a(tfgVar, a4eVar, b2);
                        wceVar6.R0(objO2);
                    }
                    cvt.o((Function1) objO2, wceVar6, 0);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 20:
                ((Integer) obj2).getClass();
                uf30.j((e1d) obj4, (vhi) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 21:
                ((Integer) obj2).getClass();
                uf30.u((b7b) obj4, (Function1) obj3, (rk5) obj, p45.i0(9));
                return Unit.a;
            case 22:
                ((Integer) obj2).getClass();
                hbb.c((hl4) obj4, (Function0) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
            case 23:
                tfg tfgVar2 = (tfg) obj4;
                tfg tfgVar3 = (tfg) obj3;
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var6;
                if (wceVar7.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    aij.c(tfgVar2, lsh.Other.getId(), mjp.b, wceVar7, 384);
                    aij.c(tfgVar3, lsh.National.getId(), ljp.b, wceVar7, 384);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 24:
                v9r v9rVar = (v9r) obj4;
                uhl uhlVar = (uhl) obj3;
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var7;
                if (wceVar8.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    Object objO3 = wceVar8.o0();
                    if (objO3 == pk5Var) {
                        objO3 = new ki7(uhlVar, (byte) 11);
                        wceVar8.R0(objO3);
                    }
                    lwi.s(v9rVar, (Function0) objO3, null, wceVar8, 48);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                final m230 m230Var = (m230) obj4;
                final Function0 function1 = (Function0) obj3;
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar9 = (wce) rk5Var8;
                if (wceVar9.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    uyb uybVar = (uyb) ut3.d0(m230Var.j, wceVar9, 0).getValue();
                    boolean zJ = wceVar9.j(m230Var) | wceVar9.h(function1);
                    Object objO4 = wceVar9.o0();
                    if (zJ || objO4 == pk5Var) {
                        final byte b4 = z ? (byte) 1 : (byte) 0;
                        objO4 = new Function0() { // from class: nkb
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object value;
                                Object value2;
                                byte b5 = b4;
                                Function0 function2 = function1;
                                m230 m230Var2 = m230Var;
                                switch (b5) {
                                    case 0:
                                        s30 s30Var = m230Var2.f;
                                        if (s30Var != null) {
                                            m230Var2.e.a(s30Var.a, gh0.Swipe);
                                        }
                                        m230Var2.f = null;
                                        e6x e6xVar = m230Var2.i;
                                        do {
                                            value = e6xVar.getValue();
                                        } while (!e6xVar.k(value, uyb.h));
                                        function2.invoke();
                                        break;
                                    default:
                                        s30 s30Var2 = m230Var2.f;
                                        if (s30Var2 != null) {
                                            m230Var2.e.a(s30Var2.a, gh0.Swipe);
                                        }
                                        m230Var2.f = null;
                                        e6x e6xVar2 = m230Var2.i;
                                        do {
                                            value2 = e6xVar2.getValue();
                                        } while (!e6xVar2.k(value2, uyb.h));
                                        function2.invoke();
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar9.R0(objO4);
                    }
                    Function0 function2 = (Function0) objO4;
                    boolean zJ2 = wceVar9.j(m230Var) | wceVar9.h(function1);
                    Object objO5 = wceVar9.o0();
                    if (zJ2 || objO5 == pk5Var) {
                        objO5 = new Function0() { // from class: nkb
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                Object value;
                                Object value2;
                                byte b5 = b3;
                                Function0 function3 = function1;
                                m230 m230Var2 = m230Var;
                                switch (b5) {
                                    case 0:
                                        s30 s30Var = m230Var2.f;
                                        if (s30Var != null) {
                                            m230Var2.e.a(s30Var.a, gh0.Swipe);
                                        }
                                        m230Var2.f = null;
                                        e6x e6xVar = m230Var2.i;
                                        do {
                                            value = e6xVar.getValue();
                                        } while (!e6xVar.k(value, uyb.h));
                                        function3.invoke();
                                        break;
                                    default:
                                        s30 s30Var2 = m230Var2.f;
                                        if (s30Var2 != null) {
                                            m230Var2.e.a(s30Var2.a, gh0.Swipe);
                                        }
                                        m230Var2.f = null;
                                        e6x e6xVar2 = m230Var2.i;
                                        do {
                                            value2 = e6xVar2.getValue();
                                        } while (!e6xVar2.k(value2, uyb.h));
                                        function3.invoke();
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                        wceVar9.R0(objO5);
                    }
                    uyb uybVar2 = uyb.h;
                    iym.j(uybVar, m230Var, true, function2, (Function0) objO5, wceVar9, 456);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                c cVar = (c) obj4;
                eeb eebVar = (eeb) obj3;
                rk5 rk5Var9 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                wce wceVar10 = (wce) rk5Var9;
                if (wceVar10.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    oie.l(eebVar, cVar.d.d, cVar.E, cVar.G, null, wceVar10, 0);
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                uyb uybVar3 = (uyb) obj4;
                pyb pybVar = (pyb) obj3;
                rk5 rk5Var10 = (rk5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                wce wceVar11 = (wce) rk5Var10;
                if (wceVar11.t0(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    o7l o7lVarF0 = ut3.F0(phw.e(l7lVar, 1.0f), y29.G);
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarN = yg8.n(o7lVarF0, py8.d.d(wceVar11), bb20.k);
                    x05 x05VarA = v05.a(al6.d, jy9.p, wceVar11, 48);
                    int iHashCode = Long.hashCode(wceVar11.T);
                    q2q q2qVarP = wceVar11.p();
                    o7l o7lVarF = e78.F(wceVar11, o7lVarN);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar11.J0();
                    if (wceVar11.S) {
                        wceVar11.o(vuhVar);
                    } else {
                        wceVar11.U0();
                    }
                    h7z.f(wceVar11, x05VarA, ik5.g);
                    h7z.f(wceVar11, q2qVarP, ik5.f);
                    h7z.b(wceVar11, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar11, ik5.k);
                    h7z.f(wceVar11, o7lVarF, ik5.d);
                    uyb uybVar4 = uyb.h;
                    iym.o(uybVar3, wceVar11, 8);
                    iym.a(uybVar3, wceVar11, 8);
                    wceVar11.F0(831722908);
                    oh3 oh3Var = uybVar3.f;
                    if (oh3Var instanceof lh3) {
                        wceVar11.F0(-228055973);
                        iym.b(uybVar3.a, pybVar, ((lh3) oh3Var).a, wceVar11, 0);
                        wceVar = wceVar11;
                        wceVar.w(false);
                    } else {
                        wceVar = wceVar11;
                        if (Intrinsics.f(oh3Var, nh3.a)) {
                            wceVar.F0(-228047104);
                            iym.d(uybVar3.a, pybVar, uybVar3, wceVar, 512);
                            wceVar.w(false);
                        } else {
                            if (!Intrinsics.f(oh3Var, mh3.a)) {
                                throw yjx.p(wceVar, -228059262, false);
                            }
                            wceVar.F0(-228039998);
                            iym.c(uybVar3.a, pybVar, uybVar3, wceVar, 512);
                            wceVar.w(false);
                        }
                    }
                    wceVar.w(false);
                    wceVar.w(true);
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                ((Integer) obj2).getClass();
                ((yyb) obj4).e((ezb) obj3, (rk5) obj, p45.i0(57));
                return Unit.a;
            default:
                ((Integer) obj2).getClass();
                nat.k((t9c) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                return Unit.a;
        }
    }

    public /* synthetic */ lk7(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    public /* synthetic */ lk7(Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }
}
