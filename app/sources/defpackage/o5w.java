package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class o5w implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ o5w(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object lo00Var;
        final v820 v820Var;
        Object sxsVar;
        uwl uwlVar;
        byte b = this.b;
        byte b2 = 14;
        o7l o7lVarZ = l7l.b;
        pk5 pk5Var = qk5.a;
        final byte b3 = 1;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        Object obj7 = this.c;
        switch (b) {
            case 0:
                String str = (String) obj7;
                String str2 = (String) obj4;
                Integer num = (Integer) obj3;
                s39 s39VarV = (((Boolean) obj).booleanValue() ? new s39(str.concat("_Succeeded")) : new s39(str.concat("_Failed"))).V(RtspHeaders.Values.URL, (String) obj6).T(((Integer) obj2).intValue(), "attempts").V("shareId", (String) obj5);
                if (str2 != null) {
                    s39VarV = s39VarV.V("source", str2);
                }
                if (num != null) {
                    s39VarV = s39VarV.T(num.intValue(), "httpCode");
                }
                uq50.e0(s39VarV);
                return Unit.a;
            case 1:
                qbx qbxVar = (qbx) obj7;
                Function0 function0 = (Function0) obj6;
                uhl uhlVar = (uhl) obj5;
                fqw fqwVar = (fqw) obj4;
                ek3 ek3Var = (ek3) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ek3Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((wce) rk5Var).h(ek3Var) ? 4 : 2;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                    boolean zBooleanValue = ((Boolean) uhlVar.getValue()).booleanValue();
                    boolean zH = wceVar.h(uhlVar);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == pk5Var) {
                        objO0 = new kbx(uhlVar, (byte) 0);
                        wceVar.R0(objO0);
                    }
                    Function1 function1 = (Function1) objO0;
                    boolean zH2 = wceVar.h(qbxVar);
                    Object objO1 = wceVar.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = new lbx(qbxVar, (byte) 0);
                        wceVar.R0(objO1);
                    }
                    Function0 function2 = (Function0) objO1;
                    Object objO2 = wceVar.o0();
                    if (objO2 == pk5Var) {
                        objO2 = new rc1(fqwVar, (byte) 6);
                        wceVar.R0(objO2);
                    }
                    f6j.o(qbxVar, zBooleanValue, function0, function1, function2, (Function1) objO2, ek3Var.a(o7lVarZ, jy9.c), wceVar, 196608);
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            case 2:
                Set set = (Set) obj7;
                Function1 function3 = (Function1) obj6;
                final ci9 ci9Var = (ci9) obj5;
                gh5 gh5Var = cd2.n;
                gh5 gh5Var2 = (gh5) obj4;
                ik3 ik3Var = (ik3) obj;
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((wce) rk5Var2).h(ik3Var) ? 4 : 2;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    float fH = b96.h(ik3Var.b);
                    final boolean z = wceVar2.n(lm5.n) == huh.Rtl;
                    Float fValueOf = Float.valueOf(0.0f);
                    di9 di9Var = di9.Default;
                    final LinkedHashMap linkedHashMapF = sjk.f(new Pair(fValueOf, di9Var));
                    bi9 bi9Var = bi9.StartToEnd;
                    if (set.contains(bi9Var)) {
                        linkedHashMapF.put(Float.valueOf(fH), di9.DismissedToEnd);
                    }
                    bi9 bi9Var2 = bi9.EndToStart;
                    if (set.contains(bi9Var2)) {
                        linkedHashMapF.put(Float.valueOf(-fH), di9.DismissedToStart);
                    }
                    boolean zH3 = wceVar2.h(function3);
                    Object objO3 = wceVar2.o0();
                    if (zH3 || objO3 == pk5Var) {
                        objO3 = new s5p(function3, HttpConstants.CR);
                        wceVar2.R0(objO3);
                    }
                    final Function2 function4 = (Function2) objO3;
                    float f = set.contains(bi9Var2) ? 10.0f : 20.0f;
                    float f2 = set.contains(bi9Var) ? 10.0f : 20.0f;
                    final lbo lboVar = lbo.Horizontal;
                    final boolean z2 = ((nqw) ci9Var.c).getValue() == di9Var;
                    final g8t g8tVar = new g8t(fH, f, f2);
                    qzw qzwVar = fxx.a;
                    o7l o7lVarP = e78.p(o7lVarZ, new y3e() { // from class: jxx
                        @Override // defpackage.y3e
                        public final Object invoke(Object obj8, Object obj9, Object obj10) {
                            ((Integer) obj10).getClass();
                            wce wceVar3 = (wce) ((rk5) obj9);
                            wceVar3.F0(43594985);
                            LinkedHashMap linkedHashMap = linkedHashMapF;
                            if (linkedHashMap.isEmpty()) {
                                k530.l("You must have at least one anchor.");
                                return null;
                            }
                            if (CollectionsKt.P(linkedHashMap.values()).size() != linkedHashMap.size()) {
                                k530.l("You cannot have two anchors mapped to the same state.");
                                return null;
                            }
                            j39 j39Var = (j39) wceVar3.n(lm5.h);
                            sxx sxxVar = ci9Var;
                            if (((Map) ((nqw) sxxVar.i).getValue()).isEmpty()) {
                                Float fK = oo3.K(((nqw) sxxVar.c).getValue(), linkedHashMap);
                                if (fK == null) {
                                    k530.l("The initial value must have an associated anchor.");
                                    return null;
                                }
                                sxxVar.e.h(fK.floatValue());
                                sxxVar.g.h(fK.floatValue());
                            }
                            boolean zH4 = wceVar3.h(sxxVar) | wceVar3.j(linkedHashMap);
                            g8t g8tVar2 = g8tVar;
                            boolean zH5 = zH4 | wceVar3.h(g8tVar2);
                            Function2 function5 = function4;
                            boolean zH6 = zH5 | wceVar3.h(function5) | wceVar3.h(j39Var) | wceVar3.e(125.0f);
                            Object objO4 = wceVar3.o0();
                            pk5 pk5Var2 = qk5.a;
                            if (zH6 || objO4 == pk5Var2) {
                                objO4 = new kn6(sxxVar, linkedHashMap, g8tVar2, j39Var, function5, null, (byte) 4);
                                wceVar3.R0(objO4);
                            }
                            isg.m(linkedHashMap, sxxVar, (Function2) objO4, wceVar3);
                            boolean zBooleanValue2 = ((Boolean) ((nqw) sxxVar.d).getValue()).booleanValue();
                            im8 im8Var = sxxVar.p;
                            boolean zH7 = wceVar3.h(sxxVar);
                            Object objO5 = wceVar3.o0();
                            if (zH7 || objO5 == pk5Var2) {
                                objO5 = new kxx(sxxVar, null);
                                wceVar3.R0(objO5);
                            }
                            o7l o7lVarA = or9.a(l7l.b, im8Var, lboVar, z2, null, zBooleanValue2, null, (y3e) objO5, z, 32);
                            wceVar3.C();
                            return o7lVarA;
                        }
                    });
                    mok mokVarC = rj3.c(jy9.c, false);
                    int iQ0 = al6.q0(wceVar2);
                    q2q q2qVarP = wceVar2.p();
                    o7l o7lVarF = e78.F(wceVar2, o7lVarP);
                    jk5.j0.getClass();
                    vuh vuhVar = ik5.b;
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    wa1 wa1Var = ik5.g;
                    h7z.f(wceVar2, mokVarC, wa1Var);
                    wa1 wa1Var2 = ik5.f;
                    h7z.f(wceVar2, q2qVarP, wa1Var2);
                    wa1 wa1Var3 = ik5.j;
                    if (wceVar2.S || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ0))) {
                        u.z(iQ0, wceVar2, iQ0, wa1Var3);
                    }
                    wa1 wa1Var4 = ik5.d;
                    h7z.f(wceVar2, o7lVarF, wa1Var4);
                    o7l o7lVarB = fk3.a.b(o7lVarZ);
                    h42 h42Var = al6.b;
                    ja3 ja3Var = jy9.l;
                    idu iduVarA = hdu.a(h42Var, ja3Var, wceVar2, 0);
                    int iQ1 = al6.q0(wceVar2);
                    q2q q2qVarP2 = wceVar2.p();
                    o7l o7lVarF2 = e78.F(wceVar2, o7lVarB);
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, iduVarA, wa1Var);
                    h7z.f(wceVar2, q2qVarP2, wa1Var2);
                    if (wceVar2.S || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ1))) {
                        u.z(iQ1, wceVar2, iQ1, wa1Var3);
                    }
                    h7z.f(wceVar2, o7lVarF2, wa1Var4);
                    kdu kduVar = kdu.a;
                    gh5Var.invoke(kduVar, wceVar2, 6);
                    wceVar2.w(true);
                    boolean zH4 = wceVar2.h(ci9Var);
                    Object objO4 = wceVar2.o0();
                    if (zH4 || objO4 == pk5Var) {
                        objO4 = new lqw(ci9Var, (byte) 8);
                        wceVar2.R0(objO4);
                    }
                    o7l o7lVarO0 = ln1.o0(o7lVarZ, (Function1) objO4);
                    idu iduVarA2 = hdu.a(h42Var, ja3Var, wceVar2, 0);
                    int iQ2 = al6.q0(wceVar2);
                    q2q q2qVarP3 = wceVar2.p();
                    o7l o7lVarF3 = e78.F(wceVar2, o7lVarO0);
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, iduVarA2, wa1Var);
                    h7z.f(wceVar2, q2qVarP3, wa1Var2);
                    if (wceVar2.S || !Intrinsics.f(wceVar2.o0(), Integer.valueOf(iQ2))) {
                        u.z(iQ2, wceVar2, iQ2, wa1Var3);
                    }
                    h7z.f(wceVar2, o7lVarF3, wa1Var4);
                    gh5Var2.invoke(kduVar, wceVar2, 6);
                    wceVar2.w(true);
                    wceVar2.w(true);
                } else {
                    wceVar2.w0();
                }
                return Unit.a;
            case 3:
                wrw wrwVar = (wrw) obj7;
                x5i x5iVar = (x5i) obj6;
                vly vlyVar = (vly) obj5;
                e2o e2oVar = (e2o) obj4;
                o7l o7lVar = (o7l) obj;
                ((Integer) obj3).getClass();
                wce wceVar3 = (wce) ((rk5) obj2);
                wceVar3.F0(-84507373);
                boolean zBooleanValue2 = ((Boolean) wceVar3.n(lm5.x)).booleanValue();
                boolean zI = wceVar3.i(zBooleanValue2);
                Object objO5 = wceVar3.o0();
                if (zI || objO5 == pk5Var) {
                    objO5 = new m47(zBooleanValue2);
                    wceVar3.R0(objO5);
                }
                m47 m47Var = (m47) objO5;
                b3 = wrwVar.a == 16 ? (byte) 0 : (byte) 1;
                if (((i2i) ((e430) wceVar3.n(lm5.u))).c() && x5iVar.c() && tny.c(vlyVar.b) && b3 != 0) {
                    wceVar3.F0(-707487962);
                    vf1 vf1Var = vlyVar.a;
                    tny tnyVar = new tny(vlyVar.b);
                    boolean zJ = wceVar3.j(m47Var);
                    Object objO6 = wceVar3.o0();
                    if (zJ || objO6 == pk5Var) {
                        objO6 = new ra0(m47Var, (Continuation) null, b2);
                        wceVar3.R0(objO6);
                    }
                    isg.m(vf1Var, tnyVar, (Function2) objO6, wceVar3);
                    boolean zJ2 = wceVar3.j(m47Var) | wceVar3.j(e2oVar) | wceVar3.h(vlyVar) | wceVar3.j(x5iVar) | wceVar3.h(wrwVar);
                    Object objO7 = wceVar3.o0();
                    if (zJ2 || objO7 == pk5Var) {
                        gk gkVar = new gk(m47Var, e2oVar, vlyVar, x5iVar, wrwVar, (byte) 18);
                        wceVar3.R0(gkVar);
                        objO7 = gkVar;
                    }
                    o7lVarZ = yg8.z(o7lVar, (Function1) objO7);
                    wceVar3.w(false);
                } else {
                    wceVar3.F0(-705473241);
                    wceVar3.w(false);
                }
                wceVar3.w(false);
                return o7lVarZ;
            case 4:
                jrq jrqVar = (jrq) obj7;
                goz gozVar = (goz) obj6;
                j200 j200Var = (j200) obj5;
                k200 k200Var = (k200) obj4;
                ek3 ek3Var2 = (ek3) obj;
                rk5 rk5Var3 = (rk5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ek3Var2.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= ((wce) rk5Var3).h(ek3Var2) ? 4 : 2;
                }
                wce wceVar4 = (wce) rk5Var3;
                if (wceVar4.t0(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    t2j.y(jrqVar, gozVar, j200Var, k200Var, ek3Var2.a(o7lVarZ, jy9.i), wceVar4, 4096);
                } else {
                    wceVar4.w0();
                }
                return Unit.a;
            case 5:
                h0p h0pVar = (h0p) obj7;
                w820 w820Var = (w820) obj6;
                Function1 function5 = (Function1) obj5;
                w5x w5xVar = (w5x) obj4;
                rk5 rk5Var4 = (rk5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((s6w) obj).getClass();
                wce wceVar5 = (wce) rk5Var4;
                if (wceVar5.t0(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    nat.a(h0pVar, w820Var, c5q.x(w820Var, false, wceVar5, 48), function5, yg8.n(phw.d(o7lVarZ, 1.0f), ((vz4) w5xVar.getValue()).a, bb20.k), wceVar5, 0);
                } else {
                    wceVar5.w0();
                }
                return Unit.a;
            case 6:
                hb hbVar = (hb) obj7;
                Function1 function6 = (Function1) obj6;
                e1i e1iVar = (e1i) obj5;
                w5x w5xVar2 = (w5x) obj4;
                ik3 ik3Var2 = (ik3) obj;
                rk5 rk5Var5 = (rk5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ik3Var2.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= ((wce) rk5Var5).h(ik3Var2) ? 4 : 2;
                }
                wce wceVar6 = (wce) rk5Var5;
                if (wceVar6.t0(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    ia3 ia3Var = jy9.p;
                    o7l o7lVarI = phw.i(o7lVarZ, 0.0f, ik3Var2.b() * 0.8f, 1);
                    x05 x05VarA = v05.a(al6.d, ia3Var, wceVar6, 48);
                    int iHashCode = Long.hashCode(wceVar6.T);
                    q2q q2qVarP4 = wceVar6.p();
                    o7l o7lVarF4 = e78.F(wceVar6, o7lVarI);
                    jk5.j0.getClass();
                    vuh vuhVar2 = ik5.b;
                    wceVar6.J0();
                    if (wceVar6.S) {
                        wceVar6.o(vuhVar2);
                    } else {
                        wceVar6.U0();
                    }
                    h7z.f(wceVar6, x05VarA, ik5.g);
                    h7z.f(wceVar6, q2qVarP4, ik5.f);
                    h7z.b(wceVar6, Integer.valueOf(iHashCode), ik5.j);
                    h7z.e(wceVar6, ik5.k);
                    h7z.f(wceVar6, o7lVarF4, ik5.d);
                    mcj.b(hbVar.c, 3, riy.Size200, a930.k(ut3.G0(o7lVarZ, 24.0f, 8.0f), ((Number) w5xVar2.getValue()).floatValue()), wceVar6, 384, 0);
                    tfg tfgVar = hbVar.a;
                    cso csoVarN = ut3.N(0.0f, 0.0f, 0.0f, 24.0f, 7);
                    boolean zJ3 = wceVar6.j(hbVar);
                    Object objO8 = wceVar6.o0();
                    if (zJ3 || objO8 == pk5Var) {
                        objO8 = new tc00(hbVar, (byte) 25);
                        wceVar6.R0(objO8);
                    }
                    mcj.a(tfgVar, function6, e1iVar, csoVarN, (Function1) objO8, wceVar6, 3072, 0);
                    wceVar6.w(true);
                } else {
                    wceVar6.w0();
                }
                return Unit.a;
            case 7:
                final w5x w5xVar3 = (w5x) obj7;
                final v820 v820Var2 = (v820) obj6;
                ypr yprVar = (ypr) obj5;
                uhl uhlVar2 = (uhl) obj4;
                ik3 ik3Var3 = (ik3) obj;
                rk5 rk5Var6 = (rk5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ik3Var3.getClass();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= ((wce) rk5Var6).h(ik3Var3) ? 4 : 2;
                }
                wce wceVar7 = (wce) rk5Var6;
                if (wceVar7.t0(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    owt owtVarD = pwt.d(32.0f, 32.0f, 0.0f, 0.0f, 12);
                    mx8 mx8Var = zfx.a;
                    w19 w19Var = w19.d;
                    gh5 gh5VarK = szr.K(1588791020, wceVar7, new lb((Object) yprVar, (Object) v820Var2, (Object) ik3Var3, (Object) w5xVar3, (Object) uhlVar2, (byte) 24));
                    final byte b4 = false ? (byte) 1 : (byte) 0;
                    tb20.b(null, owtVarD, 0.0f, w19Var, null, true, null, gh5VarK, szr.K(-1699253587, wceVar7, new y3e() { // from class: e820
                        @Override // defpackage.y3e
                        public final Object invoke(Object obj8, Object obj9, Object obj10) {
                            wce wceVar8;
                            byte b5 = b4;
                            pk5 pk5Var2 = qk5.a;
                            w5x w5xVar4 = w5xVar3;
                            switch (b5) {
                                case 0:
                                    th3 th3Var = (th3) obj8;
                                    rk5 rk5Var7 = (rk5) obj9;
                                    int iIntValue7 = ((Integer) obj10).intValue();
                                    th3Var.getClass();
                                    if ((iIntValue7 & 6) == 0) {
                                        iIntValue7 |= ((wce) rk5Var7).h(th3Var) ? 4 : 2;
                                    }
                                    wce wceVar9 = (wce) rk5Var7;
                                    if (wceVar9.t0(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                                        w820 w820Var2 = (w820) w5xVar4.getValue();
                                        v820 v820Var3 = v820Var2;
                                        boolean zJ4 = wceVar9.j(v820Var3);
                                        Object objO9 = wceVar9.o0();
                                        if (zJ4 || objO9 == pk5Var2) {
                                            objO9 = new nu00(1, v820Var3, v820.class, "navigateToRecordingDetails", "navigateToRecordingDetails(J)V", 0, (byte) 29);
                                            wceVar9.R0(objO9);
                                        }
                                        dfh dfhVar = (dfh) objO9;
                                        int i = iIntValue7 & 14;
                                        boolean z3 = i == 4;
                                        Object objO10 = wceVar9.o0();
                                        if (z3 || objO10 == pk5Var2) {
                                            objO10 = new js10(0, th3Var, th3.class, "hide", "hide()V", 0, HttpConstants.CR);
                                            wceVar9.R0(objO10);
                                        }
                                        dfh dfhVar2 = (dfh) objO10;
                                        boolean z4 = i == 4;
                                        Object objO11 = wceVar9.o0();
                                        if (z4 || objO11 == pk5Var2) {
                                            wceVar8 = wceVar9;
                                            js10 js10Var = new js10(0, th3Var, th3.class, "hide", "hide()V", 0, (byte) 14);
                                            wceVar8.R0(js10Var);
                                            objO11 = js10Var;
                                        } else {
                                            wceVar8 = wceVar9;
                                        }
                                        mcj.c(w820Var2, (Function1) dfhVar, (Function0) ((dfh) objO11), (Function0) dfhVar2, wceVar8, 0);
                                    } else {
                                        wceVar9.w0();
                                    }
                                    break;
                                default:
                                    how howVar = (how) obj8;
                                    rk5 rk5Var8 = (rk5) obj9;
                                    int iIntValue8 = ((Integer) obj10).intValue();
                                    howVar.getClass();
                                    if ((iIntValue8 & 6) == 0) {
                                        iIntValue8 |= (iIntValue8 & 8) == 0 ? ((wce) rk5Var8).h(howVar) : ((wce) rk5Var8).j(howVar) ? 4 : 2;
                                    }
                                    wce wceVar10 = (wce) rk5Var8;
                                    if (wceVar10.t0(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                                        apy apyVarF = dpy.f(((now) howVar).a);
                                        xow xowVar = ((w820) w5xVar4.getValue()).j;
                                        i1r i1rVar = ((w820) w5xVar4.getValue()).k;
                                        o7l o7lVarF0 = ut3.F0(l7l.b, 16.0f);
                                        v820 v820Var4 = v820Var2;
                                        boolean zJ5 = wceVar10.j(v820Var4);
                                        Object objO12 = wceVar10.o0();
                                        if (zJ5 || objO12 == pk5Var2) {
                                            js10 js10Var2 = new js10(0, v820Var4, v820.class, "refresh", "refresh()V", 0, (byte) 15);
                                            wceVar10.R0(js10Var2);
                                            objO12 = js10Var2;
                                        }
                                        dfh dfhVar3 = (dfh) objO12;
                                        boolean zJ6 = wceVar10.j(v820Var4);
                                        Object objO13 = wceVar10.o0();
                                        if (zJ6 || objO13 == pk5Var2) {
                                            f820 f820Var = new f820(1, v820Var4, v820.class, "onOfflineToastShown", "onOfflineToastShown(Z)V", 0, (byte) 0);
                                            wceVar10.R0(f820Var);
                                            objO13 = f820Var;
                                        }
                                        t2j.x(apyVarF, xowVar, i1rVar, (Function0) dfhVar3, o7lVarF0, (Function1) ((dfh) objO13), wceVar10, 24576);
                                    } else {
                                        wceVar10.w0();
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    }), wceVar7, 113442816, 85);
                    Object objO9 = wceVar7.o0();
                    if (objO9 == pk5Var) {
                        objO9 = new pow();
                        wceVar7.R0(objO9);
                    }
                    pow powVar = (pow) objO9;
                    Context context = (Context) wceVar7.n(AndroidCompositionLocals_androidKt.b);
                    xow xowVar = ((w820) w5xVar3.getValue()).j;
                    boolean zH5 = wceVar7.h(w5xVar3) | wceVar7.j(context) | wceVar7.j(v820Var2);
                    Object objO10 = wceVar7.o0();
                    if (zH5 || objO10 == pk5Var) {
                        v820Var = v820Var2;
                        lo00Var = new lo00((Object) context, (Object) powVar, (Object) v820Var, (Object) w5xVar3, (Continuation) null, (byte) 8);
                        wceVar7.R0(lo00Var);
                    } else {
                        lo00Var = objO10;
                        v820Var = v820Var2;
                    }
                    isg.m(powVar, xowVar, (Function2) lo00Var, wceVar7);
                    ln1.e(powVar, ik3Var3.a(o7lVarZ, jy9.j), szr.K(-2061089765, wceVar7, new y3e() { // from class: e820
                        @Override // defpackage.y3e
                        public final Object invoke(Object obj8, Object obj9, Object obj10) {
                            wce wceVar8;
                            byte b5 = b3;
                            pk5 pk5Var2 = qk5.a;
                            w5x w5xVar4 = w5xVar3;
                            switch (b5) {
                                case 0:
                                    th3 th3Var = (th3) obj8;
                                    rk5 rk5Var7 = (rk5) obj9;
                                    int iIntValue7 = ((Integer) obj10).intValue();
                                    th3Var.getClass();
                                    if ((iIntValue7 & 6) == 0) {
                                        iIntValue7 |= ((wce) rk5Var7).h(th3Var) ? 4 : 2;
                                    }
                                    wce wceVar9 = (wce) rk5Var7;
                                    if (wceVar9.t0(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                                        w820 w820Var2 = (w820) w5xVar4.getValue();
                                        v820 v820Var3 = v820Var;
                                        boolean zJ4 = wceVar9.j(v820Var3);
                                        Object objO11 = wceVar9.o0();
                                        if (zJ4 || objO11 == pk5Var2) {
                                            objO11 = new nu00(1, v820Var3, v820.class, "navigateToRecordingDetails", "navigateToRecordingDetails(J)V", 0, (byte) 29);
                                            wceVar9.R0(objO11);
                                        }
                                        dfh dfhVar = (dfh) objO11;
                                        int i = iIntValue7 & 14;
                                        boolean z3 = i == 4;
                                        Object objO12 = wceVar9.o0();
                                        if (z3 || objO12 == pk5Var2) {
                                            objO12 = new js10(0, th3Var, th3.class, "hide", "hide()V", 0, HttpConstants.CR);
                                            wceVar9.R0(objO12);
                                        }
                                        dfh dfhVar2 = (dfh) objO12;
                                        boolean z4 = i == 4;
                                        Object objO13 = wceVar9.o0();
                                        if (z4 || objO13 == pk5Var2) {
                                            wceVar8 = wceVar9;
                                            js10 js10Var = new js10(0, th3Var, th3.class, "hide", "hide()V", 0, (byte) 14);
                                            wceVar8.R0(js10Var);
                                            objO13 = js10Var;
                                        } else {
                                            wceVar8 = wceVar9;
                                        }
                                        mcj.c(w820Var2, (Function1) dfhVar, (Function0) ((dfh) objO13), (Function0) dfhVar2, wceVar8, 0);
                                    } else {
                                        wceVar9.w0();
                                    }
                                    break;
                                default:
                                    how howVar = (how) obj8;
                                    rk5 rk5Var8 = (rk5) obj9;
                                    int iIntValue8 = ((Integer) obj10).intValue();
                                    howVar.getClass();
                                    if ((iIntValue8 & 6) == 0) {
                                        iIntValue8 |= (iIntValue8 & 8) == 0 ? ((wce) rk5Var8).h(howVar) : ((wce) rk5Var8).j(howVar) ? 4 : 2;
                                    }
                                    wce wceVar10 = (wce) rk5Var8;
                                    if (wceVar10.t0(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                                        apy apyVarF = dpy.f(((now) howVar).a);
                                        xow xowVar2 = ((w820) w5xVar4.getValue()).j;
                                        i1r i1rVar = ((w820) w5xVar4.getValue()).k;
                                        o7l o7lVarF0 = ut3.F0(l7l.b, 16.0f);
                                        v820 v820Var4 = v820Var;
                                        boolean zJ5 = wceVar10.j(v820Var4);
                                        Object objO14 = wceVar10.o0();
                                        if (zJ5 || objO14 == pk5Var2) {
                                            js10 js10Var2 = new js10(0, v820Var4, v820.class, "refresh", "refresh()V", 0, (byte) 15);
                                            wceVar10.R0(js10Var2);
                                            objO14 = js10Var2;
                                        }
                                        dfh dfhVar3 = (dfh) objO14;
                                        boolean zJ6 = wceVar10.j(v820Var4);
                                        Object objO15 = wceVar10.o0();
                                        if (zJ6 || objO15 == pk5Var2) {
                                            f820 f820Var = new f820(1, v820Var4, v820.class, "onOfflineToastShown", "onOfflineToastShown(Z)V", 0, (byte) 0);
                                            wceVar10.R0(f820Var);
                                            objO15 = f820Var;
                                        }
                                        t2j.x(apyVarF, xowVar2, i1rVar, (Function0) dfhVar3, o7lVarF0, (Function1) ((dfh) objO15), wceVar10, 24576);
                                    } else {
                                        wceVar10.w0();
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    }), wceVar7, 390, 0);
                } else {
                    wceVar7.w0();
                }
                return Unit.a;
            case 8:
                je30 je30Var = (je30) obj7;
                Function1 function7 = (Function1) obj6;
                uwl uwlVar2 = (uwl) obj5;
                Function0 function8 = (Function0) obj4;
                yc30 yc30Var = (yc30) obj;
                rk5 rk5Var7 = (rk5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                yc30Var.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= ((wce) rk5Var7).h(yc30Var) ? 4 : 2;
                }
                wce wceVar8 = (wce) rk5Var7;
                if (wceVar8.t0(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    tfg tfgVar2 = je30Var.b;
                    cpy cpyVar = je30Var.a;
                    int i = iIntValue7 & 14;
                    boolean zH6 = wceVar8.h(function7) | wceVar8.h(je30Var) | wceVar8.j(uwlVar2) | (i == 4);
                    Object objO11 = wceVar8.o0();
                    if (zH6 || objO11 == pk5Var) {
                        uwlVar = uwlVar2;
                        sxsVar = new sxs(function7, je30Var, uwlVar, yc30Var, (byte) 14);
                        wceVar8.R0(sxsVar);
                    } else {
                        sxsVar = objO11;
                        uwlVar = uwlVar2;
                    }
                    Function0 function9 = (Function0) sxsVar;
                    int i2 = (wceVar8.j(uwlVar) ? 1 : 0) | (i != 4 ? (byte) 0 : (byte) 1);
                    Object objO12 = wceVar8.o0();
                    if (i2 != 0 || objO12 == pk5Var) {
                        objO12 = new gmu(uwlVar, yc30Var, HttpConstants.CR);
                        wceVar8.R0(objO12);
                    }
                    f6j.p(tfgVar2, cpyVar, function7, function9, (Function1) objO12, function8, wceVar8, 0);
                } else {
                    wceVar8.w0();
                }
                return Unit.a;
            default:
                je30 je30Var2 = (je30) obj7;
                mxt mxtVar = (mxt) obj6;
                uwl uwlVar3 = (uwl) obj5;
                Function0 function10 = (Function0) obj4;
                xc30 xc30Var = (xc30) obj;
                rk5 rk5Var8 = (rk5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                xc30Var.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= (iIntValue8 & 8) == 0 ? ((wce) rk5Var8).h(xc30Var) : ((wce) rk5Var8).j(xc30Var) ? 4 : 2;
                }
                wce wceVar9 = (wce) rk5Var8;
                if (wceVar9.t0(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    tfg tfgVar3 = je30Var2.b;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj8 : tfgVar3.b) {
                        if (((de30) obj8).a()) {
                            arrayList.add(obj8);
                        }
                    }
                    tfg tfgVarC0 = isg.c0(arrayList);
                    int i3 = iIntValue8 & 14;
                    boolean zH7 = wceVar9.h(tfgVarC0) | (i3 == 4 || ((iIntValue8 & 8) != 0 && wceVar9.j(xc30Var)));
                    Object objO13 = wceVar9.o0();
                    Object obj9 = objO13;
                    if (zH7 || objO13 == pk5Var) {
                        z320 z320Var = new z320(tfgVarC0, xc30Var, (byte) 15);
                        wceVar9.R0(z320Var);
                        obj9 = z320Var;
                    }
                    Function1 function11 = (Function1) obj9;
                    wceVar9.G0(-83599083);
                    ol20 ol20VarA = r7j.a(wceVar9);
                    if (ol20VarA == null) {
                        k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                        return null;
                    }
                    juf jufVarA = z0v.A(ol20VarA, wceVar9);
                    fgl fglVarF = ol20VarA instanceof ijf ? cvt.F(((ijf) ol20VarA).getDefaultViewModelCreationExtras(), function11) : cvt.F(fw6.b, function11);
                    wceVar9.G0(1729797275);
                    bl20 bl20VarK0 = x9j.k0(hd30.class, ol20VarA, null, jufVarA, fglVarF, wceVar9);
                    wceVar9.w(false);
                    wceVar9.w(false);
                    hd30 hd30Var = (hd30) bl20VarK0;
                    uhl uhlVarU = hvo.u(hd30Var.f, wceVar9, 0);
                    c8j.q(hd30Var, mxtVar, wceVar9, 72);
                    cpy cpyVar2 = je30Var2.a;
                    k3w k3wVar = (k3w) uhlVarU.getValue();
                    boolean zJ4 = wceVar9.j(hd30Var);
                    Object objO14 = wceVar9.o0();
                    if (zJ4 || objO14 == pk5Var) {
                        objO14 = new f820(1, hd30Var, hd30.class, "onEvent", "onEvent(Lcom/qazaqtour/infra/file/sharing/ui/model/ShareScreenEvent;)V", 0, (byte) 8);
                        wceVar9.R0(objO14);
                    }
                    Function1 function12 = (Function1) ((dfh) objO14);
                    boolean zJ5 = wceVar9.j(uwlVar3);
                    if (i3 != 4 && ((iIntValue8 & 8) == 0 || !wceVar9.j(xc30Var))) {
                        b3 = 0;
                    }
                    int i4 = (zJ5 ? 1 : 0) | b3;
                    Object objO15 = wceVar9.o0();
                    Object obj10 = objO15;
                    if (i4 != 0 || objO15 == pk5Var) {
                        xp10 xp10Var = new xp10(uwlVar3, xc30Var, (byte) 12);
                        wceVar9.R0(xp10Var);
                        obj10 = xp10Var;
                    }
                    s2j.w(tfgVarC0, cpyVar2, k3wVar, function12, (Function0) obj10, function10, wceVar9, 0);
                } else {
                    wceVar9.w0();
                }
                return Unit.a;
        }
    }
}
