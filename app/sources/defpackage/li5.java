package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class li5 implements y3e {
    public final /* synthetic */ byte b;

    public /* synthetic */ li5(byte b) {
        this.b = b;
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
    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        final byte b2 = 4;
        final byte b3 = 2;
        l7l l7lVar = l7l.b;
        final byte b4 = 1;
        boolean z = false;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((cpy) obj).getClass();
                wce wceVar = (wce) rk5Var;
                if (!wceVar.t0(iIntValue & 1, (iIntValue & 17) != 16)) {
                    wceVar.w0();
                }
                break;
            case 1:
                ek3 ek3Var = (ek3) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ek3Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((wce) rk5Var2).h(ek3Var) ? (byte) 4 : (byte) 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    ofj ofjVar = ofj.p;
                    mx8 mx8Var = mx8.a;
                    ex8 ex8Var = ex8.k;
                    m8g m8gVar = m8g.Medium;
                    zfx.b.getClass();
                    ofjVar.r(ex8Var, "Search Nearby", ek3Var.a(ut3.F0(l7lVar, y29.D), jy9.g), m8gVar, wceVar2, 3120, 16);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                jdu jduVar = (jdu) obj;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                jduVar.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((wce) rk5Var3).h(jduVar) ? (byte) 4 : (byte) 2;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    vlf.u.t(new bpy(R.string.nearby), uiy.Size200, jduVar.a(1.0f, l7lVar, true), false, null, null, null, null, null, null, 2, 1, null, 0, wceVar3, 48, 432, 26616);
                    zfx.b.getClass();
                    e78.d(wceVar3, phw.r(l7lVar, y29.E));
                } else {
                    wceVar3.w0();
                }
                break;
            case 3:
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    l7l l7lVar2 = l7l.b;
                    o7l o7lVarC = phw.c(ut3.J0(l7lVar2, 16.0f, 0.0f, 0.0f, 0.0f, 14), 1.0f);
                    x05 x05VarA = v05.a(al6.f, jy9.o, wceVar4, 6);
                    int iHashCode = Long.hashCode(wceVar4.T);
                    q2q q2qVarP = wceVar4.p();
                    o7l o7lVarF = e78.F(wceVar4, o7lVarC);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, x05VarA, ik5.g);
                    h7z.f(wceVar4, q2qVarP, ik5.f);
                    h7z.b(wceVar4, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar4, ik5.k);
                    h7z.f(wceVar4, o7lVarF, ik5.d);
                    ofj ofjVar2 = ofj.p;
                    o7l o7lVarN = phw.n(l7lVar2, 20.0f);
                    mx8 mx8Var2 = mx8.a;
                    ofjVar2.o(ex8.s, null, o7lVarN, null, null, wceVar4, 432, 24);
                    wceVar4.w(true);
                } else {
                    wceVar4.w0();
                }
                break;
            case 4:
                ek3 ek3Var2 = (ek3) obj;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ek3Var2.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ((wce) rk5Var5).h(ek3Var2) ? (byte) 4 : (byte) 2;
                }
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    ofj ofjVar3 = ofj.p;
                    zfx.a.getClass();
                    mx8 mx8Var3 = mx8.a;
                    gx8 gx8Var = gx8.H;
                    m8g m8gVar2 = m8g.Medium;
                    zfx.b.getClass();
                    ofjVar3.r(gx8Var, null, ek3Var2.a(ut3.F0(l7lVar, y29.D), jy9.g), m8gVar2, wceVar5, 3120, 16);
                } else {
                    wceVar5.w0();
                }
                break;
            case 5:
                jdu jduVar2 = (jdu) obj;
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                jduVar2.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= ((wce) rk5Var6).h(jduVar2) ? (byte) 4 : (byte) 2;
                }
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    jy9 jy9Var = al6.f;
                    l7l l7lVar3 = l7l.b;
                    o7l o7lVarA = jduVar2.a(1.0f, l7lVar3, true);
                    x05 x05VarA2 = v05.a(jy9Var, jy9.o, wceVar6, 6);
                    int iHashCode2 = Long.hashCode(wceVar6.T);
                    q2q q2qVarP2 = wceVar6.p();
                    o7l o7lVarF2 = e78.F(wceVar6, o7lVarA);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar6.J0();
                    if (wceVar6.S) {
                        wceVar6.o(vuhVar2);
                    } else {
                        wceVar6.U0();
                    }
                    h7z.f(wceVar6, x05VarA2, ik5.g);
                    h7z.f(wceVar6, q2qVarP2, ik5.f);
                    h7z.b(wceVar6, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar6, ik5.k);
                    h7z.f(wceVar6, o7lVarF2, ik5.d);
                    vlf vlfVar = vlf.u;
                    vlfVar.t(new bpy(R.string.trip_assistant_search_suggestion_label), uiy.Size200, null, false, null, null, null, null, null, null, 2, 1, null, 0, wceVar6, 48, 432, 26620);
                    bpy bpyVar = new bpy(R.string.trip_assistant_search_suggestion_sublabel);
                    tiy tiyVar = tiy.Size100;
                    mx8 mx8Var4 = zfx.a;
                    o29 o29Var = o29.d;
                    zfx.b.getClass();
                    vlfVar.t(bpyVar, tiyVar, ut3.J0(l7lVar3, 0.0f, y29.A, 0.0f, 0.0f, 13), false, null, null, null, o29Var, null, null, 2, 1, null, 0, wceVar6, 48, 432, 26360);
                    wceVar6.w(true);
                    e78.d(wceVar6, phw.r(l7lVar3, y29.E));
                } else {
                    wceVar6.w0();
                }
                break;
            case 6:
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    ka3 ka3Var = jy9.g;
                    o7l o7lVarO = a930.o(phw.d(l7lVar, 1.0f));
                    mx8 mx8Var5 = zfx.a;
                    o7l o7lVarN2 = yg8.n(o7lVarO, vz4.c(py8.d.d(wceVar7), 0.5f), bb20.k);
                    mok mokVarC = rj3.c(ka3Var, false);
                    int iHashCode3 = Long.hashCode(wceVar7.T);
                    q2q q2qVarP3 = wceVar7.p();
                    o7l o7lVarF3 = e78.F(wceVar7, o7lVarN2);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar7.J0();
                    if (wceVar7.S) {
                        wceVar7.o(vuhVar3);
                    } else {
                        wceVar7.U0();
                    }
                    h7z.f(wceVar7, mokVarC, ik5.g);
                    h7z.f(wceVar7, q2qVarP3, ik5.f);
                    h7z.b(wceVar7, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar7, ik5.k);
                    h7z.f(wceVar7, o7lVarF3, ik5.d);
                    hct.k.g(0, 2, wceVar7, null, l29.d);
                    wceVar7.w(true);
                } else {
                    wceVar7.w0();
                }
                break;
            case 7:
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar8 = (wce) rk5Var8;
                if (!wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    wceVar8.w0();
                }
                break;
            case 8:
                rk5 rk5Var9 = (rk5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    a3j.q(0, 1, wceVar9, false);
                } else {
                    wceVar9.w0();
                }
                break;
            case 9:
                rk5 rk5Var10 = (rk5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar10 = (wce) rk5Var10;
                if (!wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    wceVar10.w0();
                }
                break;
            case 10:
                s6w s6wVar = (s6w) obj;
                rk5 rk5Var11 = (rk5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                s6wVar.getClass();
                if ((iIntValue11 & 6) == 0) {
                    iIntValue11 |= (iIntValue11 & 8) == 0 ? ((wce) rk5Var11).h(s6wVar) : ((wce) rk5Var11).j(s6wVar) ? (byte) 4 : (byte) 2;
                }
                wce wceVar11 = (wce) rk5Var11;
                if (wceVar11.t0(iIntValue11 & 1, (iIntValue11 & 19) != 18)) {
                    Log.d("TopContent", "Current: " + s6wVar.g().a + " Target: " + s6wVar.g().b + " Progress: " + s6wVar.d());
                    ja3 ja3Var = jy9.m;
                    l7l l7lVar4 = l7l.b;
                    o7l o7lVarJ0 = ut3.J0(l7lVar4, 24.0f, 24.0f, 24.0f, 0.0f, 8);
                    idu iduVarA = hdu.a(al6.b, ja3Var, wceVar11, 48);
                    int iHashCode4 = Long.hashCode(wceVar11.T);
                    q2q q2qVarP4 = wceVar11.p();
                    o7l o7lVarF4 = e78.F(wceVar11, o7lVarJ0);
                    jk5.j0.getClass();
                    vuh vuhVar4 = ik5.b;
                    wceVar11.J0();
                    if (wceVar11.S) {
                        wceVar11.o(vuhVar4);
                    } else {
                        wceVar11.U0();
                    }
                    h7z.f(wceVar11, iduVarA, ik5.g);
                    h7z.f(wceVar11, q2qVarP4, ik5.f);
                    h7z.b(wceVar11, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar11, ik5.k);
                    h7z.f(wceVar11, o7lVarF4, ik5.d);
                    ofj ofjVar4 = ofj.p;
                    zfx.a.getClass();
                    mx8 mx8Var6 = mx8.a;
                    ofjVar4.o(bx8.k, null, a930.P(ut3.J0(l7lVar4, 0.0f, 0.0f, 24.0f, 0.0f, 11), 180.0f), null, null, wceVar11, 432, 24);
                    vlf.u.y(new apy("Top App Bar"), null, null, null, riy.Size500, null, null, 0, 0, null, wceVar11, 24576, 0, 1006);
                    wceVar11.w(true);
                } else {
                    wceVar11.w0();
                }
                break;
            case 11:
                s6w s6wVar2 = (s6w) obj;
                rk5 rk5Var12 = (rk5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                s6wVar2.getClass();
                if ((iIntValue12 & 6) == 0) {
                    iIntValue12 |= (iIntValue12 & 8) == 0 ? ((wce) rk5Var12).h(s6wVar2) : ((wce) rk5Var12).j(s6wVar2) ? (byte) 4 : (byte) 2;
                }
                wce wceVar12 = (wce) rk5Var12;
                if (wceVar12.t0(iIntValue12 & 1, (iIntValue12 & 19) != 18)) {
                    Log.d("SheetContent", "Current: " + s6wVar2.g().a + " Target: " + s6wVar2.g().b + " Progress: " + s6wVar2.d());
                    Object objO0 = wceVar12.o0();
                    if (objO0 == pk5Var) {
                        objO0 = new xi4((byte) 29);
                        wceVar12.R0(objO0);
                    }
                    p45.d(null, null, null, null, null, null, false, null, (Function1) objO0, wceVar12, 805306368, 511);
                } else {
                    wceVar12.w0();
                }
                break;
            case 12:
                rk5 rk5Var13 = (rk5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar13 = (wce) rk5Var13;
                if (!wceVar13.t0(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    wceVar13.w0();
                }
                break;
            case 13:
                rk5 rk5Var14 = (rk5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar14 = (wce) rk5Var14;
                if (!wceVar14.t0(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    wceVar14.w0();
                }
                break;
            case 14:
                rk5 rk5Var15 = (rk5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar15 = (wce) rk5Var15;
                if (!wceVar15.t0(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    wceVar15.w0();
                }
                break;
            case 15:
                rk5 rk5Var16 = (rk5) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar16 = (wce) rk5Var16;
                if (!wceVar16.t0(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    wceVar16.w0();
                }
                break;
            case 16:
                rk5 rk5Var17 = (rk5) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar17 = (wce) rk5Var17;
                if (!wceVar17.t0(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    wceVar17.w0();
                }
                break;
            case 17:
                rk5 rk5Var18 = (rk5) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar18 = (wce) rk5Var18;
                if (wceVar18.t0(iIntValue18 & 1, (iIntValue18 & 17) != 16)) {
                    o7l o7lVarD = phw.d(l7lVar, 1.0f);
                    mx8 mx8Var7 = zfx.a;
                    rj3.a(yg8.n(o7lVarD, p09.d.d(wceVar18), bb20.k), wceVar18, 0);
                } else {
                    wceVar18.w0();
                }
                break;
            case 18:
                rk5 rk5Var19 = (rk5) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar19 = (wce) rk5Var19;
                if (wceVar19.t0(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    Object objO1 = wceVar19.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new oeg("https://www.invalid.localxxxxxxxxxxxxxxxv2/trails/10038928/photos/0?size=larger_wide&key=3p0t5s6b5g4g0e8k3c1j3w7y5c3m4t8i", "", wdg.c, null, null, false, null, false, false, null, null, null, null, null, null, 65528);
                        wceVar19.R0(objO1);
                    }
                    final oeg oegVar = (oeg) objO1;
                    DisplayMetrics displayMetrics = ((Context) wceVar19.n(AndroidCompositionLocals_androidKt.b)).getResources().getDisplayMetrics();
                    qri.H(new apy("SizedImage resized to 100x100"), szr.K(-935007677, wceVar19, new Function2() { // from class: mi5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            switch (b3) {
                                case 0:
                                    rk5 rk5Var20 = (rk5) obj4;
                                    int iIntValue20 = ((Integer) obj5).intValue();
                                    wce wceVar20 = (wce) rk5Var20;
                                    if (wceVar20.t0(iIntValue20 & 1, (iIntValue20 & 3) != 2)) {
                                        mri.o(oegVar, new adg(1000, 1000).a(leg.b, null), "Sized image", null, null, new o1r((byte) 18), wceVar20, 384, 56);
                                    } else {
                                        wceVar20.w0();
                                    }
                                    break;
                                case 1:
                                    rk5 rk5Var21 = (rk5) obj4;
                                    int iIntValue21 = ((Integer) obj5).intValue();
                                    wce wceVar21 = (wce) rk5Var21;
                                    if (wceVar21.t0(iIntValue21 & 1, (iIntValue21 & 3) != 2)) {
                                        oeg oegVar2 = oegVar;
                                        boolean zJ = wceVar21.j(oegVar2);
                                        Object objO2 = wceVar21.o0();
                                        if (zJ || objO2 == qk5.a) {
                                            objO2 = new z64(oegVar2, (byte) 6);
                                            wceVar21.R0(objO2);
                                        }
                                        p45.f(null, null, null, null, null, null, false, null, (Function1) objO2, wceVar21, 0, 511);
                                    } else {
                                        wceVar21.w0();
                                    }
                                    break;
                                case 2:
                                    rk5 rk5Var22 = (rk5) obj4;
                                    int iIntValue22 = ((Integer) obj5).intValue();
                                    wce wceVar22 = (wce) rk5Var22;
                                    if (wceVar22.t0(iIntValue22 & 1, (iIntValue22 & 3) != 2)) {
                                        mri.o(oegVar, new adg(100, 100), "Sized Image", null, null, null, wceVar22, 384, SyslogConstants.LOG_CLOCK);
                                    } else {
                                        wceVar22.w0();
                                    }
                                    break;
                                case 3:
                                    rk5 rk5Var23 = (rk5) obj4;
                                    int iIntValue23 = ((Integer) obj5).intValue();
                                    wce wceVar23 = (wce) rk5Var23;
                                    if (wceVar23.t0(1 & iIntValue23, (iIntValue23 & 3) != 2)) {
                                        mri.o(oegVar, pw5.j(eeg.c, 0, 6), "Sized Image", null, null, null, wceVar23, 384, SyslogConstants.LOG_CLOCK);
                                    } else {
                                        wceVar23.w0();
                                    }
                                    break;
                                default:
                                    rk5 rk5Var24 = (rk5) obj4;
                                    int iIntValue24 = ((Integer) obj5).intValue();
                                    wce wceVar24 = (wce) rk5Var24;
                                    if (wceVar24.t0(1 & iIntValue24, (iIntValue24 & 3) != 2)) {
                                        mri.o(oegVar, pw5.j(aeg.c, 0, 6), "Sized Image", null, null, null, wceVar24, 384, SyslogConstants.LOG_CLOCK);
                                    } else {
                                        wceVar24.w0();
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    }), wceVar19, 48);
                    final byte b5 = 3;
                    qri.H(new apy("SizedImage resized to larger wide"), szr.K(1835591212, wceVar19, new Function2() { // from class: mi5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            switch (b5) {
                                case 0:
                                    rk5 rk5Var20 = (rk5) obj4;
                                    int iIntValue20 = ((Integer) obj5).intValue();
                                    wce wceVar20 = (wce) rk5Var20;
                                    if (wceVar20.t0(iIntValue20 & 1, (iIntValue20 & 3) != 2)) {
                                        mri.o(oegVar, new adg(1000, 1000).a(leg.b, null), "Sized image", null, null, new o1r((byte) 18), wceVar20, 384, 56);
                                    } else {
                                        wceVar20.w0();
                                    }
                                    break;
                                case 1:
                                    rk5 rk5Var21 = (rk5) obj4;
                                    int iIntValue21 = ((Integer) obj5).intValue();
                                    wce wceVar21 = (wce) rk5Var21;
                                    if (wceVar21.t0(iIntValue21 & 1, (iIntValue21 & 3) != 2)) {
                                        oeg oegVar2 = oegVar;
                                        boolean zJ = wceVar21.j(oegVar2);
                                        Object objO2 = wceVar21.o0();
                                        if (zJ || objO2 == qk5.a) {
                                            objO2 = new z64(oegVar2, (byte) 6);
                                            wceVar21.R0(objO2);
                                        }
                                        p45.f(null, null, null, null, null, null, false, null, (Function1) objO2, wceVar21, 0, 511);
                                    } else {
                                        wceVar21.w0();
                                    }
                                    break;
                                case 2:
                                    rk5 rk5Var22 = (rk5) obj4;
                                    int iIntValue22 = ((Integer) obj5).intValue();
                                    wce wceVar22 = (wce) rk5Var22;
                                    if (wceVar22.t0(iIntValue22 & 1, (iIntValue22 & 3) != 2)) {
                                        mri.o(oegVar, new adg(100, 100), "Sized Image", null, null, null, wceVar22, 384, SyslogConstants.LOG_CLOCK);
                                    } else {
                                        wceVar22.w0();
                                    }
                                    break;
                                case 3:
                                    rk5 rk5Var23 = (rk5) obj4;
                                    int iIntValue23 = ((Integer) obj5).intValue();
                                    wce wceVar23 = (wce) rk5Var23;
                                    if (wceVar23.t0(1 & iIntValue23, (iIntValue23 & 3) != 2)) {
                                        mri.o(oegVar, pw5.j(eeg.c, 0, 6), "Sized Image", null, null, null, wceVar23, 384, SyslogConstants.LOG_CLOCK);
                                    } else {
                                        wceVar23.w0();
                                    }
                                    break;
                                default:
                                    rk5 rk5Var24 = (rk5) obj4;
                                    int iIntValue24 = ((Integer) obj5).intValue();
                                    wce wceVar24 = (wce) rk5Var24;
                                    if (wceVar24.t0(1 & iIntValue24, (iIntValue24 & 3) != 2)) {
                                        mri.o(oegVar, pw5.j(aeg.c, 0, 6), "Sized Image", null, null, null, wceVar24, 384, SyslogConstants.LOG_CLOCK);
                                    } else {
                                        wceVar24.w0();
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    }), wceVar19, 48);
                    qri.H(new apy("SizedImage resized to screen width"), szr.K(178584971, wceVar19, new pi5(oegVar, displayMetrics, z ? (byte) 1 : (byte) 0)), wceVar19, 48);
                    qri.H(new apy("SizedImage resized to 1/3 screen size (RealSize)"), szr.K(-1478421270, wceVar19, new pi5(displayMetrics, oegVar, b4)), wceVar19, 48);
                    qri.H(new apy("SizedImage resized to 1/3 screen size (BucketedSize)"), szr.K(1159539785, wceVar19, new pi5(displayMetrics, oegVar, b3)), wceVar19, 48);
                    qri.H(new apy("SizedImage resized to icon size"), szr.K(-497466456, wceVar19, new Function2() { // from class: mi5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            switch (b2) {
                                case 0:
                                    rk5 rk5Var20 = (rk5) obj4;
                                    int iIntValue20 = ((Integer) obj5).intValue();
                                    wce wceVar20 = (wce) rk5Var20;
                                    if (wceVar20.t0(iIntValue20 & 1, (iIntValue20 & 3) != 2)) {
                                        mri.o(oegVar, new adg(1000, 1000).a(leg.b, null), "Sized image", null, null, new o1r((byte) 18), wceVar20, 384, 56);
                                    } else {
                                        wceVar20.w0();
                                    }
                                    break;
                                case 1:
                                    rk5 rk5Var21 = (rk5) obj4;
                                    int iIntValue21 = ((Integer) obj5).intValue();
                                    wce wceVar21 = (wce) rk5Var21;
                                    if (wceVar21.t0(iIntValue21 & 1, (iIntValue21 & 3) != 2)) {
                                        oeg oegVar2 = oegVar;
                                        boolean zJ = wceVar21.j(oegVar2);
                                        Object objO2 = wceVar21.o0();
                                        if (zJ || objO2 == qk5.a) {
                                            objO2 = new z64(oegVar2, (byte) 6);
                                            wceVar21.R0(objO2);
                                        }
                                        p45.f(null, null, null, null, null, null, false, null, (Function1) objO2, wceVar21, 0, 511);
                                    } else {
                                        wceVar21.w0();
                                    }
                                    break;
                                case 2:
                                    rk5 rk5Var22 = (rk5) obj4;
                                    int iIntValue22 = ((Integer) obj5).intValue();
                                    wce wceVar22 = (wce) rk5Var22;
                                    if (wceVar22.t0(iIntValue22 & 1, (iIntValue22 & 3) != 2)) {
                                        mri.o(oegVar, new adg(100, 100), "Sized Image", null, null, null, wceVar22, 384, SyslogConstants.LOG_CLOCK);
                                    } else {
                                        wceVar22.w0();
                                    }
                                    break;
                                case 3:
                                    rk5 rk5Var23 = (rk5) obj4;
                                    int iIntValue23 = ((Integer) obj5).intValue();
                                    wce wceVar23 = (wce) rk5Var23;
                                    if (wceVar23.t0(1 & iIntValue23, (iIntValue23 & 3) != 2)) {
                                        mri.o(oegVar, pw5.j(eeg.c, 0, 6), "Sized Image", null, null, null, wceVar23, 384, SyslogConstants.LOG_CLOCK);
                                    } else {
                                        wceVar23.w0();
                                    }
                                    break;
                                default:
                                    rk5 rk5Var24 = (rk5) obj4;
                                    int iIntValue24 = ((Integer) obj5).intValue();
                                    wce wceVar24 = (wce) rk5Var24;
                                    if (wceVar24.t0(1 & iIntValue24, (iIntValue24 & 3) != 2)) {
                                        mri.o(oegVar, pw5.j(aeg.c, 0, 6), "Sized Image", null, null, null, wceVar24, 384, SyslogConstants.LOG_CLOCK);
                                    } else {
                                        wceVar24.w0();
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    }), wceVar19, 48);
                    qri.H(new apy("SizedImageWithLoader"), szr.K(2140494599, wceVar19, new pi5(oegVar, displayMetrics, b5)), wceVar19, 48);
                    apy apyVar = new apy("SizedImage resized to bestmatch");
                    final byte b6 = z ? (byte) 1 : (byte) 0;
                    qri.H(apyVar, szr.K(483488358, wceVar19, new Function2() { // from class: mi5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            switch (b6) {
                                case 0:
                                    rk5 rk5Var20 = (rk5) obj4;
                                    int iIntValue20 = ((Integer) obj5).intValue();
                                    wce wceVar20 = (wce) rk5Var20;
                                    if (wceVar20.t0(iIntValue20 & 1, (iIntValue20 & 3) != 2)) {
                                        mri.o(oegVar, new adg(1000, 1000).a(leg.b, null), "Sized image", null, null, new o1r((byte) 18), wceVar20, 384, 56);
                                    } else {
                                        wceVar20.w0();
                                    }
                                    break;
                                case 1:
                                    rk5 rk5Var21 = (rk5) obj4;
                                    int iIntValue21 = ((Integer) obj5).intValue();
                                    wce wceVar21 = (wce) rk5Var21;
                                    if (wceVar21.t0(iIntValue21 & 1, (iIntValue21 & 3) != 2)) {
                                        oeg oegVar2 = oegVar;
                                        boolean zJ = wceVar21.j(oegVar2);
                                        Object objO2 = wceVar21.o0();
                                        if (zJ || objO2 == qk5.a) {
                                            objO2 = new z64(oegVar2, (byte) 6);
                                            wceVar21.R0(objO2);
                                        }
                                        p45.f(null, null, null, null, null, null, false, null, (Function1) objO2, wceVar21, 0, 511);
                                    } else {
                                        wceVar21.w0();
                                    }
                                    break;
                                case 2:
                                    rk5 rk5Var22 = (rk5) obj4;
                                    int iIntValue22 = ((Integer) obj5).intValue();
                                    wce wceVar22 = (wce) rk5Var22;
                                    if (wceVar22.t0(iIntValue22 & 1, (iIntValue22 & 3) != 2)) {
                                        mri.o(oegVar, new adg(100, 100), "Sized Image", null, null, null, wceVar22, 384, SyslogConstants.LOG_CLOCK);
                                    } else {
                                        wceVar22.w0();
                                    }
                                    break;
                                case 3:
                                    rk5 rk5Var23 = (rk5) obj4;
                                    int iIntValue23 = ((Integer) obj5).intValue();
                                    wce wceVar23 = (wce) rk5Var23;
                                    if (wceVar23.t0(1 & iIntValue23, (iIntValue23 & 3) != 2)) {
                                        mri.o(oegVar, pw5.j(eeg.c, 0, 6), "Sized Image", null, null, null, wceVar23, 384, SyslogConstants.LOG_CLOCK);
                                    } else {
                                        wceVar23.w0();
                                    }
                                    break;
                                default:
                                    rk5 rk5Var24 = (rk5) obj4;
                                    int iIntValue24 = ((Integer) obj5).intValue();
                                    wce wceVar24 = (wce) rk5Var24;
                                    if (wceVar24.t0(1 & iIntValue24, (iIntValue24 & 3) != 2)) {
                                        mri.o(oegVar, pw5.j(aeg.c, 0, 6), "Sized Image", null, null, null, wceVar24, 384, SyslogConstants.LOG_CLOCK);
                                    } else {
                                        wceVar24.w0();
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    }), wceVar19, 48);
                    qri.H(new apy("testing bucketing"), szr.K(-1173517883, wceVar19, new Function2() { // from class: mi5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj4, Object obj5) {
                            switch (b4) {
                                case 0:
                                    rk5 rk5Var20 = (rk5) obj4;
                                    int iIntValue20 = ((Integer) obj5).intValue();
                                    wce wceVar20 = (wce) rk5Var20;
                                    if (wceVar20.t0(iIntValue20 & 1, (iIntValue20 & 3) != 2)) {
                                        mri.o(oegVar, new adg(1000, 1000).a(leg.b, null), "Sized image", null, null, new o1r((byte) 18), wceVar20, 384, 56);
                                    } else {
                                        wceVar20.w0();
                                    }
                                    break;
                                case 1:
                                    rk5 rk5Var21 = (rk5) obj4;
                                    int iIntValue21 = ((Integer) obj5).intValue();
                                    wce wceVar21 = (wce) rk5Var21;
                                    if (wceVar21.t0(iIntValue21 & 1, (iIntValue21 & 3) != 2)) {
                                        oeg oegVar2 = oegVar;
                                        boolean zJ = wceVar21.j(oegVar2);
                                        Object objO2 = wceVar21.o0();
                                        if (zJ || objO2 == qk5.a) {
                                            objO2 = new z64(oegVar2, (byte) 6);
                                            wceVar21.R0(objO2);
                                        }
                                        p45.f(null, null, null, null, null, null, false, null, (Function1) objO2, wceVar21, 0, 511);
                                    } else {
                                        wceVar21.w0();
                                    }
                                    break;
                                case 2:
                                    rk5 rk5Var22 = (rk5) obj4;
                                    int iIntValue22 = ((Integer) obj5).intValue();
                                    wce wceVar22 = (wce) rk5Var22;
                                    if (wceVar22.t0(iIntValue22 & 1, (iIntValue22 & 3) != 2)) {
                                        mri.o(oegVar, new adg(100, 100), "Sized Image", null, null, null, wceVar22, 384, SyslogConstants.LOG_CLOCK);
                                    } else {
                                        wceVar22.w0();
                                    }
                                    break;
                                case 3:
                                    rk5 rk5Var23 = (rk5) obj4;
                                    int iIntValue23 = ((Integer) obj5).intValue();
                                    wce wceVar23 = (wce) rk5Var23;
                                    if (wceVar23.t0(1 & iIntValue23, (iIntValue23 & 3) != 2)) {
                                        mri.o(oegVar, pw5.j(eeg.c, 0, 6), "Sized Image", null, null, null, wceVar23, 384, SyslogConstants.LOG_CLOCK);
                                    } else {
                                        wceVar23.w0();
                                    }
                                    break;
                                default:
                                    rk5 rk5Var24 = (rk5) obj4;
                                    int iIntValue24 = ((Integer) obj5).intValue();
                                    wce wceVar24 = (wce) rk5Var24;
                                    if (wceVar24.t0(1 & iIntValue24, (iIntValue24 & 3) != 2)) {
                                        mri.o(oegVar, pw5.j(aeg.c, 0, 6), "Sized Image", null, null, null, wceVar24, 384, SyslogConstants.LOG_CLOCK);
                                    } else {
                                        wceVar24.w0();
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    }), wceVar19, 48);
                } else {
                    wceVar19.w0();
                }
                break;
            case 19:
                tfg tfgVar = (tfg) obj;
                rk5 rk5Var20 = (rk5) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                tfgVar.getClass();
                if ((iIntValue20 & 6) == 0) {
                    iIntValue20 |= ((wce) rk5Var20).h(tfgVar) ? (byte) 4 : (byte) 2;
                }
                wce wceVar20 = (wce) rk5Var20;
                if (wceVar20.t0(iIntValue20 & 1, (iIntValue20 & 19) != 18)) {
                    t2a t2aVar = (t2a) mri.F(tfgVar);
                    if (t2aVar == null) {
                        wceVar20.F0(-1008726343);
                    } else {
                        wceVar20.F0(-1008726342);
                        waj.i(t2aVar, null, wceVar20, 0, 2);
                    }
                    wceVar20.w(false);
                } else {
                    wceVar20.w0();
                }
                break;
            case 20:
                rk5 rk5Var21 = (rk5) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar21 = (wce) rk5Var21;
                if (wceVar21.t0(iIntValue21 & 1, (iIntValue21 & 17) != 16)) {
                    vlf vlfVar2 = vlf.u;
                    bpy bpyVar2 = new bpy(R.string.alert_sheet_title);
                    riy riyVar = riy.Size500;
                    zfx.b.getClass();
                    vlfVar2.y(bpyVar2, ut3.F0(l7lVar, y29.G), null, null, riyVar, null, null, 0, 0, null, wceVar21, 24576, 0, 1004);
                    e78.d(wceVar21, phw.g(l7lVar, y29.C));
                } else {
                    wceVar21.w0();
                }
                break;
            case 21:
                rk5 rk5Var22 = (rk5) obj2;
                int iIntValue22 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar22 = (wce) rk5Var22;
                if (wceVar22.t0(iIntValue22 & 1, (iIntValue22 & 17) != 16)) {
                    vlf.u.I(new bpy(R.string.export_route_menu), null, null, null, null, 0, 0, null, null, null, wceVar22, 0, 0, 1022);
                } else {
                    wceVar22.w0();
                }
                break;
            case 22:
                rk5 rk5Var23 = (rk5) obj2;
                int iIntValue23 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar23 = (wce) rk5Var23;
                if (wceVar23.t0(iIntValue23 & 1, (iIntValue23 & 17) != 16)) {
                    vlf.u.I(new bpy(R.string.suggest_trail_update), null, null, null, null, 0, 0, null, null, null, wceVar23, 0, 0, 1022);
                } else {
                    wceVar23.w0();
                }
                break;
            case 23:
                rk5 rk5Var24 = (rk5) obj2;
                int iIntValue24 = ((Integer) obj3).intValue();
                ((jdu) obj).getClass();
                wce wceVar24 = (wce) rk5Var24;
                if (wceVar24.t0(iIntValue24 & 1, (iIntValue24 & 17) != 16)) {
                    vlf.u.I(new bpy(R.string.hike_together_invite_friends), null, null, null, null, 0, 0, null, null, null, wceVar24, 0, 0, 1022);
                } else {
                    wceVar24.w0();
                }
                break;
            case 24:
                rk5 rk5Var25 = (rk5) obj2;
                int iIntValue25 = ((Integer) obj3).intValue();
                ((String) obj).getClass();
                wce wceVar25 = (wce) rk5Var25;
                if (wceVar25.t0(iIntValue25 & 1, (iIntValue25 & 17) != 16)) {
                    ofj ofjVar5 = ofj.p;
                    zfx.a.getClass();
                    mx8 mx8Var8 = mx8.a;
                    ofjVar5.o(bx8.z, null, null, null, l29.d, wceVar25, 48, 12);
                } else {
                    wceVar25.w0();
                }
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                rk5 rk5Var26 = (rk5) obj2;
                int iIntValue26 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar26 = (wce) rk5Var26;
                if (wceVar26.t0(iIntValue26 & 1, (iIntValue26 & 17) != 16)) {
                    jy9.t.D(null, null, 0.0f, wceVar26, 0, 7);
                } else {
                    wceVar26.w0();
                }
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                rk5 rk5Var27 = (rk5) obj2;
                int iIntValue27 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar27 = (wce) rk5Var27;
                if (wceVar27.t0(iIntValue27 & 1, (iIntValue27 & 17) != 16)) {
                    e78.d(wceVar27, phw.g(l7lVar, 48.0f));
                } else {
                    wceVar27.w0();
                }
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                rk5 rk5Var28 = (rk5) obj2;
                int iIntValue28 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar28 = (wce) rk5Var28;
                if (wceVar28.t0(iIntValue28 & 1, (iIntValue28 & 17) != 16)) {
                    vlf.u.y(new bpy(R.string.poi_page_top_trails), ut3.H0(l7lVar, y29.G, 0.0f, 2), null, null, riy.Size400, null, null, 0, 0, null, wceVar28, 24576, 0, 1004);
                } else {
                    wceVar28.w0();
                }
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                rk5 rk5Var29 = (rk5) obj2;
                int iIntValue29 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar29 = (wce) rk5Var29;
                if (wceVar29.t0(iIntValue29 & 1, (iIntValue29 & 17) != 16)) {
                    e78.d(wceVar29, phw.g(l7lVar, 48.0f));
                } else {
                    wceVar29.w0();
                }
                break;
            default:
                rk5 rk5Var30 = (rk5) obj2;
                int iIntValue30 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar30 = (wce) rk5Var30;
                if (wceVar30.t0(iIntValue30 & 1, (iIntValue30 & 17) != 16)) {
                    zfx.b.getClass();
                    e78.d(wceVar30, phw.g(l7lVar, y29.G));
                } else {
                    wceVar30.w0();
                }
                break;
        }
        return Unit.a;
    }
}
