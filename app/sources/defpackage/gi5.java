package defpackage;

import android.content.Context;
import android.text.format.DateFormat;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gi5 implements Function2 {
    public final /* synthetic */ byte b;

    public /* synthetic */ gi5(byte b) {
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
                    for (int i = 0; i < 3; i++) {
                        bx9 bx9Var = biw.a;
                        jy9 jy9Var = jy9.G;
                        float fW = yg8.w(wceVar, R.dimen.space_40);
                        float fW2 = yg8.w(wceVar, R.dimen.space_12);
                        l7l l7lVar2 = l7l.b;
                        jy9Var.F(phw.o(ut3.J0(l7lVar2, 0.0f, fW, 0.0f, fW2, 5), 283.0f, 16.0f), 0.0f, false, wceVar, 0, 6);
                        jy9Var.F(phw.o(l7lVar2, 177.0f, 8.0f), 0.0f, false, wceVar, 6, 6);
                    }
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    ia3 ia3Var = jy9.p;
                    g42 g42Var = al6.d;
                    x05 x05VarA = v05.a(g42Var, ia3Var, wceVar2, 48);
                    int iHashCode = Long.hashCode(wceVar2.T);
                    q2q q2qVarP = wceVar2.p();
                    l7l l7lVar3 = l7l.b;
                    o7l o7lVarF = e78.F(wceVar2, l7lVar3);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar2, x05VarA, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar2, q2qVarP, wa1Var2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    wa1 wa1Var3 = ik5.j;
                    h7z.b(wceVar2, numValueOf, wa1Var3);
                    qa0 qa0Var = ik5.k;
                    h7z.e(wceVar2, qa0Var);
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar2, o7lVarF, wa1Var4);
                    chg chgVar = chg.v;
                    chgVar.s(phw.c(phw.e(l7lVar3, 1.0f), 0.5f), wceVar2, 6);
                    o7l o7lVarC = phw.c(phw.e(ut3.F0(l7lVar3, 24.0f), 1.0f), 1.0f);
                    ofj ofjVar = al6.h;
                    ia3 ia3Var2 = jy9.o;
                    x05 x05VarA2 = v05.a(ofjVar, ia3Var2, wceVar2, 6);
                    int iHashCode2 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP2 = wceVar2.p();
                    o7l o7lVarF2 = e78.F(wceVar2, o7lVarC);
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, x05VarA2, wa1Var);
                    h7z.f(wceVar2, q2qVarP2, wa1Var2);
                    u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
                    h7z.f(wceVar2, o7lVarF2, wa1Var4);
                    x05 x05VarA3 = v05.a(g42Var, ia3Var2, wceVar2, 0);
                    int iHashCode3 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP3 = wceVar2.p();
                    o7l o7lVarF3 = e78.F(wceVar2, l7lVar3);
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, x05VarA3, wa1Var);
                    h7z.f(wceVar2, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
                    h7z.f(wceVar2, o7lVarF3, wa1Var4);
                    chgVar.s(phw.e(phw.g(ut3.J0(l7lVar3, 0.0f, 0.0f, 0.0f, 8.0f, 7), 24.0f), 0.9f), wceVar2, 6);
                    chgVar.s(phw.e(phw.g(l7lVar3, 24.0f), 0.5f), wceVar2, 6);
                    wceVar2.w(true);
                    chgVar.s(phw.r(phw.g(new uvh(1.0f, false), 16.0f), 80.0f), wceVar2, 0);
                    wceVar2.w(true);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                rk5 rk5Var3 = (rk5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    al6.P(wceVar3, 0);
                } else {
                    wceVar3.w0();
                }
                break;
            case 3:
                rk5 rk5Var4 = (rk5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    for (int i2 = 0; i2 < 3; i2++) {
                        bx9 bx9Var2 = biw.a;
                        jy9 jy9Var2 = jy9.G;
                        float fW3 = yg8.w(wceVar4, R.dimen.space_40);
                        float fW4 = yg8.w(wceVar4, R.dimen.space_12);
                        l7l l7lVar4 = l7l.b;
                        jy9Var2.F(phw.o(ut3.J0(l7lVar4, 0.0f, fW3, 0.0f, fW4, 5), 283.0f, 16.0f), 0.0f, false, wceVar4, 0, 6);
                        jy9Var2.F(phw.o(l7lVar4, 177.0f, 8.0f), 0.0f, false, wceVar4, 6, 6);
                    }
                } else {
                    wceVar4.w0();
                }
                break;
            case 4:
                rk5 rk5Var5 = (rk5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    bti.z(wceVar5, 0);
                } else {
                    wceVar5.w0();
                }
                break;
            case 5:
                rk5 rk5Var6 = (rk5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                wce wceVar6 = (wce) rk5Var6;
                if (!wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    wceVar6.w0();
                }
                break;
            case 6:
                rk5 rk5Var7 = (rk5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    p2j.C(dl10.a, uq50.d0(wceVar7, R.string.spotlight_upsell_peak_module_inline_title), phw.d(l7lVar, 1.0f), ofj.g, null, null, wceVar7, 3456, 48);
                } else {
                    wceVar7.w0();
                }
                break;
            case 7:
                rk5 rk5Var8 = (rk5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    gfj.k(null, wceVar8, 0);
                } else {
                    wceVar8.w0();
                }
                break;
            case 8:
                rk5 rk5Var9 = (rk5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    mx8 mx8Var = zfx.a;
                    o7l o7lVarN = yg8.n(l7lVar, ry8.d.d(wceVar9), pwt.a);
                    zfx.b.getClass();
                    o7l o7lVarF0 = ut3.F0(o7lVarN, y29.D);
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iHashCode4 = Long.hashCode(wceVar9.T);
                    q2q q2qVarP4 = wceVar9.p();
                    o7l o7lVarF4 = e78.F(wceVar9, o7lVarF0);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar9.J0();
                    if (wceVar9.S) {
                        wceVar9.o(vuhVar2);
                    } else {
                        wceVar9.U0();
                    }
                    h7z.f(wceVar9, mokVarC, ik5.g);
                    h7z.f(wceVar9, q2qVarP4, ik5.f);
                    h7z.b(wceVar9, Integer.valueOf(iHashCode4), ik5.j);
                    h7z.e(wceVar9, ik5.k);
                    h7z.f(wceVar9, o7lVarF4, ik5.d);
                    ofj.p.o(bx8.f, null, null, m8g.Medium, null, wceVar9, 3126, 20);
                    wceVar9.w(true);
                } else {
                    wceVar9.w0();
                }
                break;
            case 9:
                rk5 rk5Var10 = (rk5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    pgj.d(null, wceVar10, 0);
                } else {
                    wceVar10.w0();
                }
                break;
            case 10:
                rk5 rk5Var11 = (rk5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                wce wceVar11 = (wce) rk5Var11;
                if (wceVar11.t0(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    oo3.h(cn3.o0(R.drawable.illustration_denali_binoculars, wceVar11, 0), null, null, null, null, 0.0f, null, wceVar11, 56, 124);
                } else {
                    wceVar11.w0();
                }
                break;
            case 11:
                rk5 rk5Var12 = (rk5) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                wce wceVar12 = (wce) rk5Var12;
                if (wceVar12.t0(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    z7j.k(wceVar12, 0);
                } else {
                    wceVar12.w0();
                }
                break;
            case 12:
                rk5 rk5Var13 = (rk5) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                wce wceVar13 = (wce) rk5Var13;
                if (wceVar13.t0(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    boolean zIs24HourFormat = DateFormat.is24HourFormat((Context) wceVar13.n(AndroidCompositionLocals_androidKt.b));
                    em00 em00Var = em00.Day;
                    boolean zI = wceVar13.i(zIs24HourFormat);
                    Object objO0 = wceVar13.o0();
                    pk5 pk5Var = qk5.a;
                    if (zI || objO0 == pk5Var) {
                        IntRange intRange = weq.a;
                        ArrayList arrayList = new ArrayList(jz4.q(10, intRange));
                        Iterator it = intRange.iterator();
                        while (((oug) it).d) {
                            int iNextInt = ((hug) it).nextInt();
                            IntRange intRange2 = km00.b;
                            arrayList.add(r2j.J(iNextInt, zIs24HourFormat));
                        }
                        dm00 dm00Var = new dm00(weq.c, 44, arrayList, weq.b);
                        wceVar13.R0(dm00Var);
                        objO0 = dm00Var;
                    }
                    dm00 dm00Var2 = (dm00) objO0;
                    Object objO1 = wceVar13.o0();
                    if (objO1 == pk5Var) {
                        objO1 = new xi4((byte) 28);
                        wceVar13.R0(objO1);
                    }
                    iyi.k(em00Var, dm00Var2, (Function1) objO1, 0.0f, wceVar13, 3462);
                } else {
                    wceVar13.w0();
                }
                break;
            case 13:
                rk5 rk5Var14 = (rk5) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                wce wceVar14 = (wce) rk5Var14;
                if (!wceVar14.t0(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    wceVar14.w0();
                }
                break;
            case 14:
                rk5 rk5Var15 = (rk5) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                wce wceVar15 = (wce) rk5Var15;
                if (wceVar15.t0(iIntValue15 & 1, (iIntValue15 & 3) != 2)) {
                    q8g.a(cn3.o0(R.drawable.ic_denali_arrow_sq, wceVar15, 0), uq50.d0(wceVar15, R.string.button_back_content_description), a930.P(l7lVar, 180.0f), 0L, wceVar15, 392, 8);
                } else {
                    wceVar15.w0();
                }
                break;
            case 15:
                rk5 rk5Var16 = (rk5) obj;
                int iIntValue16 = ((Integer) obj2).intValue();
                wce wceVar16 = (wce) rk5Var16;
                if (wceVar16.t0(iIntValue16 & 1, (iIntValue16 & 3) != 2)) {
                    oo3.h(cn3.o0(R.drawable.illustration_denali_backpack, wceVar16, 0), null, null, null, null, 0.0f, null, wceVar16, 56, 124);
                } else {
                    wceVar16.w0();
                }
                break;
            case 16:
                rk5 rk5Var17 = (rk5) obj;
                int iIntValue17 = ((Integer) obj2).intValue();
                wce wceVar17 = (wce) rk5Var17;
                if (wceVar17.t0(iIntValue17 & 1, (iIntValue17 & 3) != 2)) {
                    t2j.p(wceVar17, 0);
                } else {
                    wceVar17.w0();
                }
                break;
            case 17:
                rk5 rk5Var18 = (rk5) obj;
                int iIntValue18 = ((Integer) obj2).intValue();
                wce wceVar18 = (wce) rk5Var18;
                if (wceVar18.t0(iIntValue18 & 1, (iIntValue18 & 3) != 2)) {
                    t2j.s(null, wceVar18, 0);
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
                if (!wceVar20.t0(iIntValue20 & 1, (iIntValue20 & 3) != 2)) {
                    wceVar20.w0();
                }
                break;
            case 20:
                rk5 rk5Var21 = (rk5) obj;
                int iIntValue21 = ((Integer) obj2).intValue();
                wce wceVar21 = (wce) rk5Var21;
                if (wceVar21.t0(iIntValue21 & 1, (iIntValue21 & 3) != 2)) {
                    oo3.h(cn3.o0(R.drawable.illustration_denali_binoculars, wceVar21, 0), null, null, null, null, 0.0f, null, wceVar21, 56, 124);
                } else {
                    wceVar21.w0();
                }
                break;
            case 21:
                rk5 rk5Var22 = (rk5) obj;
                int iIntValue22 = ((Integer) obj2).intValue();
                wce wceVar22 = (wce) rk5Var22;
                if (wceVar22.t0(iIntValue22 & 1, (iIntValue22 & 3) != 2)) {
                    bx9 bx9Var3 = biw.a;
                    jy9.G.w(6, wceVar22, phw.d(l7lVar, 1.0f), false);
                } else {
                    wceVar22.w0();
                }
                break;
            case 22:
                rk5 rk5Var23 = (rk5) obj;
                int iIntValue23 = ((Integer) obj2).intValue();
                wce wceVar23 = (wce) rk5Var23;
                if (wceVar23.t0(iIntValue23 & 1, (iIntValue23 & 3) != 2)) {
                    j42 j42Var = new j42(12.0f, true, new b31((byte) 25));
                    ia3 ia3Var3 = jy9.o;
                    x05 x05VarA4 = v05.a(j42Var, ia3Var3, wceVar23, 6);
                    int iHashCode5 = Long.hashCode(wceVar23.T);
                    q2q q2qVarP5 = wceVar23.p();
                    l7l l7lVar5 = l7l.b;
                    o7l o7lVarF5 = e78.F(wceVar23, l7lVar5);
                    jk5.j0.getClass();
                    vuh vuhVar3 = ik5.b;
                    wceVar23.J0();
                    if (wceVar23.S) {
                        wceVar23.o(vuhVar3);
                    } else {
                        wceVar23.U0();
                    }
                    wa1 wa1Var5 = ik5.g;
                    h7z.f(wceVar23, x05VarA4, wa1Var5);
                    wa1 wa1Var6 = ik5.f;
                    h7z.f(wceVar23, q2qVarP5, wa1Var6);
                    Integer numValueOf2 = Integer.valueOf(iHashCode5);
                    wa1 wa1Var7 = ik5.j;
                    h7z.b(wceVar23, numValueOf2, wa1Var7);
                    qa0 qa0Var2 = ik5.k;
                    h7z.e(wceVar23, qa0Var2);
                    wa1 wa1Var8 = ik5.d;
                    h7z.f(wceVar23, o7lVarF5, wa1Var8);
                    o7l o7lVarJ0 = ut3.J0(l7lVar5, 0.0f, 24.0f, 0.0f, 0.0f, 13);
                    h42 h42Var = al6.b;
                    ja3 ja3Var = jy9.l;
                    idu iduVarA = hdu.a(h42Var, ja3Var, wceVar23, 0);
                    int iHashCode6 = Long.hashCode(wceVar23.T);
                    q2q q2qVarP6 = wceVar23.p();
                    o7l o7lVarF6 = e78.F(wceVar23, o7lVarJ0);
                    wceVar23.J0();
                    if (wceVar23.S) {
                        wceVar23.o(vuhVar3);
                    } else {
                        wceVar23.U0();
                    }
                    h7z.f(wceVar23, iduVarA, wa1Var5);
                    h7z.f(wceVar23, q2qVarP6, wa1Var6);
                    u.A(iHashCode6, wceVar23, wa1Var7, wceVar23, qa0Var2);
                    h7z.f(wceVar23, o7lVarF6, wa1Var8);
                    bx9 bx9Var4 = biw.a;
                    jy9 jy9Var3 = jy9.G;
                    jy9Var3.F(phw.n(l7lVar5, 48.0f), 0.0f, false, wceVar23, 6, 6);
                    o7l o7lVarJ1 = ut3.J0(phw.g(l7lVar5, 48.0f), 16.0f, 0.0f, 0.0f, 0.0f, 14);
                    x05 x05VarA5 = v05.a(al6.i, ia3Var3, wceVar23, 6);
                    int iHashCode7 = Long.hashCode(wceVar23.T);
                    q2q q2qVarP7 = wceVar23.p();
                    o7l o7lVarF7 = e78.F(wceVar23, o7lVarJ1);
                    wceVar23.J0();
                    if (wceVar23.S) {
                        wceVar23.o(vuhVar3);
                    } else {
                        wceVar23.U0();
                    }
                    h7z.f(wceVar23, x05VarA5, wa1Var5);
                    h7z.f(wceVar23, q2qVarP7, wa1Var6);
                    u.A(iHashCode7, wceVar23, wa1Var7, wceVar23, qa0Var2);
                    h7z.f(wceVar23, o7lVarF7, wa1Var8);
                    jy9Var3.w(0, wceVar23, phw.o(l7lVar5, 126.0f, 12.0f), false);
                    jy9Var3.w(0, wceVar23, phw.o(l7lVar5, 164.0f, 12.0f), false);
                    wceVar23.w(true);
                    wceVar23.w(true);
                    idu iduVarA2 = hdu.a(new j42(16.0f, true, new b31((byte) 25)), ja3Var, wceVar23, 6);
                    int iHashCode8 = Long.hashCode(wceVar23.T);
                    q2q q2qVarP8 = wceVar23.p();
                    o7l o7lVarF8 = e78.F(wceVar23, l7lVar5);
                    wceVar23.J0();
                    if (wceVar23.S) {
                        wceVar23.o(vuhVar3);
                    } else {
                        wceVar23.U0();
                    }
                    h7z.f(wceVar23, iduVarA2, wa1Var5);
                    h7z.f(wceVar23, q2qVarP8, wa1Var6);
                    u.A(iHashCode8, wceVar23, wa1Var7, wceVar23, qa0Var2);
                    h7z.f(wceVar23, o7lVarF8, wa1Var8);
                    jy9Var3.w(0, wceVar23, phw.o(l7lVar5, 64.0f, 24.0f), false);
                    jy9Var3.w(0, wceVar23, phw.o(l7lVar5, 48.0f, 24.0f), false);
                    wceVar23.w(true);
                    jy9Var3.w(6, wceVar23, ut3.J0(phw.g(phw.e(l7lVar5, 1.0f), 12.0f), 0.0f, 0.0f, 16.0f, 0.0f, 11), false);
                    jy9Var3.w(6, wceVar23, ut3.J0(phw.g(phw.e(l7lVar5, 1.0f), 12.0f), 0.0f, 0.0f, 24.0f, 0.0f, 11), false);
                    jy9Var3.w(6, wceVar23, ut3.J0(phw.g(phw.e(l7lVar5, 1.0f), 12.0f), 0.0f, 0.0f, 64.0f, 0.0f, 11), false);
                    e78.d(wceVar23, ut3.J0(phw.g(l7lVar5, 1.0f), 0.0f, 32.0f, 0.0f, 0.0f, 13));
                    wceVar23.w(true);
                } else {
                    wceVar23.w0();
                }
                break;
            case 23:
                rk5 rk5Var24 = (rk5) obj;
                int iIntValue24 = ((Integer) obj2).intValue();
                wce wceVar24 = (wce) rk5Var24;
                if (wceVar24.t0(1 & iIntValue24, (iIntValue24 & 3) != 2)) {
                    bx9 bx9Var5 = biw.a;
                    vlf.c.s(false, j62.e, wceVar24, 48, 1);
                } else {
                    wceVar24.w0();
                }
                break;
            case 24:
                rk5 rk5Var25 = (rk5) obj;
                int iIntValue25 = ((Integer) obj2).intValue();
                wce wceVar25 = (wce) rk5Var25;
                if (wceVar25.t0(1 & iIntValue25, (iIntValue25 & 3) != 2)) {
                    tzz.a.a(null, wceVar25, 48);
                } else {
                    wceVar25.w0();
                }
                break;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                rk5 rk5Var26 = (rk5) obj;
                int iIntValue26 = ((Integer) obj2).intValue();
                wce wceVar26 = (wce) rk5Var26;
                if (wceVar26.t0(1 & iIntValue26, (iIntValue26 & 3) != 2)) {
                    tzz.a.a(null, wceVar26, 48);
                } else {
                    wceVar26.w0();
                }
                break;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                rk5 rk5Var27 = (rk5) obj;
                int iIntValue27 = ((Integer) obj2).intValue();
                wce wceVar27 = (wce) rk5Var27;
                if (wceVar27.t0(1 & iIntValue27, (iIntValue27 & 3) != 2)) {
                    a3j.d(wceVar27, 0);
                } else {
                    wceVar27.w0();
                }
                break;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                rk5 rk5Var28 = (rk5) obj;
                int iIntValue28 = ((Integer) obj2).intValue();
                wce wceVar28 = (wce) rk5Var28;
                if (wceVar28.t0(1 & iIntValue28, (iIntValue28 & 3) != 2)) {
                    uhj.m(wceVar28, 0);
                } else {
                    wceVar28.w0();
                }
                break;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                rk5 rk5Var29 = (rk5) obj;
                int iIntValue29 = ((Integer) obj2).intValue();
                wce wceVar29 = (wce) rk5Var29;
                if (wceVar29.t0(1 & iIntValue29, (iIntValue29 & 3) != 2)) {
                    oo3.h(cn3.o0(R.drawable.alltrails_wordmark_neon_24, wceVar29, 0), null, phw.g(l7lVar, 19.0f), null, null, 0.0f, null, wceVar29, 440, SyslogConstants.LOG_CLOCK);
                } else {
                    wceVar29.w0();
                }
                break;
            default:
                rk5 rk5Var30 = (rk5) obj;
                int iIntValue30 = ((Integer) obj2).intValue();
                wce wceVar30 = (wce) rk5Var30;
                if (wceVar30.t0(1 & iIntValue30, (iIntValue30 & 3) != 2)) {
                    jy9.t.H(null, null, 0.0f, wceVar30, 0, 7);
                } else {
                    wceVar30.w0();
                }
                break;
        }
        return Unit.a;
    }
}
