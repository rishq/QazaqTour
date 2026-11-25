package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.shared.tooltips.domain.Tooltip;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class g01 implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ List c;
    public final /* synthetic */ Object d;

    public /* synthetic */ g01(List list, Object obj, byte b) {
        this.b = b;
        this.c = list;
        this.d = obj;
    }

    /* JADX WARN: Code duplicated, block: B:84:0x0318  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v29 */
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
        ?? r10;
        Object obj5;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8;
        o7l o7lVarZ;
        int i9;
        bfi zeiVar;
        int i10;
        ?? r5;
        Object obj6;
        int i11;
        ufx ufxVar;
        Object obj7;
        byte b = this.b;
        l7l l7lVar = l7l.b;
        pk5 pk5Var = qk5.a;
        List list = this.c;
        Object obj8 = this.d;
        byte b2 = 16;
        switch (b) {
            case 0:
                exh exhVar = (exh) obj;
                int iIntValue = ((Number) obj2).intValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                sqw sqwVar = (sqw) obj8;
                if ((iIntValue2 & 6) == 0) {
                    i = iIntValue2 | (((wce) rk5Var).h(exhVar) ? 4 : 2);
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= ((wce) rk5Var).f(iIntValue) ? (byte) 32 : (byte) 16;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(i & 1, (i & 147) != 146)) {
                    o01 o01Var = (o01) list.get(iIntValue);
                    wceVar.F0(1677632932);
                    boolean zF = Intrinsics.f(sqwVar.get(Integer.valueOf(iIntValue)), Boolean.TRUE);
                    boolean z2 = (((i & SyslogConstants.LOG_ALERT) ^ 48) > 32 && wceVar.f(iIntValue)) || (i & 48) == 32;
                    Object objO0 = wceVar.o0();
                    if (z2 || objO0 == pk5Var) {
                        r10 = 0;
                        e01 e01Var = new e01(sqwVar, iIntValue, false ? 1 : 0);
                        wceVar.R0(e01Var);
                        obj5 = e01Var;
                    } else {
                        r10 = 0;
                        obj5 = objO0;
                    }
                    u84.l(o01Var, zF, (Function0) obj5, wceVar, r10);
                    jy9.t.D(null, null, 0.0f, wceVar, 0, 7);
                    wceVar.w(r10);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                exh exhVar2 = (exh) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                Function2 function2 = (Function2) obj8;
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
                    ca4 ca4Var = (ca4) ((tfg) list).b.get(iIntValue3);
                    wceVar2.F0(-668130179);
                    String str = ca4Var.a;
                    String str2 = ca4Var.b;
                    String str3 = ca4Var.c;
                    boolean zH = wceVar2.h(function2) | wceVar2.j(ca4Var);
                    Object objO1 = wceVar2.o0();
                    Object obj9 = objO1;
                    if (zH || objO1 == pk5Var) {
                        x5 x5Var = new x5(function2, ca4Var, (byte) 5);
                        wceVar2.R0(x5Var);
                        obj9 = x5Var;
                    }
                    fos.e(str, str2, str3, (Function0) obj9, null, wceVar2, 0);
                    wceVar2.w(false);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                exh exhVar3 = (exh) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                rk5 rk5Var3 = (rk5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                lf7 lf7Var = (lf7) obj8;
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
                    di7 di7Var = (di7) list.get(iIntValue5);
                    wceVar3.F0(1080786392);
                    boolean zH2 = wceVar3.h(lf7Var);
                    Object objO2 = wceVar3.o0();
                    if (zH2 || objO2 == pk5Var) {
                        objO2 = new c1(lf7Var, (byte) 9);
                        wceVar3.R0(objO2);
                    }
                    cm60.h(di7Var, (Function1) objO2, wceVar3, 0);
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
                    kf8 kf8Var = (kf8) list.get(iIntValue7);
                    wceVar4.F0(-1080938637);
                    String str4 = (String) ((nqw) ((lf8) obj8).a).getValue();
                    kf8Var.getClass();
                    str4.getClass();
                    wce wceVar5 = wceVar4;
                    tfg tfgVar = (tfg) ut3.c0(new a9(kf8Var.c(wceVar4, 8), str4, (byte) 27), isg.H(new f9v[0]), null, wceVar5, 0, 2).getValue();
                    fav favVar = kf8Var.a;
                    tfgVar.getClass();
                    wceVar5.F0(-1841371238);
                    if (tfgVar.b.isEmpty()) {
                        z = false;
                        wceVar5.F0(-967213080);
                        wceVar5.w(false);
                    } else {
                        wceVar5.F0(-968131796);
                        o7l o7lVarE = phw.e(l7lVar, 1.0f);
                        x05 x05VarA = v05.a(al6.d, jy9.o, wceVar5, 0);
                        int iHashCode = Long.hashCode(wceVar5.T);
                        q2q q2qVarP = wceVar5.p();
                        o7l o7lVarF = e78.F(wceVar5, o7lVarE);
                        jk5.j0.getClass();
                        vuh vuhVar = ik5.b;
                        wceVar5.J0();
                        if (wceVar5.S) {
                            wceVar5.o(vuhVar);
                        } else {
                            wceVar5.U0();
                        }
                        h7z.f(wceVar5, x05VarA, ik5.g);
                        h7z.f(wceVar5, q2qVarP, ik5.f);
                        h7z.b(wceVar5, Integer.valueOf(iHashCode), ik5.j);
                        h7z.e(wceVar5, ik5.k);
                        h7z.f(wceVar5, o7lVarF, ik5.d);
                        String strB = kf8Var.b();
                        boolean zBooleanValue = ((Boolean) favVar.a.getValue()).booleanValue();
                        boolean zJ = wceVar5.j(kf8Var);
                        Object objO3 = wceVar5.o0();
                        if (zJ || objO3 == pk5Var) {
                            objO3 = new p37(kf8Var, (byte) 10);
                            wceVar5.R0(objO3);
                        }
                        r9j.u(strB, zBooleanValue, (Function0) objO3, kf8Var.a(), wceVar5, 0);
                        j740.b(y05.a, ((Boolean) favVar.a.getValue()).booleanValue(), phw.e(l7lVar, 1.0f), bpa.e(uq50.o0(250, 0, null, 6), null, 14), bpa.l(uq50.o0(250, 0, null, 6), null, 14), null, szr.K(-1837793647, wceVar5, new gf8(tfgVar, (byte) 0)), wceVar5, 1600902, 16);
                        jy9.t.D(null, null, 0.0f, wceVar5, 0, 7);
                        wceVar5 = wceVar5;
                        wceVar5.w(true);
                        z = false;
                        wceVar5.w(false);
                    }
                    wceVar5.w(z);
                    wceVar5.w(z);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 4:
                exh exhVar5 = (exh) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                rk5 rk5Var5 = (rk5) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                if ((iIntValue10 & 6) == 0) {
                    i5 = iIntValue10 | (((wce) rk5Var5).h(exhVar5) ? 4 : 2);
                } else {
                    i5 = iIntValue10;
                }
                if ((iIntValue10 & 48) == 0) {
                    i5 |= ((wce) rk5Var5).f(iIntValue9) ? 32 : 16;
                }
                wce wceVar6 = (wce) rk5Var5;
                if (wceVar6.t0(i5 & 1, (i5 & 147) != 146)) {
                    yff yffVar = (yff) list.get(iIntValue9);
                    wceVar6.F0(1693046096);
                    boolean zH3 = wceVar6.h(yffVar);
                    Object objO4 = wceVar6.o0();
                    Object obj10 = objO4;
                    if (zH3 || objO4 == pk5Var) {
                        y5 y5Var = new y5((a4e) obj8, yffVar, iIntValue9, (byte) 1);
                        wceVar6.R0(y5Var);
                        obj10 = y5Var;
                    }
                    mcj.h(yffVar.b, yffVar.c, yffVar.d, yffVar.e, (Function0) obj10, wceVar6, 0);
                    wceVar6.w(false);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 5:
                exh exhVar6 = (exh) obj;
                int iIntValue11 = ((Number) obj2).intValue();
                rk5 rk5Var6 = (rk5) obj3;
                int iIntValue12 = ((Number) obj4).intValue();
                if ((iIntValue12 & 6) == 0) {
                    i6 = iIntValue12 | (((wce) rk5Var6).h(exhVar6) ? 4 : 2);
                } else {
                    i6 = iIntValue12;
                }
                if ((iIntValue12 & 48) == 0) {
                    i6 |= ((wce) rk5Var6).f(iIntValue11) ? 32 : 16;
                }
                wce wceVar7 = (wce) rk5Var6;
                if (wceVar7.t0(i6 & 1, (i6 & 147) != 146)) {
                    ((Number) list.get(iIntValue11)).intValue();
                    wceVar7.F0(-1851291330);
                    e1i e1iVar = (e1i) obj8;
                    e1iVar.getClass();
                    ta20.g(ln1.Z(l7lVar, new z0i(e1iVar, iIntValue11, (byte) 1)), wceVar7, 0);
                    wceVar7.w(false);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 6:
                iwh iwhVar = (iwh) obj;
                int iIntValue13 = ((Number) obj2).intValue();
                rk5 rk5Var7 = (rk5) obj3;
                int iIntValue14 = ((Number) obj4).intValue();
                if ((iIntValue14 & 6) == 0) {
                    i7 = iIntValue14 | (((wce) rk5Var7).h(iwhVar) ? 4 : 2);
                } else {
                    i7 = iIntValue14;
                }
                if ((iIntValue14 & 48) == 0) {
                    i7 |= ((wce) rk5Var7).f(iIntValue13) ? 32 : 16;
                }
                wce wceVar8 = (wce) rk5Var7;
                if (wceVar8.t0(i7 & 1, (i7 & 147) != 146)) {
                    p5f p5fVar = (p5f) ((tfg) list).b.get(iIntValue13);
                    wceVar8.F0(280962869);
                    keh.o(p5fVar, (q5f) obj8, wceVar8, 0);
                    wceVar8.w(false);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 7:
                exh exhVar7 = (exh) obj;
                int iIntValue15 = ((Number) obj2).intValue();
                rk5 rk5Var8 = (rk5) obj3;
                int iIntValue16 = ((Number) obj4).intValue();
                xp9 xp9Var = (xp9) obj8;
                if ((iIntValue16 & 6) == 0) {
                    i8 = iIntValue16 | (((wce) rk5Var8).h(exhVar7) ? 4 : 2);
                } else {
                    i8 = iIntValue16;
                }
                if ((iIntValue16 & 48) == 0) {
                    i8 |= ((wce) rk5Var8).f(iIntValue15) ? 32 : 16;
                }
                wce wceVar9 = (wce) rk5Var8;
                if (wceVar9.t0(i8 & 1, (i8 & 147) != 146)) {
                    Object obj11 = ((tfg) list).b.get(iIntValue15);
                    wceVar9.F0(-564298078);
                    Integer num = (Integer) ((nqw) xp9Var.d).getValue();
                    if (num != null && num.intValue() == iIntValue15) {
                        wceVar9.F0(-564245472);
                        o7l o7lVarM = ga20.m(l7lVar, 1.0f);
                        boolean zJ2 = wceVar9.j(xp9Var);
                        Object objO5 = wceVar9.o0();
                        if (zJ2 || objO5 == pk5Var) {
                            objO5 = new c1(xp9Var, b2);
                            wceVar9.R0(objO5);
                        }
                        o7lVarZ = ln1.Z(o7lVarM, (Function1) objO5);
                        wceVar9.w(false);
                    } else {
                        wceVar9.F0(-564079002);
                        wceVar9.w(false);
                        o7lVarZ = l7lVar;
                    }
                    yr4 yr4Var = (yr4) obj11;
                    wceVar9.F0(-1185597528);
                    o7l o7lVarE2 = phw.e(o7lVarZ, 1.0f);
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarM2 = uq50.m(yg8.n(o7lVarE2, ry8.d.d(wceVar9), pwt.b(16.0f)), 1.0f, py8.d.d(wceVar9), pwt.b(16.0f));
                    mok mokVarC = rj3.c(jy9.g, false);
                    int iHashCode2 = Long.hashCode(wceVar9.T);
                    q2q q2qVarP2 = wceVar9.p();
                    o7l o7lVarF2 = e78.F(wceVar9, o7lVarM2);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar9.J0();
                    if (wceVar9.S) {
                        wceVar9.o(vuhVar2);
                    } else {
                        wceVar9.U0();
                    }
                    h7z.f(wceVar9, mokVarC, ik5.g);
                    h7z.f(wceVar9, q2qVarP2, ik5.f);
                    h7z.b(wceVar9, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar9, ik5.k);
                    h7z.f(wceVar9, o7lVarF2, ik5.d);
                    vlf.u.I(yr4Var.b(), ut3.F0(l7lVar, 16.0f), null, null, uiy.Size200, 0, 0, null, null, null, wceVar9, 24624, 0, 1004);
                    jwo.r(wceVar9, true, false, false);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 8:
                exh exhVar8 = (exh) obj;
                int iIntValue17 = ((Number) obj2).intValue();
                rk5 rk5Var9 = (rk5) obj3;
                int iIntValue18 = ((Number) obj4).intValue();
                if ((iIntValue18 & 6) == 0) {
                    i9 = iIntValue18 | (((wce) rk5Var9).h(exhVar8) ? 4 : 2);
                } else {
                    i9 = iIntValue18;
                }
                if ((iIntValue18 & 48) == 0) {
                    i9 |= ((wce) rk5Var9).f(iIntValue17) ? 32 : 16;
                }
                wce wceVar10 = (wce) rk5Var9;
                if (wceVar10.t0(i9 & 1, (i9 & 147) != 146)) {
                    fpb fpbVar = (fpb) ((ArrayList) list).get(iIntValue17);
                    wceVar10.F0(2077405533);
                    fpbVar.getClass();
                    if (fpbVar instanceof yob.c) {
                        yob.c cVar = (yob.c) fpbVar;
                        Long l = cVar.b;
                        long jLongValue = l != null ? l.longValue() : 0L;
                        String str5 = cVar.d;
                        String str6 = str5 == null ? "" : str5;
                        String str7 = cVar.e;
                        String str8 = str7 == null ? "" : str7;
                        String str9 = cVar.c;
                        String str10 = str9 == null ? "" : str9;
                        String str11 = cVar.g;
                        String str12 = str11 == null ? "" : str11;
                        String str13 = cVar.h;
                        zeiVar = new afi(jLongValue, str6, str8, str10, str12, str13 == null ? "" : str13);
                    } else {
                        if (!(fpbVar instanceof yob.a)) {
                            k530.a();
                            return null;
                        }
                        yob.a aVar = (yob.a) fpbVar;
                        Long l2 = aVar.b;
                        long jLongValue2 = l2 != null ? l2.longValue() : 0L;
                        String str14 = aVar.d;
                        String str15 = str14 == null ? "" : str14;
                        String str16 = aVar.e;
                        String str17 = str16 == null ? "" : str16;
                        String str18 = aVar.c;
                        String str19 = str18 == null ? "" : str18;
                        String str20 = aVar.g;
                        String str21 = str20 == null ? "" : str20;
                        String str22 = aVar.h;
                        zeiVar = new zei(jLongValue2, str15, str17, str19, str21, str22 == null ? "" : str22);
                    }
                    yei.a(zeiVar, (Function1) obj8, null, wceVar10, 0);
                    wceVar10.w(false);
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case 9:
                exh exhVar9 = (exh) obj;
                int iIntValue19 = ((Number) obj2).intValue();
                rk5 rk5Var10 = (rk5) obj3;
                int iIntValue20 = ((Number) obj4).intValue();
                if ((iIntValue20 & 6) == 0) {
                    i10 = iIntValue20 | (((wce) rk5Var10).h(exhVar9) ? 4 : 2);
                } else {
                    i10 = iIntValue20;
                }
                if ((iIntValue20 & 48) == 0) {
                    i10 |= ((wce) rk5Var10).f(iIntValue19) ? 32 : 16;
                }
                wce wceVar11 = (wce) rk5Var10;
                if (wceVar11.t0(i10 & 1, (i10 & 147) != 146)) {
                    a5w a5wVar = (a5w) list.get(iIntValue19);
                    wceVar11.F0(491865064);
                    boolean zH4 = wceVar11.h(a5wVar);
                    Object objO6 = wceVar11.o0();
                    if (zH4 || objO6 == pk5Var) {
                        r5 = 0;
                        x4w x4wVar = new x4w(a5wVar, (uhl) obj8, false ? 1 : 0);
                        wceVar11.R0(x4wVar);
                        obj6 = x4wVar;
                    } else {
                        r5 = 0;
                        obj6 = objO6;
                    }
                    waj.q(a5wVar, (Function0) obj6, exh.a(exhVar9, l7lVar, null, 7), wceVar11, r5);
                    jy9.t.D(null, null, 0.0f, wceVar11, 0, 7);
                    wceVar11.w(r5);
                } else {
                    wceVar11.w0();
                }
                return Unit.a;
            default:
                exh exhVar10 = (exh) obj;
                int iIntValue21 = ((Number) obj2).intValue();
                rk5 rk5Var11 = (rk5) obj3;
                int iIntValue22 = ((Number) obj4).intValue();
                h5z h5zVar = (h5z) obj8;
                if ((iIntValue22 & 6) == 0) {
                    i11 = iIntValue22 | (((wce) rk5Var11).h(exhVar10) ? 4 : 2);
                } else {
                    i11 = iIntValue22;
                }
                if ((iIntValue22 & 48) == 0) {
                    i11 |= ((wce) rk5Var11).f(iIntValue21) ? 32 : 16;
                }
                wce wceVar12 = (wce) rk5Var11;
                if (wceVar12.t0(i11 & 1, (i11 & 147) != 146)) {
                    d5z d5zVar = (d5z) list.get(iIntValue21);
                    wceVar12.F0(-1407774635);
                    Tooltip tooltip = d5zVar.a;
                    boolean z3 = d5zVar.d;
                    boolean z4 = d5zVar.c;
                    boolean z5 = d5zVar.b;
                    l7l l7lVar2 = l7l.b;
                    o7l o7lVarE3 = phw.e(l7lVar2, 1.0f);
                    float f = y29.G;
                    o7l o7lVarF0 = ut3.F0(o7lVarE3, f);
                    idu iduVarA = hdu.a(al6.h, jy9.m, wceVar12, 54);
                    int iHashCode3 = Long.hashCode(wceVar12.T);
                    q2q q2qVarP3 = wceVar12.p();
                    o7l o7lVarF3 = e78.F(wceVar12, o7lVarF0);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar12.J0();
                    if (wceVar12.S) {
                        wceVar12.o(vuhVar3);
                    } else {
                        wceVar12.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar12, iduVarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar12, q2qVarP3, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode3);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar12, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar12, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar12, o7lVarF3, wa1Var4);
                    if (2.0f <= 0.0d) {
                        emg.a("invalid weight; must be greater than zero");
                    }
                    uvh uvhVar = new uvh(2.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 2.0f, true);
                    x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar12, 0);
                    int iHashCode4 = Long.hashCode(wceVar12.T);
                    q2q q2qVarP4 = wceVar12.p();
                    o7l o7lVarF4 = e78.F(wceVar12, uvhVar);
                    wceVar12.J0();
                    if (wceVar12.S) {
                        wceVar12.o(vuhVar3);
                    } else {
                        wceVar12.U0();
                    }
                    h7z.f(wceVar12, x05VarA2, wa1Var);
                    h7z.f(wceVar12, q2qVarP4, wa1Var2);
                    u.A(iHashCode4, wceVar12, wa1Var3, wceVar12, qa0Var);
                    h7z.f(wceVar12, o7lVarF4, wa1Var4);
                    vlf vlfVar = vlf.u;
                    y4z screen = tooltip.getScreen();
                    vlfVar.I(new apy(d6e.o(screen != null ? screen.name() : null, ": ", tooltip.getClass().getSimpleName())), null, null, null, null, 0, 0, null, null, null, wceVar12, 0, 0, 1022);
                    h42 h42Var = al6.b;
                    ja3 ja3Var = jy9.l;
                    idu iduVarA2 = hdu.a(h42Var, ja3Var, wceVar12, 0);
                    int iHashCode5 = Long.hashCode(wceVar12.T);
                    q2q q2qVarP5 = wceVar12.p();
                    o7l o7lVarF5 = e78.F(wceVar12, l7lVar2);
                    wceVar12.J0();
                    if (wceVar12.S) {
                        wceVar12.o(vuhVar3);
                    } else {
                        wceVar12.U0();
                    }
                    h7z.f(wceVar12, iduVarA2, wa1Var);
                    h7z.f(wceVar12, q2qVarP5, wa1Var2);
                    u.A(iHashCode5, wceVar12, wa1Var3, wceVar12, qa0Var);
                    h7z.f(wceVar12, o7lVarF5, wa1Var4);
                    apy apyVar = new apy("Prefs: " + z5);
                    if (z5) {
                        mx8 mx8Var2 = zfx.a;
                        ufxVar = q29.d;
                    } else {
                        mx8 mx8Var3 = zfx.a;
                        ufxVar = d29.d;
                    }
                    vlfVar.I(apyVar, null, null, ufxVar, null, 0, 0, null, null, null, wceVar12, 0, 0, 1014);
                    wceVar12.w(true);
                    idu iduVarA3 = hdu.a(h42Var, ja3Var, wceVar12, 0);
                    int iHashCode6 = Long.hashCode(wceVar12.T);
                    q2q q2qVarP6 = wceVar12.p();
                    o7l o7lVarF6 = e78.F(wceVar12, l7lVar2);
                    wceVar12.J0();
                    if (wceVar12.S) {
                        wceVar12.o(vuhVar3);
                    } else {
                        wceVar12.U0();
                    }
                    h7z.f(wceVar12, iduVarA3, wa1Var);
                    h7z.f(wceVar12, q2qVarP6, wa1Var2);
                    u.A(iHashCode6, wceVar12, wa1Var3, wceVar12, qa0Var);
                    h7z.f(wceVar12, o7lVarF6, wa1Var4);
                    vlfVar.I(new apy("User properties: " + z4), null, null, z4 ? q29.d : d29.d, null, 0, 0, null, null, null, wceVar12, 0, 0, 1014);
                    wceVar12.w(true);
                    idu iduVarA4 = hdu.a(h42Var, ja3Var, wceVar12, 0);
                    int iHashCode7 = Long.hashCode(wceVar12.T);
                    q2q q2qVarP7 = wceVar12.p();
                    o7l o7lVarF7 = e78.F(wceVar12, l7lVar2);
                    wceVar12.J0();
                    if (wceVar12.S) {
                        wceVar12.o(vuhVar3);
                    } else {
                        wceVar12.U0();
                    }
                    h7z.f(wceVar12, iduVarA4, wa1Var);
                    h7z.f(wceVar12, q2qVarP7, wa1Var2);
                    u.A(iHashCode7, wceVar12, wa1Var3, wceVar12, qa0Var);
                    h7z.f(wceVar12, o7lVarF7, wa1Var4);
                    vlfVar.I(new apy("XPs: " + z3), null, null, z3 ? q29.d : d29.d, null, 0, 0, null, null, null, wceVar12, 0, 0, 1014);
                    wceVar12.w(true);
                    wceVar12.w(true);
                    jy9 jy9Var = jy9.r;
                    o7l o7lVarJ0 = ut3.J0(l7lVar2, f, 0.0f, 0.0f, 0.0f, 14);
                    if (1.0f <= 0.0d) {
                        emg.a("invalid weight; must be greater than zero");
                    }
                    o7l o7lVarD = o7lVarJ0.d(new uvh(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                    apy apyVar2 = new apy("Clear prefs");
                    boolean zJ3 = wceVar12.j(h5zVar) | wceVar12.j(tooltip);
                    Object objO7 = wceVar12.o0();
                    if (zJ3) {
                        x4w x4wVar2 = new x4w(h5zVar, tooltip, (byte) 3);
                        wceVar12.R0(x4wVar2);
                        obj7 = x4wVar2;
                    } else {
                        obj7 = objO7;
                        if (objO7 == pk5Var) {
                            x4w x4wVar3 = new x4w(h5zVar, tooltip, (byte) 3);
                            wceVar12.R0(x4wVar3);
                            obj7 = x4wVar3;
                        }
                    }
                    jy9Var.y(apyVar2, null, (Function0) obj7, o7lVarD, null, false, false, null, null, 0, 0, wceVar12, 48, 4080);
                    wceVar12.w(true);
                    wceVar12.w(false);
                } else {
                    wceVar12.w0();
                }
                return Unit.a;
        }
    }
}
