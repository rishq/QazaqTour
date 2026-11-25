package defpackage;

import android.content.Context;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z6b implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public z6b(List list, pdo pdoVar, to6 to6Var, e1i e1iVar, Function1 function1) {
        this.b = (byte) 3;
        this.c = list;
        this.e = pdoVar;
        this.d = to6Var;
        this.g = e1iVar;
        this.f = function1;
    }

    /* JADX WARN: Code duplicated, block: B:209:0x0640  */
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
        Object obj5;
        int i3;
        ufx ufxVar;
        int i4;
        int i5;
        Integer numR;
        wce wceVar;
        int i6;
        byte b = this.b;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        Object obj6 = this.c;
        Object obj7 = this.g;
        Object obj8 = this.e;
        Object obj9 = this.d;
        Object obj10 = this.f;
        byte b2 = 0;
        switch (b) {
            case 0:
                exh exhVar = (exh) obj;
                int iIntValue = ((Number) obj2).intValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                vhi vhiVar = (vhi) obj8;
                to6 to6Var = (to6) obj9;
                if ((iIntValue2 & 6) == 0) {
                    i = iIntValue2 | (((wce) rk5Var).h(exhVar) ? 4 : 2);
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
                }
                wce wceVar2 = (wce) rk5Var;
                if (wceVar2.t0(i & 1, (i & 147) != 146)) {
                    t5b t5bVar = (t5b) ((List) obj6).get(iIntValue);
                    wceVar2.F0(1882350961);
                    boolean zJ = wceVar2.j(to6Var) | wceVar2.j(vhiVar) | wceVar2.j(t5bVar);
                    Object objO0 = wceVar2.o0();
                    if (zJ || objO0 == pk5Var) {
                        objO0 = new y6b(to6Var, vhiVar, t5bVar, b2);
                        wceVar2.R0(objO0);
                    }
                    Function1 function1 = (Function1) objO0;
                    boolean zJ2 = wceVar2.j(to6Var) | wceVar2.j(vhiVar) | wceVar2.j(t5bVar);
                    Object objO1 = wceVar2.o0();
                    if (zJ2 || objO1 == pk5Var) {
                        objO1 = new e64(to6Var, vhiVar, t5bVar, (byte) 3);
                        wceVar2.R0(objO1);
                    }
                    tb20.h(t5bVar, function1, (Function0) objO1, (Function1) obj10, exh.a(exhVar, l7lVar, null, 7), wceVar2, 0, 0);
                    if (iIntValue < ((c7b) obj7).a.size() - 1) {
                        wceVar2.F0(1883057295);
                        jy9.t.D(null, null, 0.0f, wceVar2, 0, 7);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(1883126487);
                        wceVar2.w(false);
                    }
                    wceVar2.w(false);
                } else {
                    wceVar2.w0();
                }
                break;
            case 1:
                exh exhVar2 = (exh) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                pz1 pz1Var = (pz1) obj7;
                r6p r6pVar = (r6p) obj10;
                if ((iIntValue4 & 6) == 0) {
                    i2 = iIntValue4 | (((wce) rk5Var2).h(exhVar2) ? 4 : 2);
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= ((wce) rk5Var2).f(iIntValue3) ? 32 : 16;
                }
                wce wceVar3 = (wce) rk5Var2;
                if (wceVar3.t0(i2 & 1, (i2 & 147) != 146)) {
                    x0o x0oVar = (x0o) ((ArrayList) obj6).get(iIntValue3);
                    wceVar3.F0(313053168);
                    if (x0oVar == null) {
                        wceVar3.F0(1949835699);
                        wceVar3.w(false);
                    } else {
                        boolean z = x0oVar instanceof w0o;
                        l7l l7lVar2 = l7l.b;
                        if (z) {
                            wceVar3.F0(313069783);
                            yiz yizVar = ((w0o) x0oVar).a;
                            zfx.b.getClass();
                            shz.e(yizVar, yizVar.o, (ahz) obj9, exh.a(exhVar2, ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, y29.H, 7), null, 7), wceVar3, 0);
                            wceVar3.w(false);
                        } else if (x0oVar instanceof u0o) {
                            wceVar3.F0(313707546);
                            v6p v6pVar = ((u0o) x0oVar).a;
                            lse lseVar = (lse) obj8;
                            boolean zJ3 = wceVar3.j(r6pVar) | wceVar3.h(x0oVar);
                            Object objO2 = wceVar3.o0();
                            if (zJ3 || objO2 == pk5Var) {
                                objO2 = new xjb(r6pVar, x0oVar, b2);
                                wceVar3.R0(objO2);
                            }
                            Function0 function0 = (Function0) objO2;
                            boolean zJ4 = wceVar3.j(r6pVar) | wceVar3.h(x0oVar);
                            Object objO3 = wceVar3.o0();
                            if (zJ4 || objO3 == pk5Var) {
                                objO3 = new xjb(r6pVar, x0oVar, (byte) 1);
                                wceVar3.R0(objO3);
                            }
                            zfx.b.getClass();
                            s2j.m(v6pVar, lseVar, function0, (Function0) objO3, exh.a(exhVar2, ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, y29.H, 7), null, 7), wceVar3, 8, 0);
                            wceVar3.w(false);
                        } else if (x0oVar instanceof t0o) {
                            wceVar3.F0(314615567);
                            qz1 qz1Var = ((t0o) x0oVar).a;
                            boolean zJ5 = wceVar3.j(pz1Var) | wceVar3.h(x0oVar);
                            Object objO4 = wceVar3.o0();
                            if (zJ5 || objO4 == pk5Var) {
                                objO4 = new yjb(pz1Var, x0oVar, b2);
                                wceVar3.R0(objO4);
                            }
                            Function0 function2 = (Function0) objO4;
                            boolean zJ6 = wceVar3.j(pz1Var) | wceVar3.h(x0oVar);
                            Object objO5 = wceVar3.o0();
                            if (zJ6 || objO5 == pk5Var) {
                                objO5 = new yjb(pz1Var, x0oVar, (byte) 1);
                                wceVar3.R0(objO5);
                            }
                            zfx.b.getClass();
                            oie.d(qz1Var, function2, (Function0) objO5, exh.a(exhVar2, ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, y29.H, 7), null, 7), wceVar3, 0);
                            wceVar3.w(false);
                        } else {
                            wceVar3.F0(1949835699);
                            wceVar3.w(false);
                        }
                    }
                    wceVar3.w(false);
                } else {
                    wceVar3.w0();
                }
                break;
            case 2:
                ic1 ic1Var = (ic1) obj;
                nml nmlVar = (nml) obj2;
                rk5 rk5Var3 = (rk5) obj3;
                ((Number) obj4).intValue();
                boolean zF = Intrinsics.f(((nqw) ((gbv) obj6).e).getValue(), (nml) obj9);
                if (!((Boolean) ((uhl) obj10).getValue()).booleanValue() && !zF) {
                    List list = (List) ((w5x) obj7).getValue();
                    ListIterator listIterator = list.listIterator(list.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            Object objPrevious = listIterator.previous();
                            if (Intrinsics.f(nmlVar, (nml) objPrevious)) {
                                obj5 = objPrevious;
                            }
                        } else {
                            obj5 = null;
                        }
                    }
                    nmlVar = (nml) obj5;
                }
                wce wceVar4 = (wce) rk5Var3;
                if (nmlVar == null) {
                    wceVar4.F0(105930796);
                } else {
                    wceVar4.F0(-1520603531);
                    a930.f(nmlVar, (eju) obj8, szr.K(-1263531443, wceVar4, new p49(nmlVar, ic1Var, (byte) 5)), wceVar4, 384);
                }
                wceVar4.w(false);
                break;
            case 3:
                e1i e1iVar = (e1i) obj7;
                exh exhVar3 = (exh) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                rk5 rk5Var4 = (rk5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                if ((iIntValue6 & 6) == 0) {
                    i3 = iIntValue6 | (((wce) rk5Var4).h(exhVar3) ? 4 : 2);
                } else {
                    i3 = iIntValue6;
                }
                if ((iIntValue6 & 48) == 0) {
                    i3 |= ((wce) rk5Var4).f(iIntValue5) ? 32 : 16;
                }
                wce wceVar5 = (wce) rk5Var4;
                if (wceVar5.t0(i3 & 1, (i3 & 147) != 146)) {
                    qdo qdoVar = (qdo) ((List) obj6).get(iIntValue5);
                    wceVar5.F0(-1902597980);
                    if (Intrinsics.f(qdoVar.getDestination(), (pdo) obj8)) {
                        mx8 mx8Var = zfx.a;
                        ufxVar = f29.d;
                    } else {
                        mx8 mx8Var2 = zfx.a;
                        ufxVar = g29.d;
                    }
                    ufx ufxVar2 = ufxVar;
                    vlf vlfVar = vlf.u;
                    cpy label = qdoVar.getLabel();
                    uiy uiyVar = uiy.Size100;
                    boolean zJ7 = wceVar5.j((to6) obj9) | wceVar5.h(e1iVar) | ((((i3 & SyslogConstants.LOG_ALERT) ^ 48) > 32 && wceVar5.f(iIntValue5)) || (i3 & 48) == 32) | wceVar5.h((Function1) obj10) | wceVar5.f(qdoVar.ordinal());
                    Object objO6 = wceVar5.o0();
                    if (zJ7 || objO6 == pk5Var) {
                        e1 e1Var = new e1((to6) obj9, (Function1) obj10, qdoVar, e1iVar, iIntValue5, (byte) 1);
                        wceVar5.R0(e1Var);
                        objO6 = e1Var;
                    }
                    vlfVar.t(label, uiyVar, b.c(l7l.b, false, null, null, (Function0) objO6, 15), false, null, null, null, ufxVar2, null, null, 0, 0, null, 0, wceVar5, 48, 0, 32504);
                    wceVar5.w(false);
                } else {
                    wceVar5.w0();
                }
                break;
            case 4:
                exh exhVar4 = (exh) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                rk5 rk5Var5 = (rk5) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                if ((iIntValue8 & 6) == 0) {
                    i4 = iIntValue8 | (((wce) rk5Var5).h(exhVar4) ? 4 : 2);
                } else {
                    i4 = iIntValue8;
                }
                if ((iIntValue8 & 48) == 0) {
                    i4 |= ((wce) rk5Var5).f(iIntValue7) ? 32 : 16;
                }
                wce wceVar6 = (wce) rk5Var5;
                if (wceVar6.t0(i4 & 1, (i4 & 147) != 146)) {
                    ukl uklVar = (ukl) ((List) obj6).get(iIntValue7);
                    wceVar6.F0(-1651776593);
                    o7l o7lVarO = phw.o(hzg.i(l7lVar, pwt.b(12.0f)), 130.0f, 185.0f);
                    mx8 mx8Var3 = zfx.a;
                    o7l o7lVarN = yg8.n(o7lVarO, ry8.d.d(wceVar6), bb20.k);
                    boolean zH = ((((i4 & SyslogConstants.LOG_ALERT) ^ 48) > 32 && wceVar6.f(iIntValue7)) || (i4 & 48) == 32) | wceVar6.h((Function2) obj8) | wceVar6.h(uklVar) | wceVar6.j((to6) obj9) | wceVar6.h((e1i) obj10);
                    Object objO7 = wceVar6.o0();
                    if (zH || objO7 == pk5Var) {
                        objO7 = new e1((Function2) obj8, uklVar, iIntValue7, (to6) obj9, (e1i) obj10);
                        i5 = iIntValue7;
                        wceVar6.R0(objO7);
                    } else {
                        i5 = iIntValue7;
                    }
                    Integer num = (Integer) obj7;
                    o7l o7lVarQ = yg8.Q(b.c(o7lVarN, false, null, null, (Function0) objO7, 15), num != null && num.intValue() == i5, th5.f, wceVar6, 0);
                    zfx.b.getClass();
                    float f = y29.C;
                    o7l o7lVarF0 = ut3.F0(o7lVarQ, f);
                    x05 x05VarA = v05.a(al6.d, jy9.o, wceVar6, 0);
                    int iHashCode = Long.hashCode(wceVar6.T);
                    q2q q2qVarP = wceVar6.p();
                    o7l o7lVarF = e78.F(wceVar6, o7lVarF0);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar6.J0();
                    if (wceVar6.S) {
                        wceVar6.o(vuhVar);
                    } else {
                        wceVar6.U0();
                    }
                    h7z.f(wceVar6, x05VarA, ik5.g);
                    h7z.f(wceVar6, q2qVarP, ik5.f);
                    h7z.b(wceVar6, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar6, ik5.k);
                    h7z.f(wceVar6, o7lVarF, ik5.d);
                    n6p n6pVar = uklVar.c;
                    if (n6pVar == null) {
                        wceVar6.F0(-328401664);
                        wceVar6.w(false);
                        numR = null;
                    } else {
                        wceVar6.F0(-980424927);
                        numR = p9q.R(n6pVar, (Context) wceVar6.n(AndroidCompositionLocals_androidKt.b));
                        wceVar6.w(false);
                    }
                    if (numR == null) {
                        wceVar6.F0(-328305440);
                        wceVar6.w(false);
                        wceVar = wceVar6;
                    } else {
                        wceVar6.F0(-328305439);
                        oo3.h(cn3.o0(numR.intValue(), wceVar6, 0), null, null, null, null, 0.0f, null, wceVar6, 56, 124);
                        wceVar = wceVar6;
                        wceVar.w(false);
                    }
                    e78.d(wceVar, phw.g(l7lVar, y29.E));
                    vlf vlfVar2 = vlf.u;
                    apy apyVar = new apy(d6e.i(uklVar.a, "Id: "));
                    l29 l29Var = l29.d;
                    uiy uiyVar2 = uiy.Size150;
                    wce wceVar7 = wceVar;
                    vlfVar2.I(apyVar, phw.e(l7lVar, 1.0f), new uhy(3), l29Var, uiyVar2, 0, 0, null, null, null, wceVar7, 24624, 0, 992);
                    e78.d(wceVar, phw.g(l7lVar, f));
                    vlfVar2.I(new apy(fbu.f(uklVar.d, "Views: ")), phw.e(l7lVar, 1.0f), new uhy(3), l29Var, uiyVar2, 0, 0, null, null, null, wceVar7, 24624, 0, 992);
                    wceVar.w(true);
                    wceVar.w(false);
                } else {
                    wceVar6.w0();
                }
                break;
            default:
                exh exhVar5 = (exh) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                rk5 rk5Var6 = (rk5) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                Function1 function3 = (Function1) obj7;
                Function1 function4 = (Function1) obj8;
                Function1 function5 = (Function1) obj10;
                if ((iIntValue10 & 6) == 0) {
                    i6 = iIntValue10 | (((wce) rk5Var6).h(exhVar5) ? 4 : 2);
                } else {
                    i6 = iIntValue10;
                }
                if ((iIntValue10 & 48) == 0) {
                    i6 |= ((wce) rk5Var6).f(iIntValue9) ? 32 : 16;
                }
                wce wceVar8 = (wce) rk5Var6;
                if (wceVar8.t0(i6 & 1, (i6 & 147) != 146)) {
                    o4q o4qVar = (o4q) ((List) obj6).get(iIntValue9);
                    wceVar8.F0(-1449736416);
                    boolean zContains = ((Set) obj9).contains(Long.valueOf(o4qVar.a));
                    boolean zH2 = wceVar8.h(function5) | wceVar8.h(o4qVar);
                    Object objO8 = wceVar8.o0();
                    if (zH2 || objO8 == pk5Var) {
                        objO8 = new w3q(function5, o4qVar, (byte) 0);
                        wceVar8.R0(objO8);
                    }
                    Function0 function6 = (Function0) objO8;
                    boolean zH3 = wceVar8.h(function4) | wceVar8.h(o4qVar);
                    Object objO9 = wceVar8.o0();
                    if (zH3 || objO9 == pk5Var) {
                        objO9 = new w3q(function4, o4qVar, (byte) 1);
                        wceVar8.R0(objO9);
                    }
                    Function0 function7 = (Function0) objO9;
                    boolean zH4 = wceVar8.h(function3) | wceVar8.h(o4qVar);
                    Object objO10 = wceVar8.o0();
                    if (zH4 || objO10 == pk5Var) {
                        objO10 = new w3q(function3, o4qVar, (byte) 2);
                        wceVar8.R0(objO10);
                    }
                    qri.i(o4qVar, zContains, function6, function7, (Function0) objO10, null, wceVar8, 0);
                    wceVar8.w(false);
                } else {
                    wceVar8.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ z6b(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.g = obj5;
    }

    public z6b(List list, Set set, Function1 function1, Function1 function2, Function1 function3) {
        this.b = (byte) 5;
        this.c = list;
        this.d = set;
        this.f = function1;
        this.e = function2;
        this.g = function3;
    }

    public z6b(List list, Function2 function2, to6 to6Var, e1i e1iVar, Integer num) {
        this.b = (byte) 4;
        this.c = list;
        this.e = function2;
        this.d = to6Var;
        this.f = e1iVar;
        this.g = num;
    }
}
