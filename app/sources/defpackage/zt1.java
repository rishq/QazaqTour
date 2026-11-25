package defpackage;

import androidx.compose.foundation.b;
import com.alltrails.alltrails.R;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zt1 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Function1 c;

    public /* synthetic */ zt1(Function1 function1, byte b) {
        this.b = b;
        this.c = function1;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        byte b2 = 12;
        byte b3 = 5;
        byte b4 = 3;
        byte b5 = 8;
        byte b6 = 25;
        byte b7 = 4;
        byte b8 = 2;
        byte b9 = 14;
        l7l l7lVar = l7l.b;
        byte b10 = 6;
        byte b11 = 16;
        pk5 pk5Var = qk5.a;
        boolean z = false;
        Function1 function1 = this.c;
        switch (b) {
            case 0:
                vy1 vy1Var = (vy1) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                vy1Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? ((wce) rk5Var).h(vy1Var) : ((wce) rk5Var).j(vy1Var) ? (byte) 4 : (byte) 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    boolean zH = wceVar.h(function1);
                    int i = iIntValue & 14;
                    if (i == 4 || ((iIntValue & 8) != 0 && wceVar.j(vy1Var))) {
                        z = true;
                    }
                    boolean z2 = zH | z;
                    Object objO0 = wceVar.o0();
                    if (z2 || objO0 == pk5Var) {
                        objO0 = new pb(function1, vy1Var, b2);
                        wceVar.R0(objO0);
                    }
                    j62.c(vy1Var, (Function0) objO0, null, wceVar, i);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    jy9 jy9Var = jy9.r;
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    apy apyVar = new apy("Start AR POI Download");
                    boolean zH2 = wceVar2.h(function1);
                    Object objO1 = wceVar2.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new q0(function1, b11);
                        wceVar2.R0(objO1);
                    }
                    jy9Var.y(apyVar, null, (Function0) objO1, o7lVarE, null, false, false, null, null, 0, 0, wceVar2, 3120, 4080);
                } else {
                    wceVar2.w0();
                }
                break;
            case 2:
                function1.invoke(new z1o(((ssq) obj2).c));
                break;
            case 3:
                gqf gqfVar = (gqf) obj;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                gqfVar.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((wce) rk5Var3).h(gqfVar) ? (byte) 4 : (byte) 2;
                }
                wce wceVar3 = (wce) rk5Var3;
                if (wceVar3.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    riy riyVar = riy.Size300;
                    o7l o7lVarG = phw.g(phw.e(l7lVar, 1.0f), 248.0f);
                    int i2 = iIntValue3 & 14;
                    boolean zH3 = wceVar3.h(function1) | (i2 == 4);
                    Object objO2 = wceVar3.o0();
                    if (zH3 || objO2 == pk5Var) {
                        objO2 = new hae(function1, gqfVar, (byte) 0);
                        wceVar3.R0(objO2);
                    }
                    sao.p(gqfVar, riyVar, b.c(o7lVarG, false, null, null, (Function0) objO2, 15), 0, wceVar3, i2 | 48, 8);
                } else {
                    wceVar3.w0();
                }
                break;
            case 4:
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar4 = (wce) rk5Var4;
                if (wceVar4.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    x05 x05VarA = v05.a(al6.d, jy9.p, wceVar4, 48);
                    int iHashCode = Long.hashCode(wceVar4.T);
                    q2q q2qVarP = wceVar4.p();
                    o7l o7lVarF = e78.F(wceVar4, l7lVar);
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
                    vlf.u.J(new apy("Download Area List mock"), null, null, null, null, 0, 0, null, null, null, wceVar4, 0, 1022);
                    e78.d(wceVar4, phw.g(l7lVar, 8.0f));
                    jy9 jy9Var2 = jy9.r;
                    apy apyVar2 = new apy("Trigger Download Area List");
                    boolean zH4 = wceVar4.h(function1);
                    Object objO3 = wceVar4.o0();
                    if (zH4 || objO3 == pk5Var) {
                        objO3 = new fsf(function1, b3);
                        wceVar4.R0(objO3);
                    }
                    jy9Var2.y(apyVar2, null, (Function0) objO3, null, null, false, false, null, null, 0, 0, wceVar4, 48, 4088);
                    wceVar4.w(true);
                } else {
                    wceVar4.w0();
                }
                break;
            case 5:
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((exh) obj).getClass();
                wce wceVar5 = (wce) rk5Var5;
                if (wceVar5.t0(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    jy9 jy9Var3 = jy9.r;
                    apy apyVar3 = new apy("Reset welcome screen");
                    boolean zH5 = wceVar5.h(function1);
                    Object objO4 = wceVar5.o0();
                    if (zH5 || objO4 == pk5Var) {
                        objO4 = new fsf(function1, b10);
                        wceVar5.R0(objO4);
                    }
                    jy9Var3.E(apyVar3, null, (Function0) objO4, null, null, false, false, null, null, 0, 0, wceVar5, 48, 4088);
                } else {
                    wceVar5.w0();
                }
                break;
            case 6:
                gqf gqfVar2 = (gqf) obj;
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                gqfVar2.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= ((wce) rk5Var6).h(gqfVar2) ? (byte) 4 : (byte) 2;
                }
                wce wceVar6 = (wce) rk5Var6;
                if (wceVar6.t0(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    riy riyVar2 = riy.Size300;
                    o7l o7lVarG2 = phw.g(phw.e(l7lVar, 1.0f), 248.0f);
                    int i3 = iIntValue6 & 14;
                    boolean zH6 = wceVar6.h(function1) | (i3 == 4);
                    Object objO5 = wceVar6.o0();
                    if (zH6 || objO5 == pk5Var) {
                        objO5 = new hae(function1, gqfVar2, (byte) 3);
                        wceVar6.R0(objO5);
                    }
                    sao.p(gqfVar2, riyVar2, b.c(o7lVarG2, false, null, null, (Function0) objO5, 15), 0, wceVar6, i3 | 48, 8);
                } else {
                    wceVar6.w0();
                }
                break;
            case 7:
                gqf gqfVar3 = (gqf) obj;
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                gqfVar3.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= ((wce) rk5Var7).h(gqfVar3) ? (byte) 4 : (byte) 2;
                }
                wce wceVar7 = (wce) rk5Var7;
                if (wceVar7.t0(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    riy riyVar3 = riy.Size200;
                    o7l o7lVarG3 = phw.g(phw.e(l7lVar, 1.0f), 248.0f);
                    int i4 = iIntValue7 & 14;
                    boolean zH7 = wceVar7.h(function1) | (i4 == 4);
                    Object objO6 = wceVar7.o0();
                    if (zH7 || objO6 == pk5Var) {
                        objO6 = new hae(function1, gqfVar3, (byte) 6);
                        wceVar7.R0(objO6);
                    }
                    sao.p(gqfVar3, riyVar3, b.c(o7lVarG3, false, null, null, (Function0) objO6, 15), 2, wceVar7, i4 | 3120, 0);
                } else {
                    wceVar7.w0();
                }
                break;
            case 8:
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar8 = (wce) rk5Var8;
                if (wceVar8.t0(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    ia3 ia3Var = jy9.p;
                    zfx.b.getClass();
                    float f = y29.E;
                    j42 j42Var = new j42(f, true, new b31((byte) 25));
                    l7l l7lVar2 = l7l.b;
                    o7l o7lVarO = o41.O(phw.e(l7lVar2, 1.0f));
                    float f2 = y29.G;
                    o7l o7lVarI0 = ut3.I0(o7lVarO, f2, f, f2, f2);
                    x05 x05VarA2 = v05.a(j42Var, ia3Var, wceVar8, 48);
                    int iHashCode2 = Long.hashCode(wceVar8.T);
                    q2q q2qVarP2 = wceVar8.p();
                    o7l o7lVarF2 = e78.F(wceVar8, o7lVarI0);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar8.J0();
                    if (wceVar8.S) {
                        wceVar8.o(vuhVar2);
                    } else {
                        wceVar8.U0();
                    }
                    h7z.f(wceVar8, x05VarA2, ik5.g);
                    h7z.f(wceVar8, q2qVarP2, ik5.f);
                    h7z.b(wceVar8, Integer.valueOf(iHashCode2), ik5.j);
                    h7z.e(wceVar8, ik5.k);
                    h7z.f(wceVar8, o7lVarF2, ik5.d);
                    vlf.u.y(new bpy(R.string.mod_upsell_payment_options_title), ut3.J0(l7lVar2, 0.0f, 0.0f, 0.0f, f2, 7), null, null, riy.Size400, null, null, 0, 0, null, wceVar8, 24576, 0, 1004);
                    jy9 jy9Var4 = jy9.r;
                    bpy bpyVar = new bpy(R.string.mod_upsell_payment_options_choose_method);
                    boolean zH8 = wceVar8.h(function1);
                    Object objO7 = wceVar8.o0();
                    if (zH8 || objO7 == pk5Var) {
                        objO7 = new hxn(function1, (byte) 18);
                        wceVar8.R0(objO7);
                    }
                    jy9Var4.E(bpyVar, null, (Function0) objO7, phw.e(l7lVar2, 1.0f), null, false, false, null, null, 0, 0, wceVar8, 3120, 4080);
                    bpy bpyVar2 = new bpy(R.string.mod_upsell_payment_options_continue_play_store);
                    boolean zH9 = wceVar8.h(function1);
                    Object objO8 = wceVar8.o0();
                    if (zH9 || objO8 == pk5Var) {
                        objO8 = new hxn(function1, (byte) 19);
                        wceVar8.R0(objO8);
                    }
                    jy9Var4.y(bpyVar2, null, (Function0) objO8, phw.e(l7lVar2, 1.0f), null, false, false, null, null, 0, 0, wceVar8, 3120, 4080);
                    wceVar8.w(true);
                } else {
                    wceVar8.w0();
                }
                break;
            case 9:
                rk5 rk5Var9 = (rk5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((ek3) obj).getClass();
                wce wceVar9 = (wce) rk5Var9;
                if (wceVar9.t0(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    boolean zH10 = wceVar9.h(function1);
                    Object objO9 = wceVar9.o0();
                    if (zH10 || objO9 == pk5Var) {
                        objO9 = new vlx(function1, (byte) 20);
                        wceVar9.R0(objO9);
                    }
                    xvy.a(0, wceVar9, ut3.J0(l7l.b, y29.G, 60.0f, 0.0f, 0.0f, 12), (Function0) objO9);
                } else {
                    wceVar9.w0();
                }
                break;
            case 10:
                rk5 rk5Var10 = (rk5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar10 = (wce) rk5Var10;
                if (wceVar10.t0(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    jy9 jy9Var5 = jy9.r;
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    apy apyVar4 = new apy("Open SizedImage Demo");
                    boolean zH11 = wceVar10.h(function1);
                    Object objO10 = wceVar10.o0();
                    if (zH11 || objO10 == pk5Var) {
                        objO10 = new hv00(function1, b5);
                        wceVar10.R0(objO10);
                    }
                    jy9Var5.y(apyVar4, null, (Function0) objO10, o7lVarE2, null, false, false, null, null, 0, 0, wceVar10, 3120, 4080);
                    o7l o7lVarE3 = phw.e(l7lVar, 1.0f);
                    apy apyVar5 = new apy("Open Guide Page");
                    boolean zH12 = wceVar10.h(function1);
                    Object objO11 = wceVar10.o0();
                    if (zH12 || objO11 == pk5Var) {
                        objO11 = new hv00(function1, HttpConstants.CR);
                        wceVar10.R0(objO11);
                    }
                    jy9Var5.y(apyVar5, null, (Function0) objO11, o7lVarE3, null, false, false, null, null, 0, 0, wceVar10, 3120, 4080);
                    o7l o7lVarE4 = phw.e(l7lVar, 1.0f);
                    apy apyVar6 = new apy("Open Guides Landing");
                    boolean zH13 = wceVar10.h(function1);
                    Object objO12 = wceVar10.o0();
                    if (zH13 || objO12 == pk5Var) {
                        objO12 = new hv00(function1, b9);
                        wceVar10.R0(objO12);
                    }
                    jy9Var5.y(apyVar6, null, (Function0) objO12, o7lVarE4, null, false, false, null, null, 0, 0, wceVar10, 3120, 4080);
                    o7l o7lVarE5 = phw.e(l7lVar, 1.0f);
                    apy apyVar7 = new apy("Clear dismissed list highlights");
                    boolean zH14 = wceVar10.h(function1);
                    Object objO13 = wceVar10.o0();
                    if (zH14 || objO13 == pk5Var) {
                        objO13 = new hv00(function1, (byte) 15);
                        wceVar10.R0(objO13);
                    }
                    jy9Var5.y(apyVar7, null, (Function0) objO13, o7lVarE5, null, false, false, null, null, 0, 0, wceVar10, 3120, 4080);
                    o7l o7lVarE6 = phw.e(l7lVar, 1.0f);
                    apy apyVar8 = new apy("Open Outdoor Lens");
                    boolean zH15 = wceVar10.h(function1);
                    Object objO14 = wceVar10.o0();
                    if (zH15 || objO14 == pk5Var) {
                        objO14 = new hv00(function1, b8);
                        wceVar10.R0(objO14);
                    }
                    jy9Var5.y(apyVar8, null, (Function0) objO14, o7lVarE6, null, false, false, null, null, 0, 0, wceVar10, 3120, 4080);
                    o7l o7lVarE7 = phw.e(l7lVar, 1.0f);
                    apy apyVar9 = new apy("Trigger Upgrade Required");
                    boolean zH16 = wceVar10.h(function1);
                    Object objO15 = wceVar10.o0();
                    if (zH16 || objO15 == pk5Var) {
                        objO15 = new hv00(function1, b4);
                        wceVar10.R0(objO15);
                    }
                    jy9Var5.y(apyVar9, null, (Function0) objO15, o7lVarE7, null, false, false, null, null, 0, 0, wceVar10, 3120, 4080);
                    o7l o7lVarE8 = phw.e(l7lVar, 1.0f);
                    apy apyVar10 = new apy("Open Video Sandbox");
                    boolean zH17 = wceVar10.h(function1);
                    Object objO16 = wceVar10.o0();
                    if (zH17 || objO16 == pk5Var) {
                        objO16 = new hv00(function1, b7);
                        wceVar10.R0(objO16);
                    }
                    jy9Var5.y(apyVar10, null, (Function0) objO16, o7lVarE8, null, false, false, null, null, 0, 0, wceVar10, 3120, 4080);
                    o7l o7lVarE9 = phw.e(l7lVar, 1.0f);
                    apy apyVar11 = new apy("Open ComposeDialog Samples");
                    boolean zH18 = wceVar10.h(function1);
                    Object objO17 = wceVar10.o0();
                    if (zH18 || objO17 == pk5Var) {
                        objO17 = new hv00(function1, b3);
                        wceVar10.R0(objO17);
                    }
                    jy9Var5.y(apyVar11, null, (Function0) objO17, o7lVarE9, null, false, false, null, null, 0, 0, wceVar10, 3120, 4080);
                    o7l o7lVarE10 = phw.e(l7lVar, 1.0f);
                    apy apyVar12 = new apy("Open Inspirational Content Template");
                    boolean zH19 = wceVar10.h(function1);
                    Object objO18 = wceVar10.o0();
                    if (zH19 || objO18 == pk5Var) {
                        objO18 = new hv00(function1, b10);
                        wceVar10.R0(objO18);
                    }
                    jy9Var5.y(apyVar12, null, (Function0) objO18, o7lVarE10, null, false, false, null, null, 0, 0, wceVar10, 3120, 4080);
                    o7l o7lVarE11 = phw.e(l7lVar, 1.0f);
                    apy apyVar13 = new apy("Open Rei Account Startup");
                    boolean zH20 = wceVar10.h(function1);
                    Object objO19 = wceVar10.o0();
                    if (zH20 || objO19 == pk5Var) {
                        objO19 = new hv00(function1, (byte) 7);
                        wceVar10.R0(objO19);
                    }
                    jy9Var5.y(apyVar13, null, (Function0) objO19, o7lVarE11, null, false, false, null, null, 0, 0, wceVar10, 3120, 4080);
                    o7l o7lVarE12 = phw.e(l7lVar, 1.0f);
                    apy apyVar14 = new apy("Open Rei Connect Form");
                    boolean zH21 = wceVar10.h(function1);
                    Object objO20 = wceVar10.o0();
                    if (zH21 || objO20 == pk5Var) {
                        objO20 = new hv00(function1, (byte) 9);
                        wceVar10.R0(objO20);
                    }
                    jy9Var5.y(apyVar14, null, (Function0) objO20, o7lVarE12, null, false, false, null, null, 0, 0, wceVar10, 3120, 4080);
                    o7l o7lVarE13 = phw.e(l7lVar, 1.0f);
                    apy apyVar15 = new apy("Open Rei Membership Status");
                    boolean zH22 = wceVar10.h(function1);
                    Object objO21 = wceVar10.o0();
                    if (zH22 || objO21 == pk5Var) {
                        objO21 = new hv00(function1, (byte) 10);
                        wceVar10.R0(objO21);
                    }
                    jy9Var5.y(apyVar15, null, (Function0) objO21, o7lVarE13, null, false, false, null, null, 0, 0, wceVar10, 3120, 4080);
                    o7l o7lVarE14 = phw.e(l7lVar, 1.0f);
                    apy apyVar16 = new apy("Open Trip Assistant");
                    boolean zH23 = wceVar10.h(function1);
                    Object objO22 = wceVar10.o0();
                    if (zH23 || objO22 == pk5Var) {
                        objO22 = new hv00(function1, (byte) 11);
                        wceVar10.R0(objO22);
                    }
                    jy9Var5.y(apyVar16, null, (Function0) objO22, o7lVarE14, null, false, false, null, null, 0, 0, wceVar10, 3120, 4080);
                    o7l o7lVarE15 = phw.e(l7lVar, 1.0f);
                    apy apyVar17 = new apy("Reset Trip Assistant beta disclaimer");
                    boolean zH24 = wceVar10.h(function1);
                    Object objO23 = wceVar10.o0();
                    if (zH24 || objO23 == pk5Var) {
                        objO23 = new hv00(function1, b2);
                        wceVar10.R0(objO23);
                    }
                    jy9Var5.y(apyVar17, null, (Function0) objO23, o7lVarE15, null, false, false, null, null, 0, 0, wceVar10, 3120, 4080);
                } else {
                    wceVar10.w0();
                }
                break;
            default:
                rk5 rk5Var11 = (rk5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((y05) obj).getClass();
                wce wceVar11 = (wce) rk5Var11;
                if (wceVar11.t0(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    syi.l(new apy("Braze"), null, true, false, szr.K(1085325915, wceVar11, new s5p(function1, (byte) 24)), wceVar11, 24960, 10);
                    syi.l(new apy("Survey Platform"), null, true, false, szr.K(912852612, wceVar11, new s5p(function1, b6)), wceVar11, 24960, 10);
                } else {
                    wceVar11.w0();
                }
                break;
        }
        return Unit.a;
    }
}
