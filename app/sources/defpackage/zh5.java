package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class zh5 implements Function2 {
    public final /* synthetic */ byte b;

    public /* synthetic */ zh5(byte b) {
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
                    oo3.h(cn3.o0(R.drawable.illustration_denali_tent, wceVar, 0), null, null, null, null, 0.0f, null, wceVar, 56, 124);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (!wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    wceVar2.w0();
                }
                break;
            case 2:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    o7l o7lVarH0 = ut3.H0(l7lVar, 16.0f, 0.0f, 2);
                    x05 x05VarA = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar3, 0);
                    int iHashCode = Long.hashCode(wceVar3.T);
                    q2q q2qVarP = wceVar3.p();
                    o7l o7lVarF = e78.F(wceVar3, o7lVarH0);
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
                    q2j.g(wceVar3, 0);
                    q2j.v(wceVar3, 0);
                    q2j.f(wceVar3, 0);
                    q2j.c(0.0f, wceVar3, 0, 1);
                    wceVar3.w(true);
                } else {
                    wceVar3.w0();
                }
                break;
            case 3:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    o7l o7lVarH1 = ut3.H0(l7lVar, 16.0f, 0.0f, 2);
                    x05 x05VarA2 = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar4, 0);
                    int iHashCode2 = Long.hashCode(wceVar4.T);
                    q2q q2qVarP2 = wceVar4.p();
                    o7l o7lVarF2 = e78.F(wceVar4, o7lVarH1);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar4.J0();
                    if (wceVar4.S) {
                        wceVar4.o(vuhVar2);
                    } else {
                        wceVar4.U0();
                    }
                    h7z.f(wceVar4, x05VarA2, ik5.g);
                    h7z.f(wceVar4, q2qVarP2, ik5.f);
                    h7z.b(wceVar4, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar4, ik5.k);
                    h7z.f(wceVar4, o7lVarF2, ik5.d);
                    q2j.g(wceVar4, 0);
                    q2j.v(wceVar4, 0);
                    wceVar4.w(true);
                } else {
                    wceVar4.w0();
                }
                break;
            case 4:
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    o7l o7lVarH2 = ut3.H0(l7lVar, 16.0f, 0.0f, 2);
                    x05 x05VarA3 = v05.a(new j42(y29.C, true, new b31((byte) 25)), jy9.o, wceVar5, 0);
                    int iHashCode3 = Long.hashCode(wceVar5.T);
                    q2q q2qVarP3 = wceVar5.p();
                    o7l o7lVarF3 = e78.F(wceVar5, o7lVarH2);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar5.J0();
                    if (wceVar5.S) {
                        wceVar5.o(vuhVar3);
                    } else {
                        wceVar5.U0();
                    }
                    h7z.f(wceVar5, x05VarA3, ik5.g);
                    h7z.f(wceVar5, q2qVarP3, ik5.f);
                    h7z.b(wceVar5, Integer.valueOf(iHashCode3), ik5.j);
                    h7z.e(wceVar5, ik5.k);
                    h7z.f(wceVar5, o7lVarF3, ik5.d);
                    q2j.f(wceVar5, 0);
                    q2j.c(120.0f, wceVar5, 6, 0);
                    wceVar5.w(true);
                } else {
                    wceVar5.w0();
                }
                break;
            case 5:
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    zfx.b.getClass();
                    oo3.h(cn3.o0(R.drawable.ic_denali_download_filled, wceVar6, 0), null, phw.n(l7lVar, y29.I), null, null, 0.0f, null, wceVar6, 56, SyslogConstants.LOG_CLOCK);
                } else {
                    wceVar6.w0();
                }
                break;
            case 6:
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    Object objD = d6e.d(1283600379, -492369756, wceVar7);
                    if (objD == qk5.a) {
                        objD = new p2x();
                        wceVar7.R0(objD);
                    }
                    wceVar7.w(false);
                    p2x p2xVar = (p2x) objD;
                    p2xVar.getClass();
                    n2x n2xVar = (n2x) ((nqw) p2xVar.g).getValue();
                    xpy xpyVar = xpy.c;
                    n2xVar.getClass();
                    xpyVar.getClass();
                    ((nqw) n2xVar.g).setValue(xpyVar);
                    Unit unit = Unit.a;
                    wceVar7.w(false);
                    fti.j(p2xVar, wceVar7, 0, 15);
                } else {
                    wceVar7.w0();
                }
                break;
            case 7:
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (!wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    wceVar8.w0();
                }
                break;
            case 8:
                rk5 rk5Var9 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    cpk.c(wceVar9, 0);
                } else {
                    wceVar9.w0();
                }
                break;
            case 9:
                rk5 rk5Var10 = (rk5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    cpk.c(wceVar10, 0);
                } else {
                    wceVar10.w0();
                }
                break;
            case 10:
                rk5 rk5Var11 = (rk5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                wce wceVar11 = (wce) rk5Var11;
                if (wceVar11.t0(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    ofj ofjVar = ofj.p;
                    zfx.a.getClass();
                    mx8 mx8Var = mx8.a;
                    ofjVar.o(hx8.f, null, null, m8g.Medium, null, wceVar11, 3120, 20);
                } else {
                    wceVar11.w0();
                }
                break;
            case 11:
                rk5 rk5Var12 = (rk5) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                wce wceVar12 = (wce) rk5Var12;
                if (wceVar12.t0(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    ofj ofjVar2 = ofj.p;
                    zfx.a.getClass();
                    mx8 mx8Var2 = mx8.a;
                    ofjVar2.o(gx8.j, uq50.d0(wceVar12, R.string.observation_logbook_button_explore), null, m8g.Medium, null, wceVar12, 3072, 20);
                } else {
                    wceVar12.w0();
                }
                break;
            case 12:
                rk5 rk5Var13 = (rk5) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                wce wceVar13 = (wce) rk5Var13;
                if (!wceVar13.t0(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    wceVar13.w0();
                }
                break;
            case 13:
                rk5 rk5Var14 = (rk5) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                wce wceVar14 = (wce) rk5Var14;
                if (wceVar14.t0(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    rj3.a(phw.g(phw.e(l7lVar, 0.6f), 20.0f), wceVar14, 6);
                } else {
                    wceVar14.w0();
                }
                break;
            case 14:
                rk5 rk5Var15 = (rk5) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                wce wceVar15 = (wce) rk5Var15;
                if (wceVar15.t0(iIntValue15 & 1, (iIntValue15 & 3) != 2)) {
                    rj3.a(phw.g(phw.e(l7lVar, 1.0f), 120.0f), wceVar15, 6);
                } else {
                    wceVar15.w0();
                }
                break;
            case 15:
                rk5 rk5Var16 = (rk5) obj;
                int iIntValue16 = ((Integer) obj2).intValue();
                wce wceVar16 = (wce) rk5Var16;
                if (!wceVar16.t0(iIntValue16 & 1, (iIntValue16 & 3) != 2)) {
                    wceVar16.w0();
                }
                break;
            case 16:
                rk5 rk5Var17 = (rk5) obj;
                int iIntValue17 = ((Integer) obj2).intValue();
                wce wceVar17 = (wce) rk5Var17;
                if (wceVar17.t0(iIntValue17 & 1, (iIntValue17 & 3) != 2)) {
                    p2j.b(new apy("Clear chevron pulsing animation"), in5.b, phw.e(l7lVar, 1.0f), wceVar17, 432, 0);
                    p2j.b(new apy("Clear airplane mode battery modal shown state"), h5m.b, phw.e(l7lVar, 1.0f), wceVar17, 432, 0);
                    p2j.b(new apy("Clear route swipe indicator"), ikm.b, phw.e(l7lVar, 1.0f), wceVar17, 432, 0);
                } else {
                    wceVar17.w0();
                }
                break;
            case 17:
                rk5 rk5Var18 = (rk5) obj;
                int iIntValue18 = ((Integer) obj2).intValue();
                wce wceVar18 = (wce) rk5Var18;
                if (wceVar18.t0(iIntValue18 & 1, (iIntValue18 & 3) != 2)) {
                    p2j.A(new apy("Show trail session overlay"), gqm.TrailSessionOverlayVisible, null, wceVar18, 48);
                    p2j.A(new apy("Show cue locations"), gqm.CueMarkersEnabled, null, wceVar18, 48);
                    p2j.A(new apy("Highlight current segment"), gqm.CurrentSegmentHighlightEnabled, null, wceVar18, 48);
                } else {
                    wceVar18.w0();
                }
                break;
            case 18:
                rk5 rk5Var19 = (rk5) obj;
                int iIntValue19 = ((Integer) obj2).intValue();
                wce wceVar19 = (wce) rk5Var19;
                if (!wceVar19.t0(iIntValue19 & 1, (iIntValue19 & 3) != 2)) {
                    wceVar19.w0();
                }
                break;
            case 19:
                rk5 rk5Var20 = (rk5) obj;
                int iIntValue20 = ((Integer) obj2).intValue();
                wce wceVar20 = (wce) rk5Var20;
                if (wceVar20.t0(iIntValue20 & 1, (iIntValue20 & 3) != 2)) {
                    fzm.f(wceVar20, 0);
                } else {
                    wceVar20.w0();
                }
                break;
            case 20:
                rk5 rk5Var21 = (rk5) obj;
                int iIntValue21 = ((Integer) obj2).intValue();
                wce wceVar21 = (wce) rk5Var21;
                if (wceVar21.t0(iIntValue21 & 1, (iIntValue21 & 3) != 2)) {
                    vlf.u.I(new apy("No Override"), null, null, null, null, 0, 0, null, null, null, wceVar21, 0, 0, 1022);
                } else {
                    wceVar21.w0();
                }
                break;
            case 21:
                rk5 rk5Var22 = (rk5) obj;
                int iIntValue22 = ((Integer) obj2).intValue();
                wce wceVar22 = (wce) rk5Var22;
                if (wceVar22.t0(iIntValue22 & 1, (iIntValue22 & 3) != 2)) {
                    vlf vlfVar = vlf.u;
                    bpy bpyVar = new bpy(R.string.feed_null_state_message);
                    uhy uhyVar = new uhy(3);
                    mx8 mx8Var3 = zfx.a;
                    vlfVar.I(bpyVar, null, uhyVar, o29.d, uiy.Size200, 0, 0, null, null, null, wceVar22, 24576, 0, 994);
                } else {
                    wceVar22.w0();
                }
                break;
            case 22:
                rk5 rk5Var23 = (rk5) obj;
                int iIntValue23 = ((Integer) obj2).intValue();
                wce wceVar23 = (wce) rk5Var23;
                if (wceVar23.t0(iIntValue23 & 1, (iIntValue23 & 3) != 2)) {
                    b39.a((k8) wceVar23.n(b39.b), false, null, u84.f, wceVar23, 3072, 6);
                } else {
                    wceVar23.w0();
                }
                break;
            case 23:
                rk5 rk5Var24 = (rk5) obj;
                int iIntValue24 = ((Integer) obj2).intValue();
                wce wceVar24 = (wce) rk5Var24;
                if (wceVar24.t0(iIntValue24 & 1, (iIntValue24 & 3) != 2)) {
                    bx9 bx9Var = biw.a;
                    jy9.G.F(jq6.n(0.8066038f, l7lVar, false), y29.m, false, wceVar24, 6, 4);
                } else {
                    wceVar24.w0();
                }
                break;
            case 24:
                rk5 rk5Var25 = (rk5) obj;
                int iIntValue25 = ((Integer) obj2).intValue();
                wce wceVar25 = (wce) rk5Var25;
                if (wceVar25.t0(iIntValue25 & 1, (iIntValue25 & 3) != 2)) {
                    for (int i = 0; i < 5; i++) {
                        bx9 bx9Var2 = biw.a;
                        jy9 jy9Var = jy9.G;
                        o7l o7lVarD = phw.d(l7lVar, 1.0f);
                        zfx.b.getClass();
                        jy9Var.F(phw.g(ut3.G0(o7lVarD, y29.G, y29.A), y29.E), y29.k, false, wceVar25, 0, 4);
                    }
                } else {
                    wceVar25.w0();
                }
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                rk5 rk5Var26 = (rk5) obj;
                int iIntValue26 = ((Integer) obj2).intValue();
                wce wceVar26 = (wce) rk5Var26;
                if (wceVar26.t0(iIntValue26 & 1, (iIntValue26 & 3) != 2)) {
                    float fW = yg8.w(wceVar26, R.dimen.space_300);
                    l7l l7lVar2 = l7l.b;
                    o7l o7lVarH3 = ut3.H0(l7lVar2, fW, 0.0f, 2);
                    x05 x05VarA4 = v05.a(al6.d, jy9.o, wceVar26, 0);
                    int iHashCode4 = Long.hashCode(wceVar26.T);
                    q2q q2qVarP4 = wceVar26.p();
                    o7l o7lVarF4 = e78.F(wceVar26, o7lVarH3);
                    jk5.j0.getClass();
                    vuh vuhVar4 = ik5.b;
                    wceVar26.J0();
                    if (wceVar26.S) {
                        wceVar26.o(vuhVar4);
                    } else {
                        wceVar26.U0();
                    }
                    h7z.f(wceVar26, x05VarA4, ik5.g);
                    h7z.f(wceVar26, q2qVarP4, ik5.f);
                    h7z.b(wceVar26, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar26, ik5.k);
                    h7z.f(wceVar26, o7lVarF4, ik5.d);
                    bx9 bx9Var3 = biw.a;
                    jy9 jy9Var2 = jy9.G;
                    jy9Var2.F(phw.o(ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, yg8.w(wceVar26, R.dimen.space_300), 7), 96.0f, 36.0f), 0.0f, false, wceVar26, 0, 6);
                    jy9Var2.F(phw.o(ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, yg8.w(wceVar26, R.dimen.space_100), 7), 300.0f, 12.0f), 0.0f, false, wceVar26, 0, 6);
                    jy9Var2.F(phw.o(ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, yg8.w(wceVar26, R.dimen.space_150), 7), 280.0f, 12.0f), 0.0f, false, wceVar26, 0, 6);
                    jy9Var2.F(phw.o(ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, yg8.w(wceVar26, R.dimen.space_100), 7), 317.0f, 8.0f), 0.0f, false, wceVar26, 0, 6);
                    jy9Var2.F(phw.o(ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, yg8.w(wceVar26, R.dimen.space_150), 7), 160.0f, 12.0f), 0.0f, false, wceVar26, 0, 6);
                    wceVar26.w(true);
                } else {
                    wceVar26.w0();
                }
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                rk5 rk5Var27 = (rk5) obj;
                int iIntValue27 = ((Integer) obj2).intValue();
                wce wceVar27 = (wce) rk5Var27;
                if (wceVar27.t0(iIntValue27 & 1, (iIntValue27 & 3) != 2)) {
                    oo3.h(cn3.o0(R.drawable.illustration_denali_tent, wceVar27, 0), uq50.d0(wceVar27, R.string.park_download_education_alert_offline_title), null, null, null, 0.0f, null, wceVar27, 8, 124);
                } else {
                    wceVar27.w0();
                }
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                rk5 rk5Var28 = (rk5) obj;
                int iIntValue28 = ((Integer) obj2).intValue();
                wce wceVar28 = (wce) rk5Var28;
                if (wceVar28.t0(iIntValue28 & 1, (iIntValue28 & 3) != 2)) {
                    ofj ofjVar3 = ofj.p;
                    mx8 mx8Var4 = mx8.a;
                    dx8 dx8Var = dx8.r;
                    m8g m8gVar = m8g.Large;
                    mx8 mx8Var5 = zfx.a;
                    ofjVar3.a(dx8Var, a9g.b, "", null, m8gVar, b29.d, wceVar28, 25008, 8);
                } else {
                    wceVar28.w0();
                }
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                rk5 rk5Var29 = (rk5) obj;
                int iIntValue29 = ((Integer) obj2).intValue();
                wce wceVar29 = (wce) rk5Var29;
                if (wceVar29.t0(iIntValue29 & 1, (iIntValue29 & 3) != 2)) {
                    bx9 bx9Var4 = biw.a;
                    jy9.G.G(6, wceVar29, phw.d(l7lVar, 1.0f), false);
                } else {
                    wceVar29.w0();
                }
                break;
            default:
                rk5 rk5Var30 = (rk5) obj;
                int iIntValue30 = ((Integer) obj2).intValue();
                wce wceVar30 = (wce) rk5Var30;
                if (wceVar30.t0(iIntValue30 & 1, (iIntValue30 & 3) != 2)) {
                    r9j.l(null, wceVar30, 0);
                } else {
                    wceVar30.w0();
                }
                break;
        }
        return Unit.a;
    }
}
