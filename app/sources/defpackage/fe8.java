package defpackage;

import android.content.Context;
import androidx.compose.foundation.b;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fe8 implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ List c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fe8(List list, Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = list;
        this.d = obj;
        this.e = obj2;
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
        int i7;
        int i8;
        int i9;
        int i10;
        byte b = this.b;
        byte b2 = 8;
        l7l l7lVar = l7l.b;
        Object obj5 = this.d;
        pk5 pk5Var = qk5.a;
        List list = this.c;
        Object obj6 = this.e;
        byte b3 = 2;
        byte b4 = 0;
        byte b5 = 1;
        b5 = 1;
        switch (b) {
            case 0:
                exh exhVar = (exh) obj;
                int iIntValue = ((Number) obj2).intValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                Function1 function1 = (Function1) obj6;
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
                    je8 je8Var = (je8) list.get(iIntValue);
                    wceVar.F0(-842849796);
                    boolean z = iIntValue == ((ke8) obj5).b;
                    boolean zH = ((((i & SyslogConstants.LOG_ALERT) ^ 48) > 32 && wceVar.f(iIntValue)) || (i & 48) == 32) | wceVar.h(function1);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new cr(function1, iIntValue, (byte) 1);
                        wceVar.R0(objO0);
                    }
                    mwr.i(je8Var, z, (Function0) objO0, wceVar, 0);
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                exh exhVar2 = (exh) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                qqu qquVar = (qqu) obj5;
                if ((iIntValue4 & 6) == 0) {
                    i2 = iIntValue4 | (((wce) rk5Var2).h(exhVar2) ? 4 : 2);
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= ((wce) rk5Var2).f(iIntValue3) ? 32 : 16;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
                    ylu yluVar = (ylu) list.get(iIntValue3);
                    wceVar2.F0(-833653114);
                    boolean zJ = wceVar2.j(qquVar) | wceVar2.h(yluVar);
                    Object objO1 = wceVar2.o0();
                    if (zJ || objO1 == pk5Var) {
                        objO1 = new vo9(qquVar, yluVar, b4);
                        wceVar2.R0(objO1);
                    }
                    Function0 function0 = (Function0) objO1;
                    boolean zJ2 = wceVar2.j(qquVar) | wceVar2.h(yluVar);
                    Object objO2 = wceVar2.o0();
                    if (zJ2 || objO2 == pk5Var) {
                        objO2 = new vo9(qquVar, yluVar, b5);
                        wceVar2.R0(objO2);
                    }
                    Function0 function2 = (Function0) objO2;
                    zfx.b.getClass();
                    o7l o7lVarA = exh.a(exhVar2, ut3.J0(l7l.b, 0.0f, 0.0f, 0.0f, y29.G, 7), null, 7);
                    if (yluVar != null) {
                        if (yluVar instanceof wlu) {
                            wceVar2.F0(-833345719);
                            waj.C(((wlu) yluVar).b, o7lVarA, null, function2, function0, wceVar2, 0, 4);
                            wceVar2.w(false);
                        } else if (yluVar instanceof vlu) {
                            wceVar2.F0(1081507074);
                            s2j.m(((vlu) yluVar).b, (lse) obj6, function0, function2, o7lVarA, wceVar2, 8, 0);
                            wceVar2.w(false);
                        } else if (yluVar instanceof tlu) {
                            wceVar2.F0(1081519787);
                            oie.d(((tlu) yluVar).b, function0, function2, o7lVarA, wceVar2, 0);
                            wceVar2.w(false);
                        } else if (yluVar instanceof ulu) {
                            wceVar2.F0(-832304243);
                            ulu uluVar = (ulu) yluVar;
                            waj.f(dsj.a(uluVar.b, uluVar.c.a(wceVar2)), o7lVarA, 0.0f, va4.Default, null, null, function2, function0, wceVar2, 3072, 52);
                            wceVar2.w(false);
                        } else if (yluVar instanceof xlu) {
                            wceVar2.F0(-831885309);
                            xlu xluVar = (xlu) yluVar;
                            waj.a(eg.a(xluVar.b, xluVar.c.a(wceVar2)), o7lVarA, 0.0f, va4.Default, null, null, function2, function0, wceVar2, 3072, 52);
                            wceVar2.w(false);
                        }
                        wceVar2.w(false);
                    }
                    throw yjx.p(wceVar2, 1081495363, false);
                }
                wceVar2.w0();
                return Unit.a;
            case 2:
                exh exhVar3 = (exh) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                rk5 rk5Var3 = (rk5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                if ((iIntValue6 & 6) == 0) {
                    i3 = iIntValue6 | (((wce) rk5Var3).h(exhVar3) ? 4 : 2);
                } else {
                    i3 = iIntValue6;
                }
                if ((iIntValue6 & 48) == 0) {
                    i3 |= ((wce) rk5Var3).f(iIntValue5) ? 32 : 16;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(i3 & 1, (i3 & 147) != 146)) {
                    vff vffVar = (vff) list.get(iIntValue5);
                    wceVar3.F0(-149052958);
                    boolean zH2 = wceVar3.h(vffVar);
                    Object objO3 = wceVar3.o0();
                    Object obj7 = objO3;
                    if (zH2 || objO3 == pk5Var) {
                        y5 y5Var = new y5((c4e) obj6, vffVar, iIntValue5, (byte) 2);
                        wceVar3.R0(y5Var);
                        obj7 = y5Var;
                    }
                    Function0 function3 = (Function0) obj7;
                    ta20.f(b.c(ln1.Z(l7lVar, new z0i((e1i) obj5, iIntValue5, b5)), false, null, null, function3, 15), vffVar.b, new o05(vffVar.c).c(wceVar3), vffVar.d, function3, wceVar3, 0);
                    wceVar3.w(false);
                } else {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                exh exhVar4 = (exh) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                rk5 rk5Var4 = (rk5) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                if ((iIntValue8 & 6) == 0) {
                    i4 = iIntValue8 | (((wce) rk5Var4).h(exhVar4) ? 4 : 2);
                } else {
                    i4 = iIntValue8;
                }
                if ((iIntValue8 & 48) == 0) {
                    i4 |= ((wce) rk5Var4).f(iIntValue7) ? 32 : 16;
                }
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(i4 & 1, (i4 & 147) != 146)) {
                    zff zffVar = (zff) list.get(iIntValue7);
                    wceVar4.F0(-58018977);
                    Object[] objArr = new Object[0];
                    String strValueOf = String.valueOf(zffVar.a);
                    if ((((i4 & SyslogConstants.LOG_ALERT) ^ 48) <= 32 || !wceVar4.f(iIntValue7)) && (i4 & 48) != 32) {
                        b5 = 0;
                    }
                    Object objO4 = wceVar4.o0();
                    Object obj8 = objO4;
                    if (b5 != 0 || objO4 == pk5Var) {
                        wdf wdfVar = new wdf(iIntValue7);
                        wceVar4.R0(wdfVar);
                        obj8 = wdfVar;
                    }
                    uhl uhlVar = (uhl) al6.K0(objArr, null, strValueOf, (Function0) obj8, wceVar4, 0, 2);
                    boolean zH3 = wceVar4.h(zffVar);
                    Object objO5 = wceVar4.o0();
                    Object obj9 = objO5;
                    if (zH3 || objO5 == pk5Var) {
                        ydf ydfVar = new ydf((Function2) obj5, zffVar, iIntValue7, uhlVar);
                        wceVar4.R0(ydfVar);
                        obj9 = ydfVar;
                    }
                    Function0 function4 = (Function0) obj9;
                    boolean zH4 = wceVar4.h(zffVar);
                    Object objO6 = wceVar4.o0();
                    Object obj10 = objO6;
                    if (zH4 || objO6 == pk5Var) {
                        xdf xdfVar = new xdf((c4e) obj6, iIntValue7);
                        wceVar4.R0(xdfVar);
                        obj10 = xdfVar;
                    }
                    a4e a4eVar = (a4e) obj10;
                    int iO = u84.O(48.0f, wceVar4);
                    String str = zffVar.b;
                    String str2 = zffVar.c;
                    String str3 = zffVar.d;
                    String strQ = nw4.q(iO, iO, zffVar.f);
                    strQ.getClass();
                    gn1.q(str, str2, str3, strQ, ((Boolean) uhlVar.getValue()).booleanValue(), zffVar.g, function4, a4eVar, wceVar4, 6);
                    wceVar4.w(false);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 4:
                exh exhVar5 = (exh) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                rk5 rk5Var5 = (rk5) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                aoh aohVar = (aoh) obj6;
                if ((iIntValue10 & 6) == 0) {
                    i5 = iIntValue10 | (((wce) rk5Var5).h(exhVar5) ? 4 : 2);
                } else {
                    i5 = iIntValue10;
                }
                if ((iIntValue10 & 48) == 0) {
                    i5 |= ((wce) rk5Var5).f(iIntValue9) ? 32 : 16;
                }
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(i5 & 1, (i5 & 147) != 146)) {
                    joh johVar = (joh) list.get(iIntValue9);
                    wceVar5.F0(980779903);
                    String str4 = johVar.a;
                    str4.getClass();
                    boolean zContains = ((ooh) obj5).b.b.contains(str4);
                    boolean zJ3 = wceVar5.j(aohVar) | wceVar5.h(johVar);
                    Object objO7 = wceVar5.o0();
                    Object obj11 = objO7;
                    if (zJ3 || objO7 == pk5Var) {
                        y5h y5hVar = new y5h(aohVar, johVar, (byte) 8);
                        wceVar5.R0(y5hVar);
                        obj11 = y5hVar;
                    }
                    yqk.m(johVar, zContains, (Function0) obj11, null, wceVar5, 0);
                    wceVar5.w(false);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 5:
                iwh iwhVar = (iwh) obj;
                int iIntValue11 = ((Number) obj2).intValue();
                rk5 rk5Var6 = (rk5) obj3;
                int iIntValue12 = ((Number) obj4).intValue();
                Function1 function5 = (Function1) obj6;
                if ((iIntValue12 & 6) == 0) {
                    i6 = iIntValue12 | (((wce) rk5Var6).h(iwhVar) ? 4 : 2);
                } else {
                    i6 = iIntValue12;
                }
                if ((iIntValue12 & 48) == 0) {
                    i6 |= ((wce) rk5Var6).f(iIntValue11) ? 32 : 16;
                }
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(i6 & 1, (i6 & 147) != 146)) {
                    sli sliVar = (sli) list.get(iIntValue11);
                    wceVar6.F0(988209031);
                    boolean zH5 = wceVar6.h(function5) | wceVar6.h(sliVar);
                    Object objO8 = wceVar6.o0();
                    Object obj12 = objO8;
                    if (zH5 || objO8 == pk5Var) {
                        y5h y5hVar2 = new y5h(function5, sliVar, (byte) 12);
                        wceVar6.R0(y5hVar2);
                        obj12 = y5hVar2;
                    }
                    tb20.p(sliVar, (Function0) obj12, (Function0) obj5, iwh.a(iwhVar), wceVar6, 0);
                    wceVar6.w(false);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 6:
                exh exhVar6 = (exh) obj;
                int iIntValue13 = ((Number) obj2).intValue();
                rk5 rk5Var7 = (rk5) obj3;
                int iIntValue14 = ((Number) obj4).intValue();
                Context context = (Context) obj6;
                if ((iIntValue14 & 6) == 0) {
                    i7 = iIntValue14 | (((wce) rk5Var7).h(exhVar6) ? 4 : 2);
                } else {
                    i7 = iIntValue14;
                }
                if ((iIntValue14 & 48) == 0) {
                    i7 |= ((wce) rk5Var7).f(iIntValue13) ? 32 : 16;
                }
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(i7 & 1, (i7 & 147) != 146)) {
                    wkg wkgVar = (wkg) list.get(iIntValue13);
                    wceVar7.F0(-2003961532);
                    wkg wkgVar2 = (wkg) CollectionsKt.W(iIntValue13 - 1, (tfg) obj5);
                    boolean z2 = wkgVar2 != null && wkgVar2.getClass() == wkgVar.getClass();
                    boolean zJ4 = wceVar7.j(context);
                    Object objO9 = wceVar7.o0();
                    if (zJ4 || objO9 == pk5Var) {
                        objO9 = new d4p(context, b4);
                        wceVar7.R0(objO9);
                    }
                    syi.d(wkgVar, z2, (Function1) objO9, wceVar7, 0);
                    wceVar7.w(false);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 7:
                exh exhVar7 = (exh) obj;
                int iIntValue15 = ((Number) obj2).intValue();
                rk5 rk5Var8 = (rk5) obj3;
                int iIntValue16 = ((Number) obj4).intValue();
                iou iouVar = (iou) obj6;
                trw trwVar = (trw) obj5;
                if ((iIntValue16 & 6) == 0) {
                    i8 = iIntValue16 | (((wce) rk5Var8).h(exhVar7) ? 4 : 2);
                } else {
                    i8 = iIntValue16;
                }
                if ((iIntValue16 & 48) == 0) {
                    i8 |= ((wce) rk5Var8).f(iIntValue15) ? 32 : 16;
                }
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(i8 & 1, (i8 & 147) != 146)) {
                    you youVar = (you) ((tfg) list).b.get(iIntValue15);
                    wceVar8.F0(-316931439);
                    boolean zH6 = wceVar8.h(trwVar) | wceVar8.h(iouVar) | wceVar8.h(youVar);
                    Object objO10 = wceVar8.o0();
                    Object obj13 = objO10;
                    if (zH6 || objO10 == pk5Var) {
                        e64 e64Var = new e64(trwVar, iouVar, youVar, b2);
                        wceVar8.R0(e64Var);
                        obj13 = e64Var;
                    }
                    e9j.s(youVar, (Function0) obj13, null, wceVar8, 0);
                    wceVar8.w(false);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 8:
                exh exhVar8 = (exh) obj;
                int iIntValue17 = ((Number) obj2).intValue();
                rk5 rk5Var9 = (rk5) obj3;
                int iIntValue18 = ((Number) obj4).intValue();
                Function1 function6 = (Function1) obj6;
                Function2 function7 = (Function2) obj5;
                if ((iIntValue18 & 6) == 0) {
                    i9 = iIntValue18 | (((wce) rk5Var9).h(exhVar8) ? 4 : 2);
                } else {
                    i9 = iIntValue18;
                }
                if ((iIntValue18 & 48) == 0) {
                    i9 |= ((wce) rk5Var9).f(iIntValue17) ? 32 : 16;
                }
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(i9 & 1, (i9 & 147) != 146)) {
                    a7y a7yVar = (a7y) ((ArrayList) list).get(iIntValue17);
                    wceVar9.F0(1597754409);
                    boolean zH7 = wceVar9.h(function7) | wceVar9.h(a7yVar);
                    Object objO11 = wceVar9.o0();
                    Object obj14 = objO11;
                    if (zH7 || objO11 == pk5Var) {
                        x4w x4wVar = new x4w(function7, a7yVar, b5);
                        wceVar9.R0(x4wVar);
                        obj14 = x4wVar;
                    }
                    Function0 function8 = (Function0) obj14;
                    boolean zH8 = wceVar9.h(function6) | wceVar9.h(a7yVar);
                    Object objO12 = wceVar9.o0();
                    Object obj15 = objO12;
                    if (zH8 || objO12 == pk5Var) {
                        x4w x4wVar2 = new x4w(function6, a7yVar, b3);
                        wceVar9.R0(x4wVar2);
                        obj15 = x4wVar2;
                    }
                    u8o.h(a7yVar, function8, (Function0) obj15, exh.a(exhVar8, l7lVar, null, 7), wceVar9, 0);
                    wceVar9.w(false);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            default:
                exh exhVar9 = (exh) obj;
                int iIntValue19 = ((Number) obj2).intValue();
                rk5 rk5Var10 = (rk5) obj3;
                int iIntValue20 = ((Number) obj4).intValue();
                Function1 function9 = (Function1) obj6;
                if ((iIntValue20 & 6) == 0) {
                    i10 = iIntValue20 | (((wce) rk5Var10).h(exhVar9) ? 4 : 2);
                } else {
                    i10 = iIntValue20;
                }
                if ((iIntValue20 & 48) == 0) {
                    i10 |= ((wce) rk5Var10).f(iIntValue19) ? 32 : 16;
                }
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(i10 & 1, (i10 & 147) != 146)) {
                    cu00 cu00Var = (cu00) list.get(iIntValue19);
                    wceVar10.F0(1526531736);
                    boolean zH9 = wceVar10.h(function9) | wceVar10.j(cu00Var);
                    Object objO13 = wceVar10.o0();
                    Object obj16 = objO13;
                    if (zH9 || objO13 == pk5Var) {
                        x4w x4wVar3 = new x4w(function9, cu00Var, (byte) 5);
                        wceVar10.R0(x4wVar3);
                        obj16 = x4wVar3;
                    }
                    waj.I(cu00Var, (Function0) obj16, null, wceVar10, 0);
                    if (iIntValue19 < ((fu00) ((hu00) obj5)).a.size() - 1) {
                        wceVar10.F0(1526651860);
                        jy9.t.D(null, null, 0.0f, wceVar10, 0, 7);
                        wceVar10.w(false);
                    } else {
                        wceVar10.F0(1526721052);
                        wceVar10.w(false);
                    }
                    wceVar10.w(false);
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
        }
    }

    public /* synthetic */ fe8(List list, Function1 function1, Object obj, byte b) {
        this.b = b;
        this.c = list;
        this.e = function1;
        this.d = obj;
    }
}
