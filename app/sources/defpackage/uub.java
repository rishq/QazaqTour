package defpackage;

import android.content.Context;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.ui.homepage.c;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class uub {
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22, types: [kotlin.coroutines.Continuation, ux9] */
    /* JADX WARN: Type inference failed for: r4v28 */
    public static final void a(final k7w k7wVar, final whb whbVar, final e1i e1iVar, final xmb xmbVar, final vmb vmbVar, final umb umbVar, rk5 rk5Var, int i) {
        int i2;
        ?? r4;
        uhl uhlVar;
        wce wceVar;
        vlf vlfVar = vlf.t;
        k7wVar.getClass();
        Map map = k7wVar.d;
        whbVar.getClass();
        xmbVar.getClass();
        vmbVar.getClass();
        umbVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1328021478);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(k7wVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(whbVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.h(e1iVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? wceVar2.h(xmbVar) : wceVar2.j(xmbVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar2.j(vmbVar) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (262144 & i) == 0 ? wceVar2.h(umbVar) : wceVar2.j(umbVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if (wceVar2.t0(i2 & 1, (74899 & i2) != 74898)) {
            final q3c q3cVar = xmbVar.a;
            final hvb hvbVar = xmbVar.b;
            b6x b6xVar = q3cVar.d;
            ced cedVar = q3cVar.o2;
            final uhl uhlVarU = hvo.u(b6xVar.d, wceVar2, 0);
            uhl uhlVarU2 = hvo.u(q3cVar.C2, wceVar2, 0);
            uhl uhlVarU3 = hvo.u(xmbVar.i.p, wceVar2, 0);
            Object objO0 = wceVar2.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new rd1(uhlVarU3, (byte) 19);
                wceVar2.R0(objO0);
            }
            final Function0 function0 = (Function0) objO0;
            uad uadVar = xmbVar.c;
            int i3 = uad.t;
            uadVar.getClass();
            uhl uhlVarU4 = hvo.u(uadVar.e.c, wceVar2, 0);
            uhl uhlVarU5 = hvo.u(uadVar.f.c, wceVar2, 0);
            uhl uhlVarU6 = hvo.u(uadVar.g.c, wceVar2, 0);
            v9d v9dVar = uadVar.c;
            boolean zH = wceVar2.h(v9dVar.a);
            Object objO1 = wceVar2.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new olm(v9dVar.a, (byte) 7);
                wceVar2.R0(objO1);
            }
            ycd ycdVar = (ycd) objO1;
            ycdVar.getClass();
            g830 g830Var = q3cVar.I;
            ufe ufeVar = ufe.b;
            g830Var.getClass();
            nfd nfdVar = new nfd(j740.v(((zif) g830Var.a).a(ufeVar)), j740.v(ycdVar), new a21(q3cVar, (Continuation) null, (byte) 5));
            Boolean bool = Boolean.FALSE;
            uhl uhlVarT = hvo.t(nfdVar, bool, null, null, null, wceVar2, 48, 14);
            guj gujVar = (guj) uhlVarU4.getValue();
            gtj gtjVar = (gtj) uhlVarU5.getValue();
            p7k p7kVar = (p7k) uhlVarU6.getValue();
            boolean zI = wceVar2.i(((Boolean) uhlVarT.getValue()).booleanValue()) | wceVar2.h(gujVar) | wceVar2.h(gtjVar) | wceVar2.h(p7kVar);
            Object objO2 = wceVar2.o0();
            if (zI || objO2 == pk5Var) {
                objO2 = new huj(((guj) uhlVarU4.getValue()).a, ((guj) uhlVarU4.getValue()).d, true, ((Boolean) uhlVarT.getValue()).booleanValue(), ((guj) uhlVarU4.getValue()).b, true, false, (float) ((guj) uhlVarU4.getValue()).c, !((gtj) uhlVarU5.getValue()).e || ((p7k) uhlVarU6.getValue()).b, false, false);
                wceVar2.R0(objO2);
            }
            final huj hujVar = (huj) objO2;
            z7b z7bVar = umbVar.e;
            Object objO3 = wceVar2.o0();
            if (objO3 == pk5Var) {
                objO3 = new jxs(z7bVar);
                wceVar2.R0(objO3);
            }
            final jxs jxsVar = (jxs) objO3;
            i4o i4oVarA = x5j.a(wceVar2);
            final ixs ixsVarP = chj.P(i4oVarA != null ? i4oVarA.getOnBackPressedDispatcher() : null, xmbVar.d, q3cVar, umbVar.f, umbVar.g, umbVar.h, wceVar2);
            final uhl uhlVarU7 = hvo.u(vmbVar.g, wceVar2, 0);
            final uhl uhlVarT2 = hvo.t(cn1.i((qgn) q3cVar.Q1.getValue()), c4y.a, null, null, null, wceVar2, 48, 14);
            Object objO4 = wceVar2.o0();
            if (objO4 == pk5Var) {
                objO4 = (ycd) vmbVar.h.invoke();
                wceVar2.R0(objO4);
            }
            final uhl uhlVarT3 = hvo.t((ycd) objO4, null, null, null, null, wceVar2, 48, 14);
            final boolean zB = ((lxm) ut3.d0(oo3.s(vmbVar.f.c), wceVar2, 0).getValue()).b();
            final uhl uhlVarT4 = hvo.t(q3cVar.P2, fap.a, null, null, null, wceVar2, 48, 14);
            Boolean bool2 = Boolean.TRUE;
            final uhl uhlVarT5 = hvo.t(cedVar, bool2, null, null, null, wceVar2, 48, 14);
            g1s g1sVar = hvbVar.j;
            Object objO5 = wceVar2.o0();
            if (objO5 == pk5Var) {
                r4 = 0;
                objO5 = new x00(3, null, (byte) 6);
                wceVar2.R0(objO5);
            } else {
                r4 = 0;
            }
            uhl uhlVarT6 = hvo.t(new nfd(cedVar, g1sVar, (y3e) objO5), bool2, null, null, null, wceVar2, 48, 14);
            Object objO6 = wceVar2.o0();
            if (objO6 == pk5Var) {
                objO6 = b.d(bool, vlfVar);
                wceVar2.R0(objO6);
            }
            final uhl uhlVar2 = (uhl) objO6;
            Boolean bool3 = (Boolean) uhlVarT6.getValue();
            bool3.getClass();
            boolean zH2 = wceVar2.h(uhlVarT6);
            Object objO7 = wceVar2.o0();
            if (zH2 || objO7 == pk5Var) {
                objO7 = new lk6(uhlVar2, uhlVarT6, r4, (byte) 3);
                wceVar2.R0(objO7);
            }
            isg.k(wceVar2, bool3, (Function2) objO7);
            final uhl uhlVarU8 = hvo.u(q3cVar.G1.e, wceVar2, 0);
            WeakHashMap weakHashMap = p530.x;
            final float fA = uq50.j(wsy.a(wceVar2).e, wceVar2).a();
            float fB0 = cn1.b0(wceVar2, (int) (((i2i) ((e430) wceVar2.n(lm5.u))).b() & 4294967295L)) * 0.4f;
            eub eubVar = (eub) uhlVarU8.getValue();
            eubVar.getClass();
            boolean zI2 = wceVar2.i((eubVar instanceof cub) || (eubVar instanceof bub)) | wceVar2.h(map);
            Object objO8 = wceVar2.o0();
            if (zI2 || objO8 == pk5Var) {
                objO8 = b.d(new fp9(fB0), vlfVar);
                wceVar2.R0(objO8);
            }
            final uhl uhlVar3 = (uhl) objO8;
            eub eubVar2 = (eub) uhlVarU8.getValue();
            eubVar2.getClass();
            if ((eubVar2 instanceof cub) || (eubVar2 instanceof bub)) {
                wceVar2.F0(-623240078);
                float f = ((fp9) uhlVar3.getValue()).b;
                f7w f7wVar = f7w.MidExpanded;
                f7wVar.getClass();
                float fB1 = cn1.b0(wceVar2, wsy.a(wceVar2).c.e().d);
                uhlVar = uhlVarT6;
                w5x w5xVarA = ub1.a(f, uq50.o0(250, 0, r4, 6), "WaypointEditorSheetHeightAnimation", wceVar2, 432, 8);
                wceVar = wceVar2;
                boolean zE = wceVar.e(((fp9) w5xVarA.getValue()).b) | wceVar.e(fB1);
                Object objO9 = wceVar.o0();
                if (zE || objO9 == pk5Var) {
                    objO9 = rjk.b(new Pair(f7wVar, new l6w(((fp9) w5xVarA.getValue()).b + fB1)));
                    wceVar.R0(objO9);
                }
                map = (Map) objO9;
                wceVar.w(false);
            } else {
                wceVar2.F0(-623234299);
                wceVar2.w(false);
                uhlVar = uhlVarT6;
                wceVar = wceVar2;
            }
            final Map map2 = map;
            final float fQ = u84.Q(uq50.j(wsy.a(wceVar).f, wceVar).d(), wceVar) * 0.5f;
            vrb vrbVar = (vrb) uhlVarU2.getValue();
            q6p q6pVar = vrbVar != null ? new q6p(vrbVar.a) : null;
            if (q6pVar == null) {
                wceVar.F0(-2139938942);
                wceVar.w(false);
            } else {
                wceVar.F0(-2139938941);
                long j = q6pVar.a;
                Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
                boolean zJ = wceVar.j(context) | wceVar.g(j);
                Object objO10 = wceVar.o0();
                if (zJ || objO10 == pk5Var) {
                    objO10 = new lv8(context, j, null, (byte) 1);
                    wceVar.R0(objO10);
                }
                isg.k(wceVar, q6pVar, (Function2) objO10);
                Unit unit = Unit.a;
                wceVar.w(false);
            }
            q5z q5zVar = xmbVar.i;
            final uhl uhlVar4 = uhlVar;
            wceVar2 = wceVar;
            gh5 gh5VarK = szr.K(-2117222726, wceVar2, new Function2() { // from class: qub
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    hvb hvbVar2;
                    rk5 rk5Var2 = (rk5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                        mok mokVarC = rj3.c(jy9.c, false);
                        int iHashCode = Long.hashCode(wceVar3.T);
                        q2q q2qVarP = wceVar3.p();
                        o7l o7lVarF = e78.F(wceVar3, l7l.b);
                        jk5.j0.getClass();
                        vuh vuhVar = ik5.b;
                        wceVar3.J0();
                        if (wceVar3.S) {
                            wceVar3.o(vuhVar);
                        } else {
                            wceVar3.U0();
                        }
                        h7z.f(wceVar3, mokVarC, ik5.g);
                        h7z.f(wceVar3, q2qVarP, ik5.f);
                        h7z.b(wceVar3, Integer.valueOf(iHashCode), ik5.j);
                        h7z.e(wceVar3, ik5.k);
                        h7z.f(wceVar3, o7lVarF, ik5.d);
                        egc egcVar = egc.w;
                        hvb hvbVar3 = hvbVar;
                        boolean zJ2 = wceVar3.j(hvbVar3);
                        Object objO11 = wceVar3.o0();
                        if (zJ2 || objO11 == qk5.a) {
                            hvbVar2 = hvbVar3;
                            adb adbVar = new adb(1, hvbVar2, hvb.class, "setRequestedSheetState", "setRequestedSheetState(Lcom/qazaqtour/denali/compose/foundation/sheet/SheetState;)V", 0, (byte) 16);
                            wceVar3.R0(adbVar);
                            objO11 = adbVar;
                        } else {
                            hvbVar2 = hvbVar3;
                        }
                        final k7w k7wVar2 = k7wVar;
                        f7w f7wVar2 = k7wVar2.b;
                        Map mapB = rjk.b(new Pair(f7w.Expanded, Float.valueOf(fQ)));
                        final huj hujVar2 = hujVar;
                        final Function0 function1 = function0;
                        final xmb xmbVar2 = xmbVar;
                        final q3c q3cVar2 = q3cVar;
                        final vmb vmbVar2 = vmbVar;
                        final umb umbVar2 = umbVar;
                        final w5x w5xVar = uhlVarU;
                        final w5x w5xVar2 = uhlVarT5;
                        gh5 gh5VarK2 = szr.K(1566760658, wceVar3, new y3e() { // from class: rub
                            @Override // defpackage.y3e
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                s6w s6wVar = (s6w) obj3;
                                rk5 rk5Var3 = (rk5) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                s6wVar.getClass();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((wce) rk5Var3).h(s6wVar) : ((wce) rk5Var3).j(s6wVar) ? 4 : 2;
                                }
                                wce wceVar4 = (wce) rk5Var3;
                                if (wceVar4.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    r3c r3cVar = (r3c) w5xVar.getValue();
                                    boolean zBooleanValue = ((Boolean) w5xVar2.getValue()).booleanValue();
                                    xmb xmbVar3 = xmbVar2;
                                    uad uadVar2 = xmbVar3.c;
                                    q5z q5zVar2 = xmbVar3.i;
                                    rhb rhbVar = vmbVar2.d;
                                    qhb qhbVar = umbVar2.c;
                                    int i4 = uad.t;
                                    int i5 = q5z.q;
                                    nn1.i(s6wVar, r3cVar, hujVar2, zBooleanValue, k7wVar2, function1, uadVar2, q3cVar2, q5zVar2, rhbVar, qhbVar, wceVar4, (iIntValue2 & 14) | 1210253376);
                                } else {
                                    wceVar4.w0();
                                }
                                return Unit.a;
                            }
                        });
                        final e1i e1iVar2 = e1iVar;
                        final hvb hvbVar4 = hvbVar2;
                        final float f2 = fA;
                        final eeb eebVar = ixsVarP;
                        final uhl uhlVar5 = uhlVar3;
                        final uhl uhlVar6 = uhlVarU8;
                        gh5 gh5VarK3 = szr.K(861900337, wceVar3, new y3e() { // from class: sub
                            @Override // defpackage.y3e
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                s6w s6wVar = (s6w) obj3;
                                rk5 rk5Var3 = (rk5) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                s6wVar.getClass();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((wce) rk5Var3).h(s6wVar) : ((wce) rk5Var3).j(s6wVar) ? 4 : 2;
                                }
                                wce wceVar4 = (wce) rk5Var3;
                                if (wceVar4.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    r3c r3cVar = (r3c) w5xVar.getValue();
                                    eub eubVar3 = (eub) uhlVar6.getValue();
                                    vmb vmbVar3 = vmbVar2;
                                    ccb ccbVar = vmbVar3.i;
                                    xmb xmbVar3 = xmbVar2;
                                    c cVar = xmbVar3.d;
                                    q5z q5zVar2 = xmbVar3.j;
                                    ylb ylbVar = vmbVar3.b;
                                    qtb qtbVar = umbVar2.b;
                                    uhl uhlVar7 = uhlVar5;
                                    boolean zH3 = wceVar4.h(uhlVar7);
                                    Object objO12 = wceVar4.o0();
                                    if (zH3 || objO12 == qk5.a) {
                                        objO12 = new vf(uhlVar7, (byte) 29);
                                        wceVar4.R0(objO12);
                                    }
                                    Function1 function2 = (Function1) objO12;
                                    Function1 function3 = qtbVar.a;
                                    Function0 function4 = qtbVar.b;
                                    Function0 function5 = qtbVar.c;
                                    Function0 function6 = qtbVar.d;
                                    Function1 function7 = qtbVar.e;
                                    Function0 function8 = qtbVar.f;
                                    Function1 function9 = qtbVar.h;
                                    function2.getClass();
                                    int i4 = q5z.q;
                                    keh.k(s6wVar, r3cVar, eubVar3, e1iVar2, f2, eebVar, ccbVar, q3cVar2, hvbVar4, cVar, q5zVar2, ylbVar, new qtb(function3, function4, function5, function6, function7, function8, function2, function9), wceVar4, (iIntValue2 & 14) | 1207959616);
                                } else {
                                    wceVar4.w0();
                                }
                                return Unit.a;
                            }
                        });
                        final whb whbVar2 = whbVar;
                        final boolean z = zB;
                        final w5x w5xVar3 = uhlVarU7;
                        final w5x w5xVar4 = uhlVarT2;
                        final w5x w5xVar5 = uhlVarT3;
                        egcVar.s(null, gh5VarK2, gh5VarK3, map2, null, szr.K(-1252680626, wceVar3, new y3e() { // from class: tub
                            @Override // defpackage.y3e
                            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                                s6w s6wVar = (s6w) obj3;
                                rk5 rk5Var3 = (rk5) obj4;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                s6wVar.getClass();
                                if ((iIntValue2 & 6) == 0) {
                                    iIntValue2 |= (iIntValue2 & 8) == 0 ? ((wce) rk5Var3).h(s6wVar) : ((wce) rk5Var3).j(s6wVar) ? 4 : 2;
                                }
                                wce wceVar4 = (wce) rk5Var3;
                                if (wceVar4.t0(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                                    r3c r3cVar = (r3c) w5xVar.getValue();
                                    r5w r5wVarG = s6wVar.g();
                                    ugb ugbVar = (ugb) w5xVar3.getValue();
                                    d4y d4yVar = (d4y) w5xVar4.getValue();
                                    d4yVar.getClass();
                                    dhb dhbVar = (dhb) w5xVar5.getValue();
                                    boolean z2 = whbVar2.a;
                                    vmb vmbVar3 = vmbVar2;
                                    yqk.e(r3cVar, hujVar2, r5wVarG, ugbVar, d4yVar, dhbVar, z2, vmbVar3.j, z, q3cVar2, vmbVar3.a, umbVar2.a, wceVar4, 8);
                                } else {
                                    wceVar4.w0();
                                }
                                return Unit.a;
                            }
                        }), null, false, false, f7wVar2, (Function1) ((dfh) objO11), null, mapB, jxsVar, wceVar3, 197040, 2513);
                        r3c r3cVar = (r3c) w5xVar.getValue();
                        boolean zBooleanValue = ((Boolean) uhlVar4.getValue()).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) uhlVar2.getValue()).booleanValue();
                        vmbVar2.getClass();
                        iap iapVar = (iap) uhlVarT4.getValue();
                        c cVar = xmbVar2.d;
                        vzf vzfVar = xmbVar2.e;
                        q5z q5zVar2 = xmbVar2.j;
                        ekb ekbVar = xmbVar2.f;
                        tmw tmwVar = xmbVar2.g;
                        m230 m230Var = xmbVar2.h;
                        qjb qjbVar = vmbVar2.c;
                        iz7 iz7Var = vmbVar2.e;
                        jkb jkbVar = umbVar2.d;
                        int i4 = q5z.q;
                        zi3.d(r3cVar, k7wVar2, zBooleanValue, zBooleanValue2, iapVar, q3cVar2, cVar, vzfVar, q5zVar2, ekbVar, tmwVar, m230Var, qjbVar, iz7Var, jkbVar, wceVar3, 1207959622);
                        wceVar3.w(true);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            });
            int i4 = q5z.q;
            c4z.b(q5zVar, null, 0.0f, 0.0f, null, gh5VarK, wceVar2, 196616, 30);
        } else {
            wceVar2.w0();
        }
        f6s f6sVarE = wceVar2.E();
        if (f6sVarE != null) {
            f6sVarE.d = new yr(k7wVar, whbVar, e1iVar, xmbVar, vmbVar, umbVar, i, (byte) 6);
        }
    }
}
