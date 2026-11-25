package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qh5 implements Function2 {
    public final /* synthetic */ byte b;

    public /* synthetic */ qh5(byte b) {
        this.b = b;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    oo3.h(cn3.o0(R.drawable.illustration_denali_tent, wceVar, 0), uq50.d0(wceVar, R.string.crop_recording_offline_dialog_title), null, null, null, 0.0f, null, wceVar, 8, 124);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    oz2 oz2Var = oz2.New;
                    oz2Var.getClass();
                    new owm((Object) oz2Var, (byte) 7).X(0, 1, wceVar2, null);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 2:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (!wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    wceVar3.w0();
                }
                return Unit.a;
            case 3:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (!wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    wceVar4.w0();
                }
                return Unit.a;
            case 4:
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    bx9 bx9Var = biw.a;
                    jy9.G.F(phw.g(phw.r(l7lVar, 310.0f), 384.0f), y29.m, false, wceVar5, 6, 4);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 5:
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    zfx.b.getClass();
                    o7l o7lVarH0 = ut3.H0(l7lVar, 0.0f, y29.D, 1);
                    float f = y29.E;
                    o7l o7lVarH1 = ut3.H0(o7lVarH0, f, 0.0f, 2);
                    idu iduVarA = hdu.a(new j42(f, true, new b31((byte) 25)), jy9.m, wceVar6, 48);
                    int iHashCode = Long.hashCode(wceVar6.T);
                    q2q q2qVarP = wceVar6.p();
                    o7l o7lVarF = e78.F(wceVar6, o7lVarH1);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar6.J0();
                    if (wceVar6.S) {
                        wceVar6.o(vuhVar);
                    } else {
                        wceVar6.U0();
                    }
                    h7z.f(wceVar6, iduVarA, ik5.g);
                    h7z.f(wceVar6, q2qVarP, ik5.f);
                    h7z.b(wceVar6, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar6, ik5.k);
                    h7z.f(wceVar6, o7lVarF, ik5.d);
                    nie.k(null, wceVar6, 0);
                    vlf.u.y(new bpy(R.string.custom_routes_list_cta_header), new uvh(1.0f, true), new uhy(5), null, riy.Size200, null, null, 0, 0, null, wceVar6, 24576, 0, 1000);
                    ofj ofjVar = ofj.p;
                    zfx.a.getClass();
                    mx8 mx8Var = mx8.a;
                    ofjVar.o(bx8.k, null, null, m8g.Small, null, wceVar6, 3120, 20);
                    wceVar6.w(true);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 6:
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    ze8 ze8Var = cf8.d;
                    if (ze8Var == null) {
                        Intrinsics.l("dependencies");
                        throw null;
                    }
                    hj30.g(ze8Var.h, null, wceVar7, 8);
                    ze8 ze8Var2 = cf8.d;
                    if (ze8Var2 == null) {
                        Intrinsics.l("dependencies");
                        throw null;
                    }
                    cf8 cf8Var = cf8.b;
                    bt9 bt9Var = (bt9) ((nqw) cf8.f).getValue();
                    Object objO0 = wceVar7.o0();
                    if (objO0 == qk5.a) {
                        objO0 = new te4((byte) 25);
                        wceVar7.R0(objO0);
                    }
                    p510.j(ze8Var2, bt9Var, (Function0) objO0, null, wceVar7, 392);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 7:
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    isg.b(df8.a.a((lf8) cf8.e.getValue()), wq60.a, wceVar8, 48);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            case 8:
                rk5 rk5Var9 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    b39.a(sao.z((Context) wceVar9.n(AndroidCompositionLocals_androidKt.b)), false, null, wq60.b, wceVar9, 3072, 6);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
            case 9:
                rk5 rk5Var10 = (rk5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    oo3.h(cn3.o0(R.drawable.ic_lifeline_warning, wceVar10, 0), null, null, null, null, 0.0f, null, wceVar10, 56, 124);
                } else {
                    wceVar10.w0();
                }
                return Unit.a;
            case 10:
                rk5 rk5Var11 = (rk5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                wce wceVar11 = (wce) rk5Var11;
                if (!wceVar11.t0(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    wceVar11.w0();
                }
                return Unit.a;
            case 11:
                rk5 rk5Var12 = (rk5) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                wce wceVar12 = (wce) rk5Var12;
                if (wceVar12.t0(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    oo3.h(cn3.o0(2131231208, wceVar12, 0), null, phw.c(l7lVar, 0.5f), null, ofj.g, 0.0f, null, wceVar12, 25016, SyslogConstants.LOG_AUDIT);
                } else {
                    wceVar12.w0();
                }
                return Unit.a;
            case 12:
                rk5 rk5Var13 = (rk5) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                wce wceVar13 = (wce) rk5Var13;
                if (wceVar13.t0(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    vlf vlfVar = vlf.u;
                    o7l o7lVarD = phw.d(ut3.I0(l7lVar, yg8.w(wceVar13, R.dimen.space_12), yg8.w(wceVar13, R.dimen.space_12), yg8.w(wceVar13, R.dimen.space_12), yg8.w(wceVar13, R.dimen.space_16)), 1.0f);
                    bpy bpyVar = new bpy(R.string.guide_explore_more_guides_card_title);
                    mx8 mx8Var2 = zfx.a;
                    vlfVar.y(bpyVar, o7lVarD, null, l29.d, riy.Size100, null, null, 0, 0, null, wceVar13, 24576, 0, 996);
                } else {
                    wceVar13.w0();
                }
                return Unit.a;
            case 13:
                rk5 rk5Var14 = (rk5) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                wce wceVar14 = (wce) rk5Var14;
                if (wceVar14.t0(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    oo3.h(cn3.o0(R.drawable.illustration_denali_tent, wceVar14, 0), null, null, null, null, 0.0f, null, wceVar14, 56, 124);
                } else {
                    wceVar14.w0();
                }
                return Unit.a;
            case 14:
                rk5 rk5Var15 = (rk5) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                wce wceVar15 = (wce) rk5Var15;
                if (wceVar15.t0(iIntValue15 & 1, (iIntValue15 & 3) != 2)) {
                    g42 g42Var = al6.d;
                    ia3 ia3Var = jy9.o;
                    x05 x05VarA = v05.a(g42Var, ia3Var, wceVar15, 0);
                    int iHashCode2 = Long.hashCode(wceVar15.T);
                    q2q q2qVarP2 = wceVar15.p();
                    o7l o7lVarF2 = e78.F(wceVar15, l7lVar);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar15.J0();
                    if (wceVar15.S) {
                        wceVar15.o(vuhVar2);
                    } else {
                        wceVar15.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar15, x05VarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar15, q2qVarP2, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar15, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar15, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar15, o7lVarF2, wa1Var4);
                    uf30.x(phw.g(phw.r(l7lVar, 64.0f), 24.0f), wceVar15, 6);
                    zfx.b.getClass();
                    uf30.x(phw.g(jwo.e(l7lVar, y29.D, wceVar15, l7lVar, 0.8f), 32.0f), wceVar15, 6);
                    uf30.x(phw.g(jwo.e(l7lVar, 4.0f, wceVar15, l7lVar, 1.0f), 48.0f), wceVar15, 6);
                    float f2 = y29.G;
                    e78.d(wceVar15, phw.g(l7lVar, f2));
                    x05 x05VarA2 = v05.a(new j42(f2, true, new b31((byte) 25)), ia3Var, wceVar15, 0);
                    int iHashCode3 = Long.hashCode(wceVar15.T);
                    q2q q2qVarP3 = wceVar15.p();
                    o7l o7lVarF3 = e78.F(wceVar15, l7lVar);
                    wceVar15.J0();
                    if (wceVar15.S) {
                        wceVar15.o(vuhVar2);
                    } else {
                        wceVar15.U0();
                    }
                    h7z.f(wceVar15, x05VarA2, wa1Var);
                    h7z.f(wceVar15, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar15, wa1Var3, wceVar15, qa0Var);
                    h7z.f(wceVar15, o7lVarF3, wa1Var4);
                    wceVar15.F0(566867694);
                    for (int i = 0; i < 4; i++) {
                        uf30.i(wceVar15, 0);
                    }
                    jwo.r(wceVar15, false, true, true);
                } else {
                    wceVar15.w0();
                }
                return Unit.a;
            case 15:
                rk5 rk5Var16 = (rk5) obj;
                int iIntValue16 = ((Integer) obj2).intValue();
                wce wceVar16 = (wce) rk5Var16;
                if (wceVar16.t0(iIntValue16 & 1, (iIntValue16 & 3) != 2)) {
                    o7l o7lVarD2 = phw.d(l7lVar, 1.0f);
                    mok mokVarC = rj3.c(jy9.g, false);
                    int iHashCode4 = Long.hashCode(wceVar16.T);
                    q2q q2qVarP4 = wceVar16.p();
                    o7l o7lVarF4 = e78.F(wceVar16, o7lVarD2);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar16.J0();
                    if (wceVar16.S) {
                        wceVar16.o(vuhVar3);
                    } else {
                        wceVar16.U0();
                    }
                    h7z.f(wceVar16, mokVarC, ik5.g);
                    h7z.f(wceVar16, q2qVarP4, ik5.f);
                    h7z.f(wceVar16, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar16, ik5.k);
                    h7z.f(wceVar16, o7lVarF4, ik5.d);
                    vlf vlfVar2 = vlf.u;
                    bpy bpyVar2 = new bpy(R.string.failure_unknown_error);
                    uiy uiyVar = uiy.Size200;
                    mx8 mx8Var3 = zfx.a;
                    vlfVar2.I(bpyVar2, null, null, e19.d, uiyVar, 0, 0, null, null, null, wceVar16, 24576, 0, 998);
                    wceVar16.w(true);
                } else {
                    wceVar16.w0();
                }
                return Unit.a;
            case 16:
                rk5 rk5Var17 = (rk5) obj;
                int iIntValue17 = ((Integer) obj2).intValue();
                wce wceVar17 = (wce) rk5Var17;
                if (!wceVar17.t0(iIntValue17 & 1, (iIntValue17 & 3) != 2)) {
                    wceVar17.w0();
                }
                return Unit.a;
            case 17:
                rk5 rk5Var18 = (rk5) obj;
                int iIntValue18 = ((Integer) obj2).intValue();
                wce wceVar18 = (wce) rk5Var18;
                if (wceVar18.t0(iIntValue18 & 1, (iIntValue18 & 3) != 2)) {
                    oo3.h(cn3.o0(R.drawable.ic_denali_car, wceVar18, 0), null, ut3.F0(l7lVar, 12.0f), null, null, 0.0f, null, wceVar18, 440, SyslogConstants.LOG_CLOCK);
                } else {
                    wceVar18.w0();
                }
                return Unit.a;
            case 18:
                rk5 rk5Var19 = (rk5) obj;
                int iIntValue19 = ((Integer) obj2).intValue();
                wce wceVar19 = (wce) rk5Var19;
                if (wceVar19.t0(iIntValue19 & 1, (iIntValue19 & 3) != 2)) {
                    o7l o7lVarN = phw.n(l7lVar, 48.0f);
                    owt owtVar = pwt.a;
                    mx8 mx8Var4 = zfx.a;
                    eo1.h(o7lVarN, owtVar, ry8.d.d(wceVar19), 0L, null, 0.0f, v5g.c, wceVar19, 1572870, 56);
                } else {
                    wceVar19.w0();
                }
                return Unit.a;
            case 19:
                rk5 rk5Var20 = (rk5) obj;
                int iIntValue20 = ((Integer) obj2).intValue();
                wce wceVar20 = (wce) rk5Var20;
                if (wceVar20.t0(iIntValue20 & 1, (iIntValue20 & 3) != 2)) {
                    l7l l7lVar2 = l7l.b;
                    o7l o7lVarN2 = yg8.n(phw.e(l7lVar2, 1.0f), ry8.d.d(wceVar20), bb20.k);
                    x05 x05VarA3 = v05.a(al6.d, jy9.o, wceVar20, 0);
                    int iHashCode5 = Long.hashCode(wceVar20.T);
                    q2q q2qVarP5 = wceVar20.p();
                    o7l o7lVarF5 = e78.F(wceVar20, o7lVarN2);
                    jk5.j0.getClass();
                    vuh vuhVar4 = ik5.b;
                    wceVar20.J0();
                    if (wceVar20.S) {
                        wceVar20.o(vuhVar4);
                    } else {
                        wceVar20.U0();
                    }
                    h7z.f(wceVar20, x05VarA3, ik5.g);
                    h7z.f(wceVar20, q2qVarP5, ik5.f);
                    h7z.b(wceVar20, Integer.valueOf(iHashCode5), ik5.j);
                    h7z.e(wceVar20, ik5.k);
                    h7z.f(wceVar20, o7lVarF5, ik5.d);
                    e78.d(wceVar20, phw.g(l7lVar2, 100.0f));
                    vlf.u.y(new bpy(R.string.guides_trail_section_header), ut3.J0(l7lVar2, 24.0f, 0.0f, 0.0f, 0.0f, 14), null, null, riy.Size500, null, null, 0, 0, null, wceVar20, 24624, 0, 1004);
                    jwo.t(l7lVar2, 64.0f, wceVar20, true);
                } else {
                    wceVar20.w0();
                }
                return Unit.a;
            case 20:
                rk5 rk5Var21 = (rk5) obj;
                int iIntValue21 = ((Integer) obj2).intValue();
                wce wceVar21 = (wce) rk5Var21;
                if (wceVar21.t0(iIntValue21 & 1, (iIntValue21 & 3) != 2)) {
                    mx8 mx8Var5 = zfx.a;
                    kf60.i(ut3.J0(yg8.n(l7lVar, py8.d.d(wceVar21), bb20.k), 24.0f, bff.a, 24.0f, 0.0f, 8), wceVar21, 0);
                } else {
                    wceVar21.w0();
                }
                return Unit.a;
            case 21:
                rk5 rk5Var22 = (rk5) obj;
                int iIntValue22 = ((Integer) obj2).intValue();
                wce wceVar22 = (wce) rk5Var22;
                if (!wceVar22.t0(iIntValue22 & 1, (iIntValue22 & 3) != 2)) {
                    wceVar22.w0();
                }
                return Unit.a;
            case 22:
                rk5 rk5Var23 = (rk5) obj;
                int iIntValue23 = ((Integer) obj2).intValue();
                wce wceVar23 = (wce) rk5Var23;
                if (!wceVar23.t0(iIntValue23 & 1, (iIntValue23 & 3) != 2)) {
                    wceVar23.w0();
                }
                return Unit.a;
            case 23:
                rk5 rk5Var24 = (rk5) obj;
                int iIntValue24 = ((Integer) obj2).intValue();
                wce wceVar24 = (wce) rk5Var24;
                if (wceVar24.t0(iIntValue24 & 1, (iIntValue24 & 3) != 2)) {
                    o7l o7lVarH = hzg.H(ut3.J0(l7l.b, 2.0f, 2.0f, 2.0f, 0.0f, 8), fgw.Indicator);
                    mx8 mx8Var6 = zfx.a;
                    rj3.a(uq50.m(yg8.n(o7lVarH, qy8.d.d(wceVar24), bb20.k), 1.5f, l29.d.d(wceVar24), pwt.b(8.0f)), wceVar24, 0);
                } else {
                    wceVar24.w0();
                }
                return Unit.a;
            case 24:
                rk5 rk5Var25 = (rk5) obj;
                int iIntValue25 = ((Integer) obj2).intValue();
                wce wceVar25 = (wce) rk5Var25;
                if (wceVar25.t0(iIntValue25 & 1, (iIntValue25 & 3) != 2)) {
                    o7l o7lVarI = hzg.i(hzg.H(ut3.J0(l7l.b, 2.0f, 2.0f, 2.0f, 0.0f, 8), fgw.Indicator), pwt.b(8.0f));
                    mx8 mx8Var7 = zfx.a;
                    rj3.a(uq50.m(yg8.n(o7lVarI, qy8.d.d(wceVar25), bb20.k), 1.5f, cz8.d.d(wceVar25), pwt.b(8.0f)), wceVar25, 0);
                } else {
                    wceVar25.w0();
                }
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                rk5 rk5Var26 = (rk5) obj;
                int iIntValue26 = ((Integer) obj2).intValue();
                wce wceVar26 = (wce) rk5Var26;
                if (wceVar26.t0(iIntValue26 & 1, (iIntValue26 & 3) != 2)) {
                    oo3.h(cn3.o0(R.drawable.illustration_denali_flower, wceVar26, 0), null, null, null, null, 0.0f, null, wceVar26, 56, 124);
                } else {
                    wceVar26.w0();
                }
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                rk5 rk5Var27 = (rk5) obj;
                int iIntValue27 = ((Integer) obj2).intValue();
                wce wceVar27 = (wce) rk5Var27;
                if (!wceVar27.t0(iIntValue27 & 1, (iIntValue27 & 3) != 2)) {
                    wceVar27.w0();
                }
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                rk5 rk5Var28 = (rk5) obj;
                int iIntValue28 = ((Integer) obj2).intValue();
                wce wceVar28 = (wce) rk5Var28;
                if (!wceVar28.t0(iIntValue28 & 1, (iIntValue28 & 3) != 2)) {
                    wceVar28.w0();
                }
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                rk5 rk5Var29 = (rk5) obj;
                int iIntValue29 = ((Integer) obj2).intValue();
                wce wceVar29 = (wce) rk5Var29;
                if (wceVar29.t0(iIntValue29 & 1, (iIntValue29 & 3) != 2)) {
                    oo3.h(cn3.o0(R.drawable.ic_denali_caution, wceVar29, 0), null, null, null, null, 0.0f, null, wceVar29, 56, 124);
                } else {
                    wceVar29.w0();
                }
                return Unit.a;
            default:
                rk5 rk5Var30 = (rk5) obj;
                int iIntValue30 = ((Integer) obj2).intValue();
                wce wceVar30 = (wce) rk5Var30;
                if (wceVar30.t0(iIntValue30 & 1, (iIntValue30 & 3) != 2)) {
                    oo3.h(cn3.o0(R.drawable.ic_denali_live_share, wceVar30, 0), null, null, null, null, 0.0f, null, wceVar30, 56, 124);
                } else {
                    wceVar30.w0();
                }
                return Unit.a;
        }
    }
}
