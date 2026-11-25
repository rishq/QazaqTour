package defpackage;

import androidx.compose.foundation.b;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class hbb {
    public static final owt a = pwt.b(8.0f);
    public static final gbb b = new gbb();

    public static final void a(tfg tfgVar, Integer num, boolean z, uab uabVar, o7l o7lVar, boolean z2, rk5 rk5Var, int i) {
        wce wceVar;
        o7l o7lVar2;
        f7w f7wVar;
        pk5 pk5Var;
        int i2;
        uab uabVar2;
        boolean z3;
        uabVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-11201107);
        int i3 = i | (wceVar2.h(tfgVar) ? 4 : 2) | (wceVar2.h(num) ? 32 : 16) | (wceVar2.i(z) ? 256 : 128) | (wceVar2.j(uabVar) ? 2048 : 1024) | 24576 | (wceVar2.i(z2) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM);
        if (wceVar2.t0(i3 & 1, (74899 & i3) != 74898)) {
            Unit unit = Unit.a;
            int i4 = i3 & 7168;
            boolean z4 = i4 == 2048 || wceVar2.j(uabVar);
            Object objO0 = wceVar2.o0();
            byte b2 = 25;
            pk5 pk5Var2 = qk5.a;
            if (z4 || objO0 == pk5Var2) {
                objO0 = new or(uabVar, null, b2);
                wceVar2.R0(objO0);
            }
            isg.k(wceVar2, unit, (Function2) objO0);
            boolean z5 = i4 == 2048 || wceVar2.j(uabVar);
            Object objO1 = wceVar2.o0();
            if (z5 || objO1 == pk5Var2) {
                objO1 = new p37(uabVar, (byte) 25);
                wceVar2.R0(objO1);
            }
            yg8.b(0, 1, wceVar2, (Function0) objO1, false);
            l7l l7lVar = l7l.b;
            if (z2) {
                wceVar2.F0(1315677731);
                k(tfgVar, num, uabVar, wceVar2, ((i3 >> 3) & 896) | (i3 & 126) | 3072);
                wceVar2.w(false);
                wceVar = wceVar2;
                o7lVar2 = l7lVar;
            } else {
                wceVar2.F0(1315926630);
                egc egcVar = egc.w;
                f7w f7wVar2 = f7w.Expanded;
                Map mapE = sjk.e(new Pair(f7wVar2, new o6w(0.94f)), new Pair(f7w.Hidden, m6w.b));
                boolean z6 = i4 == 2048 || wceVar2.j(uabVar);
                Object objO2 = wceVar2.o0();
                if (z6 || objO2 == pk5Var2) {
                    f7wVar = f7wVar2;
                    pk5Var = pk5Var2;
                    i2 = i4;
                    z7b z7bVar = new z7b(0, uabVar, uab.class, "onSheetManuallyDismissed", "onSheetManuallyDismissed()V", 0, (byte) 2);
                    uabVar2 = uabVar;
                    wceVar2.R0(z7bVar);
                    objO2 = z7bVar;
                } else {
                    f7wVar = f7wVar2;
                    i2 = i4;
                    pk5Var = pk5Var2;
                    uabVar2 = uabVar;
                }
                dfh dfhVar = (dfh) objO2;
                gh5 gh5VarK = szr.K(1610213741, wceVar2, new ml(tfgVar, uabVar2, z, num));
                boolean z7 = i2 == 2048 || wceVar2.j(uabVar2);
                Object objO3 = wceVar2.o0();
                if (z7 || objO3 == pk5Var) {
                    z3 = false;
                    objO3 = new cbb(uabVar2, (byte) 0);
                    wceVar2.R0(objO3);
                } else {
                    z3 = false;
                }
                o7lVar2 = l7lVar;
                egcVar.j(o7lVar2, gh5VarK, mapE, false, f7wVar, null, null, (Function1) objO3, null, null, (Function0) dfhVar, null, null, wceVar2, 25142, 0, 7016);
                wceVar = wceVar2;
                wceVar.w(z3);
            }
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ebb(tfgVar, num, z, uabVar, o7lVar2, z2, i);
        }
    }

    public static final void b(tfg tfgVar, uab uabVar, boolean z, o7l o7lVar, rk5 rk5Var, int i) {
        uab uabVar2;
        wce wceVar;
        Object obj;
        boolean z2;
        Object z7bVar;
        wa1 wa1Var;
        int i2;
        wa1 wa1Var2;
        zyu zyuVar;
        wa1 wa1Var3;
        qa0 qa0Var;
        Throwable th;
        uab uabVar3;
        List list;
        l7l l7lVar;
        pk5 pk5Var;
        int i3;
        uab uabVar4;
        boolean z3;
        boolean z4;
        boolean z5;
        List list2 = tfgVar.b;
        uabVar.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-701641349);
        byte b2 = 4;
        int i4 = i | (wceVar2.h(tfgVar) ? 4 : 2) | (wceVar2.h(uabVar) ? 32 : 16) | (wceVar2.i(z) ? 256 : 128) | 3072;
        if (wceVar2.t0(i4 & 1, (i4 & 1171) != 1170)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list2) {
                if (obj2 instanceof hab) {
                    arrayList.add(obj2);
                }
            }
            if (arrayList.isEmpty()) {
                z2 = false;
                break;
            }
            Iterator it = arrayList.iterator();
            loop2: while (true) {
                if (!it.hasNext()) {
                    z2 = false;
                    break;
                }
                ArrayList arrayList2 = ((hab) it.next()).c;
                if (!arrayList2.isEmpty()) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        if (((rdv) it2.next()).c != 0) {
                            z2 = true;
                            break loop2;
                        }
                    }
                }
            }
            zyu zyuVarL = szr.L(wceVar2);
            Boolean boolValueOf = Boolean.valueOf(z2);
            boolean zI = wceVar2.i(z2) | wceVar2.h(zyuVarL);
            Object objO0 = wceVar2.o0();
            Continuation continuation = null;
            pk5 pk5Var2 = qk5.a;
            if (zI || objO0 == pk5Var2) {
                objO0 = new a10(z2, zyuVarL, continuation, b2);
                wceVar2.R0(objO0);
            }
            isg.k(wceVar2, boolValueOf, (Function2) objO0);
            g42 g42Var = al6.d;
            ia3 ia3Var = jy9.o;
            x05 x05VarA = v05.a(g42Var, ia3Var, wceVar2, 0);
            int iHashCode = Long.hashCode(wceVar2.T);
            q2q q2qVarP = wceVar2.p();
            l7l l7lVar2 = l7l.b;
            o7l o7lVarF = e78.F(wceVar2, l7lVar2);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1 wa1Var4 = ik5.g;
            h7z.f(wceVar2, x05VarA, wa1Var4);
            wa1 wa1Var5 = ik5.f;
            h7z.f(wceVar2, q2qVarP, wa1Var5);
            Integer numValueOf = Integer.valueOf(iHashCode);
            wa1 wa1Var6 = ik5.j;
            h7z.b(wceVar2, numValueOf, wa1Var6);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar2, qa0Var2);
            wa1 wa1Var7 = ik5.d;
            h7z.f(wceVar2, o7lVarF, wa1Var7);
            int i5 = i4 & SyslogConstants.LOG_ALERT;
            boolean z6 = i5 == 32;
            Object objO1 = wceVar2.o0();
            if (z6 || objO1 == pk5Var2) {
                wa1Var = wa1Var6;
                i2 = i5;
                wa1Var2 = wa1Var7;
                zyuVar = zyuVarL;
                wa1Var3 = wa1Var5;
                qa0Var = qa0Var2;
                th = null;
                z7bVar = new z7b(0, uabVar, uab.class, "onClearFilters", "onClearFilters()V", 0, (byte) 4);
                uabVar3 = uabVar;
                wceVar2.R0(z7bVar);
            } else {
                wa1Var2 = wa1Var7;
                qa0Var = qa0Var2;
                wa1Var = wa1Var6;
                i2 = i5;
                th = null;
                uabVar3 = uabVar;
                wa1Var3 = wa1Var5;
                z7bVar = objO1;
                zyuVar = zyuVarL;
            }
            zfx.b.getClass();
            float f = y29.G;
            l7l l7lVar3 = l7lVar2;
            h((i4 >> 6) & 14, 8, wceVar2, ut3.J0(l7lVar2, f, y29.E, f, 0.0f, 8), null, (Function0) ((dfh) z7bVar), z);
            wceVar = wceVar2;
            o7l o7lVarJ0 = ut3.J0(szr.V(new uvh(1.0f, true), zyuVar, 14), f, 0.0f, f, f, 2);
            x05 x05VarA2 = v05.a(g42Var, ia3Var, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, wa1Var4);
            h7z.f(wceVar, q2qVarP2, wa1Var3);
            u.A(iHashCode2, wceVar, wa1Var, wceVar, qa0Var);
            h7z.f(wceVar, o7lVarF2, wa1Var2);
            wceVar.F0(-479081232);
            int i6 = 0;
            for (Object obj3 : list2) {
                int i7 = i6 + 1;
                if (i6 < 0) {
                    iz4.p();
                    throw th;
                }
                kab kabVar = (kab) obj3;
                wceVar.A0(82794660, kabVar.a());
                if (i6 > 0) {
                    wceVar.F0(-1728172347);
                    list = list2;
                    kab kabVar2 = (kab) list.get(i6 - 1);
                    if ((kabVar instanceof jab) && (kabVar2 instanceof jab)) {
                        wceVar.F0(-1727793434);
                        z5 = false;
                        wceVar.w(false);
                        l7lVar = l7lVar3;
                    } else {
                        z5 = false;
                        wceVar.F0(-1727902027);
                        zfx.b.getClass();
                        l7lVar = l7lVar3;
                        jwo.t(l7lVar, y29.G, wceVar, false);
                    }
                    wceVar.w(z5);
                } else {
                    list = list2;
                    l7lVar = l7lVar3;
                    wceVar.F0(-1727771610);
                    wceVar.w(false);
                }
                if (kabVar instanceof fab) {
                    wceVar.F0(-1727655918);
                    fab fabVar = (fab) kabVar;
                    i3 = i2;
                    boolean zH = (i3 == 32) | wceVar.h(kabVar);
                    Object objO2 = wceVar.o0();
                    pk5Var = pk5Var2;
                    if (zH || objO2 == pk5Var) {
                        objO2 = new dbb(uabVar3, kabVar, (byte) 6);
                        wceVar.R0(objO2);
                    }
                    e(fabVar, (Function1) objO2, null, false, wceVar, 0, 12);
                    wceVar.w(false);
                    Unit unit = Unit.a;
                    uabVar4 = uabVar3;
                } else {
                    pk5Var = pk5Var2;
                    i3 = i2;
                    if (kabVar instanceof gab) {
                        wceVar.F0(-1727302704);
                        gab gabVar = (gab) kabVar;
                        boolean zH2 = (i3 == 32) | wceVar.h(kabVar);
                        Object objO3 = wceVar.o0();
                        if (zH2 || objO3 == pk5Var) {
                            objO3 = new dbb(uabVar3, kabVar, (byte) 7);
                            wceVar.R0(objO3);
                        }
                        Function1 function1 = (Function1) objO3;
                        boolean zH3 = (i3 == 32) | wceVar.h(kabVar);
                        Object objO4 = wceVar.o0();
                        if (zH3 || objO4 == pk5Var) {
                            objO4 = new dbb(uabVar3, kabVar, (byte) 8);
                            wceVar.R0(objO4);
                        }
                        wce wceVar3 = wceVar;
                        uabVar4 = uabVar;
                        f(gabVar, function1, (Function1) objO4, null, false, wceVar3, 0, 24);
                        wceVar = wceVar3;
                        wceVar.w(false);
                        Unit unit2 = Unit.a;
                    } else {
                        uabVar4 = uabVar3;
                        if (kabVar instanceof iab) {
                            wceVar.F0(-1726759553);
                            iab iabVar = (iab) kabVar;
                            boolean zH4 = (i3 == 32) | wceVar.h(kabVar);
                            Object objO5 = wceVar.o0();
                            if (zH4 || objO5 == pk5Var) {
                                objO5 = new dbb(uabVar4, kabVar, (byte) 9);
                                wceVar.R0(objO5);
                            }
                            Function1 function2 = (Function1) objO5;
                            boolean zH5 = (i3 == 32) | wceVar.h(kabVar);
                            Object objO6 = wceVar.o0();
                            if (zH5 || objO6 == pk5Var) {
                                objO6 = new dbb(uabVar4, kabVar, (byte) 10);
                                wceVar.R0(objO6);
                            }
                            Function1 function3 = (Function1) objO6;
                            wce wceVar4 = wceVar;
                            i(iabVar, function2, function3, null, false, wceVar4, 0, 24);
                            wceVar = wceVar4;
                            wceVar.w(false);
                            Unit unit3 = Unit.a;
                        } else {
                            if (kabVar instanceof jab) {
                                wceVar.F0(-1726150775);
                                jab jabVar = (jab) kabVar;
                                boolean zH6 = (i3 == 32) | wceVar.h(kabVar);
                                Object objO7 = wceVar.o0();
                                if (zH6 || objO7 == pk5Var) {
                                    objO7 = new dbb(uabVar4, kabVar, (byte) 11);
                                    wceVar.R0(objO7);
                                }
                                j(jabVar, (Function1) objO7, null, false, wceVar, 0, 12);
                                wceVar.w(false);
                                Unit unit4 = Unit.a;
                            } else {
                                if (!(kabVar instanceof hab)) {
                                    throw yjx.p(wceVar, 82815877, false);
                                }
                                wceVar.F0(-1725726881);
                                hab habVar = (hab) kabVar;
                                boolean zH7 = (i3 == 32) | wceVar.h(kabVar);
                                Object objO8 = wceVar.o0();
                                if (zH7 || objO8 == pk5Var) {
                                    z3 = false;
                                    objO8 = new yab(uabVar4, kabVar, (byte) 0);
                                    wceVar.R0(objO8);
                                } else {
                                    z3 = false;
                                }
                                z4 = z3;
                                g(habVar, (Function2) objO8, null, false, wceVar, 0, 12);
                                wceVar.w(z4);
                                Unit unit5 = Unit.a;
                            }
                            wceVar.w(z4);
                            uabVar3 = uabVar4;
                            i6 = i7;
                            list2 = list;
                            l7lVar3 = l7lVar;
                            i2 = i3;
                            pk5Var2 = pk5Var;
                        }
                    }
                }
                z4 = false;
                wceVar.w(z4);
                uabVar3 = uabVar4;
                i6 = i7;
                list2 = list;
                l7lVar3 = l7lVar;
                i2 = i3;
                pk5Var2 = pk5Var;
            }
            uabVar2 = uabVar3;
            l7l l7lVar4 = l7lVar3;
            wceVar.w(false);
            e78.d(wceVar, phw.g(l7lVar4, 72.0f));
            wceVar.w(true);
            wceVar.w(true);
            obj = l7lVar4;
        } else {
            uabVar2 = uabVar;
            wceVar = wceVar2;
            wceVar.w0();
            obj = o7lVar;
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bj((Object) tfgVar, (Object) uabVar2, z, obj, i, (byte) 10);
        }
    }

    public static final void c(hl4 hl4Var, Function0 function0, rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1772256834);
        int i2 = (wceVar2.h(hl4Var) ? 4 : 2) | i | (wceVar2.j(function0) ? 32 : 16);
        if (!wceVar2.t0(i2 & 1, (i2 & 19) != 18)) {
            wceVar = wceVar2;
            wceVar.w0();
        } else if (hl4Var.c) {
            wceVar2.F0(-729525329);
            mx8 mx8Var = zfx.a;
            c0f.d(null, cz8.d, true, function0, szr.K(-787664068, wceVar2, new fbb(hl4Var)), wceVar2, ((i2 << 6) & 7168) | 24960, 1);
            wceVar = wceVar2;
            wceVar.w(false);
        } else {
            wceVar = wceVar2;
            wceVar.F0(-729309600);
            o7l o7lVarI = hzg.i(l7l.b, a);
            mx8 mx8Var2 = zfx.a;
            o7l o7lVarC = b.c(yg8.n(o7lVarI, ry8.d.d(wceVar), bb20.k), false, null, null, function0, 15);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarC);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVarC, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            d(hl4Var, wceVar, i2 & 14);
            wceVar.w(true);
            wceVar.w(false);
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new lk7(hl4Var, function0, i, (byte) 22);
        }
    }

    public static final void d(hl4 hl4Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-771015037);
        int i2 = (wceVar.h(hl4Var) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            zfx.b.getClass();
            o7l o7lVarG0 = ut3.G0(l7l.b, y29.E, y29.D);
            idu iduVarA = hdu.a(new j42(y29.C, true, new b31((byte) 25)), jy9.m, wceVar, 48);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarG0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            x8g x8gVar = hl4Var.d;
            if (x8gVar == null) {
                wceVar.F0(1473223320);
                wceVar.w(false);
            } else {
                wceVar.F0(1473223321);
                ofj.p.o(x8gVar, null, null, null, hl4Var.e, wceVar, 48, 12);
                wceVar.w(false);
            }
            vlf.u.I(hl4Var.b, null, new uhy(3), null, null, 0, 0, null, null, null, wceVar, 0, 0, 1018);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new fbb(hl4Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:24:0x004f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0066  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:45:0x011a  */
    /* JADX WARN: Code duplicated, block: B:47:0x0168  */
    /* JADX WARN: Code duplicated, block: B:50:0x0174  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    public static final void e(fab fabVar, Function1 function1, o7l o7lVar, boolean z, rk5 rk5Var, int i, int i2) {
        boolean z2;
        boolean z3;
        o7l o7lVar2;
        boolean z4;
        f6s f6sVarE;
        boolean z5;
        Object objO0;
        List listF0;
        l7l l7lVar;
        vuh vuhVar;
        Integer num = fabVar.d;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1490609770);
        int i3 = (wceVar.h(fabVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        int i4 = i3 | 384;
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i4 |= wceVar.i(z2) ? 2048 : 1024;
            }
            if ((i4 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i4 & 1, z3)) {
                if (i5 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                objO0 = wceVar.o0();
                if (objO0 == qk5.a) {
                    objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                    wceVar.R0(objO0);
                }
                uhl uhlVar = (uhl) objO0;
                listF0 = fabVar.c;
                if (num != null && !((Boolean) uhlVar.getValue()).booleanValue()) {
                    listF0 = CollectionsKt.F0(num.intValue(), listF0);
                }
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                l7lVar = l7l.b;
                o7l o7lVarF = e78.F(wceVar, l7lVar);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, x05VarA, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                if (z5) {
                    wceVar.F0(1947134335);
                    vlf vlfVar = vlf.u;
                    zfx.b.getClass();
                    vlfVar.y(fabVar.b, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.E, 7), null, l29.d, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 996);
                    wceVar = wceVar;
                    wceVar.w(false);
                } else {
                    wceVar.F0(1947393154);
                    wceVar.w(false);
                }
                zfx.b.getClass();
                float f = y29.C;
                c5q.g(null, new j42(f, r10, new b31((byte) 25)), new j42(f, true, new b31((byte) 25)), null, 0, 0, szr.K(-1424561189, wceVar, new kzh(listF0, fabVar, function1, uhlVar, (byte) 11)), wceVar, 1572864, 57);
                wceVar.w(true);
                z4 = z5;
                o7lVar2 = l7lVar;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                z4 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bbb((byte) 0, i, i2, o7lVar2, fabVar, function1, z4);
            }
        }
        i4 = i3 | 3456;
        z2 = z;
        if ((i4 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i4 & 1, z3)) {
            if (i5 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = androidx.compose.runtime.b.d(Boolean.FALSE, vlf.t);
                wceVar.R0(objO0);
            }
            uhl uhlVar2 = (uhl) objO0;
            listF0 = fabVar.c;
            if (num != null) {
                listF0 = CollectionsKt.F0(num.intValue(), listF0);
            }
            x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            l7lVar = l7l.b;
            o7l o7lVarF2 = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF2, ik5.d);
            if (z5) {
                wceVar.F0(1947134335);
                vlf vlfVar2 = vlf.u;
                zfx.b.getClass();
                vlfVar2.y(fabVar.b, ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, y29.E, 7), null, l29.d, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 996);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                wceVar.F0(1947393154);
                wceVar.w(false);
            }
            zfx.b.getClass();
            float f2 = y29.C;
            c5q.g(null, new j42(f2, r10, new b31((byte) 25)), new j42(f2, true, new b31((byte) 25)), null, 0, 0, szr.K(-1424561189, wceVar, new kzh(listF0, fabVar, function1, uhlVar2, (byte) 11)), wceVar, 1572864, 57);
            wceVar.w(true);
            z4 = z5;
            o7lVar2 = l7lVar;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            z4 = z2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bbb((byte) 0, i, i2, o7lVar2, fabVar, function1, z4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:48:0x010b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0135  */
    /* JADX WARN: Code duplicated, block: B:51:0x0190  */
    /* JADX WARN: Code duplicated, block: B:54:0x019c  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public static final void f(gab gabVar, Function1 function1, Function1 function2, o7l o7lVar, boolean z, rk5 rk5Var, int i, int i2) {
        boolean z2;
        boolean z3;
        o7l o7lVar2;
        boolean z4;
        f6s f6sVarE;
        l7l l7lVar;
        vuh vuhVar;
        i42 i42Var;
        boolean z5;
        l7l l7lVar2;
        boolean z6;
        vlf vlfVar = vlf.u;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(225635075);
        int i3 = (wceVar.h(gabVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        int i4 = i3 | 3072;
        int i5 = i2 & 16;
        if (i5 == 0) {
            if ((i & 24576) == 0) {
                z2 = z;
                i4 |= wceVar.i(z2) ? 16384 : 8192;
            }
            if ((i4 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i4 & 1, z3)) {
                if (i5 != 0) {
                    z2 = true;
                }
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                l7lVar = l7l.b;
                o7l o7lVarF = e78.F(wceVar, l7lVar);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                wa1 wa1Var = ik5.g;
                h7z.f(wceVar, x05VarA, wa1Var);
                wa1 wa1Var2 = ik5.f;
                h7z.f(wceVar, q2qVarP, wa1Var2);
                Integer numValueOf = Integer.valueOf(iHashCode);
                wa1 wa1Var3 = ik5.j;
                h7z.b(wceVar, numValueOf, wa1Var3);
                qa0 qa0Var = ik5.k;
                h7z.e(wceVar, qa0Var);
                wa1 wa1Var4 = ik5.d;
                h7z.f(wceVar, o7lVarF, wa1Var4);
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                zfx.b.getClass();
                o7l o7lVarJ0 = ut3.J0(o7lVarE, 0.0f, 0.0f, 0.0f, y29.E, 7);
                if (z2) {
                    i42Var = al6.h;
                } else {
                    i42Var = al6.c;
                }
                z5 = z2;
                idu iduVarA = hdu.a(i42Var, jy9.m, wceVar, 48);
                int iHashCode2 = Long.hashCode(wceVar.T);
                q2q q2qVarP2 = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarJ0);
                wceVar.J0();
                int i6 = i4;
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, wa1Var);
                h7z.f(wceVar, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar, wa1Var3, wceVar, qa0Var);
                h7z.f(wceVar, o7lVarF2, wa1Var4);
                if (z5) {
                    wceVar.F0(-1981663810);
                    z6 = true;
                    l7lVar2 = l7lVar;
                    vlfVar.y(gabVar.b, null, null, l29.d, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 998);
                    wceVar = wceVar;
                    wceVar.w(false);
                } else {
                    l7lVar2 = l7lVar;
                    z6 = true;
                    wceVar.F0(-1981422599);
                    wceVar.w(false);
                }
                wce wceVar2 = wceVar;
                vlfVar.I(gabVar.c, null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar2, 24576, 0, 1006);
                wceVar = wceVar2;
                wceVar.w(z6);
                elv.r.z(gabVar.d, gabVar.e, gabVar.f, function1, ut3.H0(l7lVar2, 2.0f, 0.0f, 2), function2, wceVar, ((i6 << 9) & 57344) | 199680 | ((i6 << 12) & 3670016), 0);
                wceVar.w(z6);
                z4 = z5;
                o7lVar2 = l7lVar2;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
                z4 = z2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new abb(gabVar, function1, function2, o7lVar2, z4, i, i2, (byte) 1);
            }
        }
        i4 = i3 | 27648;
        z2 = z;
        if ((i4 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i4 & 1, z3)) {
            if (i5 != 0) {
                z2 = true;
            }
            x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode3 = Long.hashCode(wceVar.T);
            q2q q2qVarP3 = wceVar.p();
            l7lVar = l7l.b;
            o7l o7lVarF3 = e78.F(wceVar, l7lVar);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            wa1 wa1Var5 = ik5.g;
            h7z.f(wceVar, x05VarA2, wa1Var5);
            wa1 wa1Var6 = ik5.f;
            h7z.f(wceVar, q2qVarP3, wa1Var6);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            wa1 wa1Var7 = ik5.j;
            h7z.b(wceVar, numValueOf2, wa1Var7);
            qa0 qa0Var2 = ik5.k;
            h7z.e(wceVar, qa0Var2);
            wa1 wa1Var8 = ik5.d;
            h7z.f(wceVar, o7lVarF3, wa1Var8);
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarJ1 = ut3.J0(o7lVarE2, 0.0f, 0.0f, 0.0f, y29.E, 7);
            if (z2) {
                i42Var = al6.h;
            } else {
                i42Var = al6.c;
            }
            z5 = z2;
            idu iduVarA2 = hdu.a(i42Var, jy9.m, wceVar, 48);
            int iHashCode4 = Long.hashCode(wceVar.T);
            q2q q2qVarP4 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarJ1);
            wceVar.J0();
            int i7 = i4;
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, wa1Var5);
            h7z.f(wceVar, q2qVarP4, wa1Var6);
            u.A(iHashCode4, wceVar, wa1Var7, wceVar, qa0Var2);
            h7z.f(wceVar, o7lVarF4, wa1Var8);
            if (z5) {
                wceVar.F0(-1981663810);
                z6 = true;
                l7lVar2 = l7lVar;
                vlfVar.y(gabVar.b, null, null, l29.d, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 998);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                l7lVar2 = l7lVar;
                z6 = true;
                wceVar.F0(-1981422599);
                wceVar.w(false);
            }
            wce wceVar3 = wceVar;
            vlfVar.I(gabVar.c, null, null, null, uiy.Size200, 0, 0, null, null, null, wceVar3, 24576, 0, 1006);
            wceVar = wceVar3;
            wceVar.w(z6);
            elv.r.z(gabVar.d, gabVar.e, gabVar.f, function1, ut3.H0(l7lVar2, 2.0f, 0.0f, 2), function2, wceVar, ((i7 << 9) & 57344) | 199680 | ((i7 << 12) & 3670016), 0);
            wceVar.w(z6);
            z4 = z5;
            o7lVar2 = l7lVar2;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
            z4 = z2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new abb(gabVar, function1, function2, o7lVar2, z4, i, i2, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004c  */
    /* JADX WARN: Code duplicated, block: B:24:0x004e  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x0091  */
    /* JADX WARN: Code duplicated, block: B:32:0x0095  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:40:0x0112  */
    /* JADX WARN: Code duplicated, block: B:43:0x0135 A[LOOP:1: B:41:0x012f->B:43:0x0135, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x014f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0151  */
    /* JADX WARN: Code duplicated, block: B:52:0x0161  */
    /* JADX WARN: Code duplicated, block: B:56:0x018e  */
    /* JADX WARN: Code duplicated, block: B:59:0x019b  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void g(hab habVar, Function2 function2, o7l o7lVar, boolean z, rk5 rk5Var, int i, int i2) {
        boolean z2;
        boolean z3;
        wce wceVar;
        o7l o7lVar2;
        boolean z4;
        f6s f6sVarE;
        l7l l7lVar;
        vuh vuhVar;
        boolean z5;
        l7l l7lVar2;
        ArrayList arrayList;
        Iterator it;
        boolean z6;
        boolean zH;
        Object objO0;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-885865481);
        int i3 = (wceVar2.h(habVar) ? 4 : 2) | i | (wceVar2.j(function2) ? 32 : 16);
        int i4 = i3 | 384;
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i4 |= wceVar2.i(z2) ? 2048 : 1024;
            }
            if ((i4 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i4 & 1, z3)) {
                if (i5 != 0) {
                    z2 = true;
                }
                zfx.b.getClass();
                x05 x05VarA = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
                int iHashCode = Long.hashCode(wceVar2.T);
                q2q q2qVarP = wceVar2.p();
                l7lVar = l7l.b;
                o7l o7lVarF = e78.F(wceVar2, l7lVar);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, x05VarA, ik5.g);
                h7z.f(wceVar2, q2qVarP, ik5.f);
                h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar2, ik5.k);
                h7z.f(wceVar2, o7lVarF, ik5.d);
                if (z2) {
                    wceVar2.F0(-1885482882);
                    l7lVar2 = l7lVar;
                    z5 = false;
                    vlf.u.y(habVar.b, null, null, l29.d, riy.Size300, null, null, 0, 0, null, wceVar2, 24576, 0, 998);
                    wceVar = wceVar2;
                    wceVar.w(false);
                } else {
                    wceVar = wceVar2;
                    z5 = false;
                    l7lVar2 = l7lVar;
                    wceVar.F0(-1885264735);
                    wceVar.w(false);
                }
                wceVar.F0(493375488);
                for (rdv rdvVar : habVar.c) {
                    owt owtVar = qdv.a;
                    elv elvVar = elv.q;
                    List list = rdvVar.b;
                    arrayList = new ArrayList(jz4.q(10, list));
                    it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new mbv((cpy) it.next()));
                    }
                    tfg tfgVarC0 = isg.c0(arrayList);
                    int i6 = rdvVar.c;
                    if ((i4 & SyslogConstants.LOG_ALERT) == 32) {
                        z6 = true;
                    } else {
                        z6 = z5;
                    }
                    zH = z6 | wceVar.h(rdvVar);
                    objO0 = wceVar.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new b6a(function2, rdvVar, (byte) 9);
                        wceVar.R0(objO0);
                    }
                    wce wceVar3 = wceVar;
                    elvVar.N(tfgVarC0, i6, (Function1) objO0, null, false, false, false, null, wceVar3, 0, 248);
                    wceVar = wceVar3;
                }
                wceVar.w(z5);
                wceVar.w(true);
                o7lVar2 = l7lVar2;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                o7lVar2 = o7lVar;
            }
            wce wceVar4 = wceVar;
            z4 = z2;
            f6sVarE = wceVar4.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bbb((byte) 2, i, i2, o7lVar2, habVar, function2, z4);
            }
        }
        i4 = i3 | 3456;
        z2 = z;
        if ((i4 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar2.t0(i4 & 1, z3)) {
            if (i5 != 0) {
                z2 = true;
            }
            zfx.b.getClass();
            x05 x05VarA2 = v05.a(new j42(y29.E, true, new b31((byte) 25)), jy9.o, wceVar2, 0);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            l7lVar = l7l.b;
            o7l o7lVarF2 = e78.F(wceVar2, l7lVar);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, x05VarA2, ik5.g);
            h7z.f(wceVar2, q2qVarP2, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF2, ik5.d);
            if (z2) {
                wceVar2.F0(-1885482882);
                l7lVar2 = l7lVar;
                z5 = false;
                vlf.u.y(habVar.b, null, null, l29.d, riy.Size300, null, null, 0, 0, null, wceVar2, 24576, 0, 998);
                wceVar = wceVar2;
                wceVar.w(false);
            } else {
                wceVar = wceVar2;
                z5 = false;
                l7lVar2 = l7lVar;
                wceVar.F0(-1885264735);
                wceVar.w(false);
            }
            wceVar.F0(493375488);
            while (r19.hasNext()) {
                owt owtVar2 = qdv.a;
                elv elvVar2 = elv.q;
                List list2 = rdvVar.b;
                arrayList = new ArrayList(jz4.q(10, list2));
                it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(new mbv((cpy) it.next()));
                }
                tfg tfgVarC1 = isg.c0(arrayList);
                int i7 = rdvVar.c;
                if ((i4 & SyslogConstants.LOG_ALERT) == 32) {
                    z6 = true;
                } else {
                    z6 = z5;
                }
                zH = z6 | wceVar.h(rdvVar);
                objO0 = wceVar.o0();
                if (zH) {
                    objO0 = new b6a(function2, rdvVar, (byte) 9);
                    wceVar.R0(objO0);
                } else {
                    objO0 = new b6a(function2, rdvVar, (byte) 9);
                    wceVar.R0(objO0);
                }
                wce wceVar5 = wceVar;
                elvVar2.N(tfgVarC1, i7, (Function1) objO0, null, false, false, false, null, wceVar5, 0, 248);
                wceVar = wceVar5;
            }
            wceVar.w(z5);
            wceVar.w(true);
            o7lVar2 = l7lVar2;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        wce wceVar6 = wceVar;
        z4 = z2;
        f6sVarE = wceVar6.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bbb((byte) 2, i, i2, o7lVar2, habVar, function2, z4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:54:0x013d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0140  */
    /* JADX WARN: Code duplicated, block: B:58:0x014b  */
    /* JADX WARN: Code duplicated, block: B:59:0x014d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0153  */
    /* JADX WARN: Code duplicated, block: B:67:0x0161  */
    /* JADX WARN: Code duplicated, block: B:69:0x018d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0198  */
    /* JADX WARN: Code duplicated, block: B:74:? A[RETURN, SYNTHETIC] */
    public static final void h(int i, int i2, rk5 rk5Var, o7l o7lVar, cpy cpyVar, Function0 function0, boolean z) {
        int i3;
        cpy cpyVar2;
        boolean z2;
        wce wceVar;
        cpy cpyVar3;
        f6s f6sVarE;
        cpy cpyVar4;
        vuh vuhVar;
        cpy cpyVarF;
        boolean z3;
        float f;
        boolean z4;
        boolean z5;
        Object objO0;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1995105292);
        if ((i & 6) == 0) {
            i3 = (wceVar2.i(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                cpyVar2 = cpyVar;
                i3 |= wceVar2.h(cpyVar2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (wceVar2.t0(i3 & 1, z2)) {
                if (i4 != 0) {
                    cpyVar4 = null;
                } else {
                    cpyVar4 = cpyVar2;
                }
                o7l o7lVarE = phw.e(o7lVar, 1.0f);
                zfx.b.getClass();
                o7l o7lVarJ0 = ut3.J0(o7lVarE, 0.0f, 0.0f, 0.0f, y29.G, 7);
                idu iduVarA = hdu.a(al6.h, jy9.m, wceVar2, 54);
                int iHashCode = Long.hashCode(wceVar2.T);
                q2q q2qVarP = wceVar2.p();
                o7l o7lVarF = e78.F(wceVar2, o7lVarJ0);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA, ik5.g);
                h7z.f(wceVar2, q2qVarP, ik5.f);
                h7z.b(wceVar2, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar2, ik5.k);
                h7z.f(wceVar2, o7lVarF, ik5.d);
                vlf vlfVar = vlf.u;
                if (cpyVar4 == null) {
                    wceVar2.F0(1103651814);
                    cpyVarF = dpy.f(uq50.d0(wceVar2, R.string.explore_filter_header_title));
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(1103651535);
                    wceVar2.w(false);
                    cpyVarF = cpyVar4;
                }
                z3 = false;
                vlfVar.y(cpyVarF, null, null, l29.d, riy.Size300, null, null, 0, 0, null, wceVar2, 24576, 0, 998);
                jy9 jy9Var = jy9.r;
                apy apyVarF = dpy.f(uq50.d0(wceVar2, R.string.explore_filter_clear));
                xp3 xp3Var = xp3.MEDIUM;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                o7l o7lVarK = a930.k(l7l.b, f);
                if ((i3 & 14) == 4) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if ((i3 & SyslogConstants.LOG_ALERT) == 32) {
                    z3 = true;
                }
                z5 = z4 | z3;
                objO0 = wceVar2.o0();
                if (z5 || objO0 == qk5.a) {
                    objO0 = new qu5(z, function0, (byte) 3);
                    wceVar2.R0(objO0);
                }
                jy9Var.y(apyVarF, null, (Function0) objO0, o7lVarK, xp3Var, false, false, null, null, 0, 0, wceVar2, 24624, 4064);
                wceVar = wceVar2;
                wceVar.w(true);
                cpyVar3 = cpyVar4;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                cpyVar3 = cpyVar2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new gk3(i, i2, o7lVar, cpyVar3, function0, z);
            }
        }
        i3 |= 3072;
        cpyVar2 = cpyVar;
        if ((i3 & 1171) != 1170) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (wceVar2.t0(i3 & 1, z2)) {
            if (i4 != 0) {
                cpyVar4 = null;
            } else {
                cpyVar4 = cpyVar2;
            }
            o7l o7lVarE2 = phw.e(o7lVar, 1.0f);
            zfx.b.getClass();
            o7l o7lVarJ1 = ut3.J0(o7lVarE2, 0.0f, 0.0f, 0.0f, y29.G, 7);
            idu iduVarA2 = hdu.a(al6.h, jy9.m, wceVar2, 54);
            int iHashCode2 = Long.hashCode(wceVar2.T);
            q2q q2qVarP2 = wceVar2.p();
            o7l o7lVarF2 = e78.F(wceVar2, o7lVarJ1);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA2, ik5.g);
            h7z.f(wceVar2, q2qVarP2, ik5.f);
            h7z.b(wceVar2, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar2, ik5.k);
            h7z.f(wceVar2, o7lVarF2, ik5.d);
            vlf vlfVar2 = vlf.u;
            if (cpyVar4 == null) {
                wceVar2.F0(1103651814);
                cpyVarF = dpy.f(uq50.d0(wceVar2, R.string.explore_filter_header_title));
                wceVar2.w(false);
            } else {
                wceVar2.F0(1103651535);
                wceVar2.w(false);
                cpyVarF = cpyVar4;
            }
            z3 = false;
            vlfVar2.y(cpyVarF, null, null, l29.d, riy.Size300, null, null, 0, 0, null, wceVar2, 24576, 0, 998);
            jy9 jy9Var2 = jy9.r;
            apy apyVarF2 = dpy.f(uq50.d0(wceVar2, R.string.explore_filter_clear));
            xp3 xp3Var2 = xp3.MEDIUM;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            o7l o7lVarK2 = a930.k(l7l.b, f);
            if ((i3 & 14) == 4) {
                z4 = true;
            } else {
                z4 = false;
            }
            if ((i3 & SyslogConstants.LOG_ALERT) == 32) {
                z3 = true;
            }
            z5 = z4 | z3;
            objO0 = wceVar2.o0();
            if (z5) {
                objO0 = new qu5(z, function0, (byte) 3);
                wceVar2.R0(objO0);
            } else {
                objO0 = new qu5(z, function0, (byte) 3);
                wceVar2.R0(objO0);
            }
            jy9Var2.y(apyVarF2, null, (Function0) objO0, o7lVarK2, xp3Var2, false, false, null, null, 0, 0, wceVar2, 24624, 4064);
            wceVar = wceVar2;
            wceVar.w(true);
            cpyVar3 = cpyVar4;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            cpyVar3 = cpyVar2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new gk3(i, i2, o7lVar, cpyVar3, function0, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0065 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:50:0x012d  */
    /* JADX WARN: Code duplicated, block: B:51:0x0131  */
    /* JADX WARN: Code duplicated, block: B:54:0x017a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0184  */
    /* JADX WARN: Code duplicated, block: B:57:0x0187  */
    /* JADX WARN: Code duplicated, block: B:59:0x0192  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:68:0x020a  */
    /* JADX WARN: Code duplicated, block: B:69:0x022a  */
    /* JADX WARN: Code duplicated, block: B:72:0x025a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0264  */
    /* JADX WARN: Code duplicated, block: B:75:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:78:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    public static final void i(iab iabVar, Function1 function1, Function1 function2, o7l o7lVar, boolean z, rk5 rk5Var, int i, int i2) {
        boolean z2;
        boolean z3;
        o7l o7lVar2;
        boolean z4;
        f6s f6sVarE;
        l7l l7lVar;
        vuh vuhVar;
        wa1 wa1Var;
        wa1 wa1Var2;
        wa1 wa1Var3;
        qa0 qa0Var;
        wa1 wa1Var4;
        i42 i42Var;
        boolean z5;
        ja3 ja3Var;
        wa1 wa1Var5;
        wa1 wa1Var6;
        l7l l7lVar2;
        boolean z6;
        l7l l7lVar3;
        l7l l7lVar4;
        uiy uiyVar;
        wce wceVar;
        cpy cpyVar;
        i1r i1rVar;
        m1r m1rVarA;
        iab iabVar2 = iabVar;
        vlf vlfVar = vlf.u;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1019743237);
        int i3 = (wceVar2.h(iabVar2) ? 4 : 2) | i | (wceVar2.j(function1) ? 32 : 16) | (wceVar2.j(function2) ? 256 : 128);
        int i4 = i3 | 3072;
        int i5 = i2 & 16;
        if (i5 == 0) {
            if ((i & 24576) == 0) {
                z2 = z;
                i4 |= wceVar2.i(z2) ? 16384 : 8192;
            }
            if ((i4 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar2.t0(i4 & 1, z3)) {
                if (i5 != 0) {
                    z2 = true;
                }
                x05 x05VarA = v05.a(al6.d, jy9.o, wceVar2, 0);
                int iHashCode = Long.hashCode(wceVar2.T);
                q2q q2qVarP = wceVar2.p();
                l7lVar = l7l.b;
                o7l o7lVarF = e78.F(wceVar2, l7lVar);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                wa1Var = ik5.g;
                h7z.f(wceVar2, x05VarA, wa1Var);
                wa1Var2 = ik5.f;
                h7z.f(wceVar2, q2qVarP, wa1Var2);
                Integer numValueOf = Integer.valueOf(iHashCode);
                wa1Var3 = ik5.j;
                h7z.b(wceVar2, numValueOf, wa1Var3);
                qa0Var = ik5.k;
                h7z.e(wceVar2, qa0Var);
                wa1Var4 = ik5.d;
                h7z.f(wceVar2, o7lVarF, wa1Var4);
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                if (z2) {
                    i42Var = al6.h;
                } else {
                    i42Var = al6.c;
                }
                z5 = z2;
                i42 i42Var2 = i42Var;
                ja3Var = jy9.m;
                idu iduVarA = hdu.a(i42Var2, ja3Var, wceVar2, 48);
                int i6 = i4;
                int iHashCode2 = Long.hashCode(wceVar2.T);
                q2q q2qVarP2 = wceVar2.p();
                o7l o7lVarF2 = e78.F(wceVar2, o7lVarE);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA, wa1Var);
                h7z.f(wceVar2, q2qVarP2, wa1Var2);
                u.A(iHashCode2, wceVar2, wa1Var3, wceVar2, qa0Var);
                h7z.f(wceVar2, o7lVarF2, wa1Var4);
                if (z5) {
                    wceVar2.F0(-761312082);
                    zfx.b.getClass();
                    idu iduVarA2 = hdu.a(new j42(y29.C, true, new b31((byte) 25)), ja3Var, wceVar2, 48);
                    int iHashCode3 = Long.hashCode(wceVar2.T);
                    q2q q2qVarP3 = wceVar2.p();
                    o7l o7lVarF3 = e78.F(wceVar2, l7lVar);
                    wceVar2.J0();
                    if (wceVar2.S) {
                        wceVar2.o(vuhVar);
                    } else {
                        wceVar2.U0();
                    }
                    h7z.f(wceVar2, iduVarA2, wa1Var);
                    h7z.f(wceVar2, q2qVarP3, wa1Var2);
                    u.A(iHashCode3, wceVar2, wa1Var3, wceVar2, qa0Var);
                    h7z.f(wceVar2, o7lVarF3, wa1Var4);
                    iabVar2 = iabVar;
                    wa1Var5 = wa1Var3;
                    wa1Var6 = wa1Var4;
                    z6 = false;
                    l7lVar2 = l7lVar;
                    vlfVar.y(iabVar2.b, null, null, l29.d, riy.Size300, null, null, 0, 0, null, wceVar2, 24576, 0, 998);
                    wceVar2 = wceVar2;
                    i1rVar = iabVar2.h;
                    if (i1rVar != null) {
                        i1r.Companion.getClass();
                        m1rVarA = h1r.a(i1rVar);
                    } else {
                        m1rVarA = null;
                    }
                    if (m1rVarA == null) {
                        wceVar2.F0(214871467);
                        wceVar2.w(false);
                    } else {
                        wceVar2.F0(422573334);
                        m1rVarA.c(j1r.Small, wceVar2, 6);
                        wceVar2.w(false);
                        Unit unit = Unit.a;
                    }
                    wceVar2.w(true);
                    wceVar2.w(false);
                } else {
                    wa1Var5 = wa1Var3;
                    wa1Var6 = wa1Var4;
                    l7lVar2 = l7lVar;
                    z6 = false;
                    wceVar2.F0(-760678783);
                    wceVar2.w(false);
                }
                zfx.b.getClass();
                idu iduVarA3 = hdu.a(new j42(y29.C, true, new b31((byte) 25)), ja3Var, wceVar2, 48);
                int iHashCode4 = Long.hashCode(wceVar2.T);
                q2q q2qVarP4 = wceVar2.p();
                l7lVar3 = l7lVar2;
                o7l o7lVarF4 = e78.F(wceVar2, l7lVar3);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA3, wa1Var);
                h7z.f(wceVar2, q2qVarP4, wa1Var2);
                u.A(iHashCode4, wceVar2, wa1Var5, wceVar2, qa0Var);
                h7z.f(wceVar2, o7lVarF4, wa1Var6);
                if (iabVar2.i) {
                    wceVar2.F0(-684379557);
                    ofj ofjVar = ofj.p;
                    mx8 mx8Var = mx8.a;
                    l7lVar4 = l7lVar3;
                    ofjVar.h(ex8.w, null, null, m8g.Small, null, wceVar2, 3120, 20);
                    wceVar2.w(z6);
                } else {
                    l7lVar4 = l7lVar3;
                    wceVar2.F0(-684167579);
                    wceVar2.w(z6);
                }
                cpy cpyVar2 = iabVar2.d;
                uiyVar = uiy.Size200;
                wce wceVar3 = wceVar2;
                vlfVar.I(cpyVar2, null, null, null, uiyVar, 0, 0, null, null, null, wceVar3, 24576, 0, 1006);
                wceVar = wceVar3;
                wceVar.w(true);
                wceVar.w(true);
                cpyVar = iabVar2.c;
                if (cpyVar == null) {
                    wceVar.F0(344274824);
                    wceVar.w(z6);
                } else {
                    wceVar.F0(344274825);
                    vlfVar.I(cpyVar, null, null, null, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                    wceVar = wceVar;
                    Unit unit2 = Unit.a;
                    wceVar.w(z6);
                }
                wceVar.A0(1673679946, Integer.valueOf(iabVar2.j));
                wce wceVar4 = wceVar;
                elv.r.K(iabVar2.e, iabVar2.f, iabVar2.g, function1, ut3.H0(l7lVar4, 2.0f, 0.0f, 2), function2, wceVar4, ((i6 << 9) & 57344) | 199680 | ((i6 << 12) & 3670016), 0);
                wceVar2 = wceVar4;
                wceVar2.w(z6);
                wceVar2.w(true);
                z4 = z5;
                o7lVar2 = l7lVar4;
            } else {
                wceVar2.w0();
                o7lVar2 = o7lVar;
                z4 = z2;
            }
            f6sVarE = wceVar2.E();
            if (f6sVarE != null) {
                f6sVarE.d = new abb(iabVar2, function1, function2, o7lVar2, z4, i, i2, (byte) 0);
            }
        }
        i4 = i3 | 27648;
        z2 = z;
        if ((i4 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar2.t0(i4 & 1, z3)) {
            if (i5 != 0) {
                z2 = true;
            }
            x05 x05VarA2 = v05.a(al6.d, jy9.o, wceVar2, 0);
            int iHashCode5 = Long.hashCode(wceVar2.T);
            q2q q2qVarP5 = wceVar2.p();
            l7lVar = l7l.b;
            o7l o7lVarF5 = e78.F(wceVar2, l7lVar);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            wa1Var = ik5.g;
            h7z.f(wceVar2, x05VarA2, wa1Var);
            wa1Var2 = ik5.f;
            h7z.f(wceVar2, q2qVarP5, wa1Var2);
            Integer numValueOf2 = Integer.valueOf(iHashCode5);
            wa1Var3 = ik5.j;
            h7z.b(wceVar2, numValueOf2, wa1Var3);
            qa0Var = ik5.k;
            h7z.e(wceVar2, qa0Var);
            wa1Var4 = ik5.d;
            h7z.f(wceVar2, o7lVarF5, wa1Var4);
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            if (z2) {
                i42Var = al6.h;
            } else {
                i42Var = al6.c;
            }
            z5 = z2;
            i42 i42Var3 = i42Var;
            ja3Var = jy9.m;
            idu iduVarA4 = hdu.a(i42Var3, ja3Var, wceVar2, 48);
            int i7 = i4;
            int iHashCode6 = Long.hashCode(wceVar2.T);
            q2q q2qVarP6 = wceVar2.p();
            o7l o7lVarF6 = e78.F(wceVar2, o7lVarE2);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA4, wa1Var);
            h7z.f(wceVar2, q2qVarP6, wa1Var2);
            u.A(iHashCode6, wceVar2, wa1Var3, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF6, wa1Var4);
            if (z5) {
                wceVar2.F0(-761312082);
                zfx.b.getClass();
                idu iduVarA5 = hdu.a(new j42(y29.C, true, new b31((byte) 25)), ja3Var, wceVar2, 48);
                int iHashCode7 = Long.hashCode(wceVar2.T);
                q2q q2qVarP7 = wceVar2.p();
                o7l o7lVarF7 = e78.F(wceVar2, l7lVar);
                wceVar2.J0();
                if (wceVar2.S) {
                    wceVar2.o(vuhVar);
                } else {
                    wceVar2.U0();
                }
                h7z.f(wceVar2, iduVarA5, wa1Var);
                h7z.f(wceVar2, q2qVarP7, wa1Var2);
                u.A(iHashCode7, wceVar2, wa1Var3, wceVar2, qa0Var);
                h7z.f(wceVar2, o7lVarF7, wa1Var4);
                iabVar2 = iabVar;
                wa1Var5 = wa1Var3;
                wa1Var6 = wa1Var4;
                z6 = false;
                l7lVar2 = l7lVar;
                vlfVar.y(iabVar2.b, null, null, l29.d, riy.Size300, null, null, 0, 0, null, wceVar2, 24576, 0, 998);
                wceVar2 = wceVar2;
                i1rVar = iabVar2.h;
                if (i1rVar != null) {
                    i1r.Companion.getClass();
                    m1rVarA = h1r.a(i1rVar);
                } else {
                    m1rVarA = null;
                }
                if (m1rVarA == null) {
                    wceVar2.F0(214871467);
                    wceVar2.w(false);
                } else {
                    wceVar2.F0(422573334);
                    m1rVarA.c(j1r.Small, wceVar2, 6);
                    wceVar2.w(false);
                    Unit unit3 = Unit.a;
                }
                wceVar2.w(true);
                wceVar2.w(false);
            } else {
                wa1Var5 = wa1Var3;
                wa1Var6 = wa1Var4;
                l7lVar2 = l7lVar;
                z6 = false;
                wceVar2.F0(-760678783);
                wceVar2.w(false);
            }
            zfx.b.getClass();
            idu iduVarA6 = hdu.a(new j42(y29.C, true, new b31((byte) 25)), ja3Var, wceVar2, 48);
            int iHashCode8 = Long.hashCode(wceVar2.T);
            q2q q2qVarP8 = wceVar2.p();
            l7lVar3 = l7lVar2;
            o7l o7lVarF8 = e78.F(wceVar2, l7lVar3);
            wceVar2.J0();
            if (wceVar2.S) {
                wceVar2.o(vuhVar);
            } else {
                wceVar2.U0();
            }
            h7z.f(wceVar2, iduVarA6, wa1Var);
            h7z.f(wceVar2, q2qVarP8, wa1Var2);
            u.A(iHashCode8, wceVar2, wa1Var5, wceVar2, qa0Var);
            h7z.f(wceVar2, o7lVarF8, wa1Var6);
            if (iabVar2.i) {
                wceVar2.F0(-684379557);
                ofj ofjVar2 = ofj.p;
                mx8 mx8Var2 = mx8.a;
                l7lVar4 = l7lVar3;
                ofjVar2.h(ex8.w, null, null, m8g.Small, null, wceVar2, 3120, 20);
                wceVar2.w(z6);
            } else {
                l7lVar4 = l7lVar3;
                wceVar2.F0(-684167579);
                wceVar2.w(z6);
            }
            cpy cpyVar3 = iabVar2.d;
            uiyVar = uiy.Size200;
            wce wceVar5 = wceVar2;
            vlfVar.I(cpyVar3, null, null, null, uiyVar, 0, 0, null, null, null, wceVar5, 24576, 0, 1006);
            wceVar = wceVar5;
            wceVar.w(true);
            wceVar.w(true);
            cpyVar = iabVar2.c;
            if (cpyVar == null) {
                wceVar.F0(344274824);
                wceVar.w(z6);
            } else {
                wceVar.F0(344274825);
                vlfVar.I(cpyVar, null, null, null, uiyVar, 0, 0, null, null, null, wceVar, 24576, 0, 1006);
                wceVar = wceVar;
                Unit unit4 = Unit.a;
                wceVar.w(z6);
            }
            wceVar.A0(1673679946, Integer.valueOf(iabVar2.j));
            wce wceVar6 = wceVar;
            elv.r.K(iabVar2.e, iabVar2.f, iabVar2.g, function1, ut3.H0(l7lVar4, 2.0f, 0.0f, 2), function2, wceVar6, ((i7 << 9) & 57344) | 199680 | ((i7 << 12) & 3670016), 0);
            wceVar2 = wceVar6;
            wceVar2.w(z6);
            wceVar2.w(true);
            z4 = z5;
            o7lVar2 = l7lVar4;
        } else {
            wceVar2.w0();
            o7lVar2 = o7lVar;
            z4 = z2;
        }
        f6sVarE = wceVar2.E();
        if (f6sVarE != null) {
            f6sVarE.d = new abb(iabVar2, function1, function2, o7lVar2, z4, i, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    /* JADX WARN: Code duplicated, block: B:24:0x004d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0056 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x0087  */
    /* JADX WARN: Code duplicated, block: B:32:0x008b  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:43:0x0103  */
    /* JADX WARN: Code duplicated, block: B:48:0x010f  */
    /* JADX WARN: Code duplicated, block: B:51:0x012a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0136  */
    /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
    public static final void j(jab jabVar, Function1 function1, o7l o7lVar, boolean z, rk5 rk5Var, int i, int i2) {
        boolean z2;
        boolean z3;
        o7l o7lVar2;
        boolean z4;
        f6s f6sVarE;
        l7l l7lVar;
        vuh vuhVar;
        l7l l7lVar2;
        boolean z5;
        boolean z6;
        boolean z7;
        Object objO0;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(488613892);
        int i3 = (wceVar.h(jabVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        int i4 = i3 | 384;
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i4 |= wceVar.i(z2) ? 2048 : 1024;
            }
            if ((i4 & 1171) != 1170) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (wceVar.t0(i4 & 1, z3)) {
                if (i5 != 0) {
                    z2 = true;
                }
                l7lVar = l7l.b;
                o7l o7lVarE = phw.e(l7lVar, 1.0f);
                idu iduVarA = hdu.a(al6.h, jy9.m, wceVar, 54);
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF = e78.F(wceVar, o7lVarE);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, iduVarA, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF, ik5.d);
                if (z2) {
                    wceVar.F0(-1272677825);
                    vlf vlfVar = vlf.u;
                    bpy bpyVar = jabVar.b;
                    mx8 mx8Var = zfx.a;
                    l7lVar2 = l7lVar;
                    z5 = false;
                    vlfVar.y(bpyVar, null, null, l29.d, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 998);
                    wceVar = wceVar;
                    wceVar.w(false);
                } else {
                    l7lVar2 = l7lVar;
                    z5 = false;
                    wceVar.F0(-1272459678);
                    wceVar.w(false);
                }
                evg evgVar = evg.t;
                boolean z8 = jabVar.c;
                if ((i4 & SyslogConstants.LOG_ALERT) == 32) {
                    z6 = true;
                } else {
                    z6 = z5;
                }
                if ((i4 & 14) == 4) {
                    z5 = true;
                }
                z7 = z5 | z6;
                objO0 = wceVar.o0();
                if (z7 || objO0 == qk5.a) {
                    objO0 = new b6a(function1, jabVar, (byte) 8);
                    wceVar.R0(objO0);
                }
                evgVar.j(z8, (Function1) objO0, null, wceVar, 0, 4);
                wceVar.w(true);
                o7lVar2 = l7lVar2;
            } else {
                wceVar.w0();
                o7lVar2 = o7lVar;
            }
            z4 = z2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new bbb((byte) 1, i, i2, o7lVar2, jabVar, function1, z4);
            }
        }
        i4 = i3 | 3456;
        z2 = z;
        if ((i4 & 1171) != 1170) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (wceVar.t0(i4 & 1, z3)) {
            if (i5 != 0) {
                z2 = true;
            }
            l7lVar = l7l.b;
            o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
            idu iduVarA2 = hdu.a(al6.h, jy9.m, wceVar, 54);
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF2 = e78.F(wceVar, o7lVarE2);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, iduVarA2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF2, ik5.d);
            if (z2) {
                wceVar.F0(-1272677825);
                vlf vlfVar2 = vlf.u;
                bpy bpyVar2 = jabVar.b;
                mx8 mx8Var2 = zfx.a;
                l7lVar2 = l7lVar;
                z5 = false;
                vlfVar2.y(bpyVar2, null, null, l29.d, riy.Size300, null, null, 0, 0, null, wceVar, 24576, 0, 998);
                wceVar = wceVar;
                wceVar.w(false);
            } else {
                l7lVar2 = l7lVar;
                z5 = false;
                wceVar.F0(-1272459678);
                wceVar.w(false);
            }
            evg evgVar2 = evg.t;
            boolean z9 = jabVar.c;
            if ((i4 & SyslogConstants.LOG_ALERT) == 32) {
                z6 = true;
            } else {
                z6 = z5;
            }
            if ((i4 & 14) == 4) {
                z5 = true;
            }
            z7 = z5 | z6;
            objO0 = wceVar.o0();
            if (z7) {
                objO0 = new b6a(function1, jabVar, (byte) 8);
                wceVar.R0(objO0);
            } else {
                objO0 = new b6a(function1, jabVar, (byte) 8);
                wceVar.R0(objO0);
            }
            evgVar2.j(z9, (Function1) objO0, null, wceVar, 0, 4);
            wceVar.w(true);
            o7lVar2 = l7lVar2;
        } else {
            wceVar.w0();
            o7lVar2 = o7lVar;
        }
        z4 = z2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bbb((byte) 1, i, i2, o7lVar2, jabVar, function1, z4);
        }
    }

    public static final void k(final tfg tfgVar, final Integer num, final uab uabVar, rk5 rk5Var, final int i) {
        int i2;
        f6s f6sVarE;
        Function2 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-2103233459);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(num) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? wceVar.h(uabVar) : wceVar.j(uabVar) ? 256 : 128;
        }
        int i3 = i & 3072;
        l7l l7lVar = l7l.b;
        if (i3 == 0) {
            i2 |= wceVar.h(l7lVar) ? 2048 : 1024;
        }
        int i4 = i2;
        boolean z = true;
        if (wceVar.t0(i4 & 1, (i4 & 1171) != 1170)) {
            if (tfgVar.b.isEmpty()) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b2 = 0;
                function2 = new Function2() { // from class: zab
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b3 = b2;
                        int i5 = i;
                        uab uabVar2 = uabVar;
                        Integer num2 = num;
                        tfg tfgVar2 = tfgVar;
                        rk5 rk5Var2 = (rk5) obj;
                        ((Integer) obj2).getClass();
                        switch (b3) {
                            case 0:
                                hbb.k(tfgVar2, num2, uabVar2, rk5Var2, p45.i0(i5 | 1));
                                break;
                            default:
                                hbb.k(tfgVar2, num2, uabVar2, rk5Var2, p45.i0(i5 | 1));
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                j39 j39Var = (j39) wceVar.n(lm5.h);
                WeakHashMap weakHashMap = p530.x;
                float fA = uq50.j(wsy.a(wceVar).e, wceVar).a();
                zfx.b.getClass();
                float f = y29.D + 4.0f + y29.E;
                boolean z2 = ((i4 & 14) == 4) | ((i4 & SyslogConstants.LOG_ALERT) == 32);
                if ((i4 & 896) != 256 && ((i4 & 512) == 0 || !wceVar.j(uabVar))) {
                    z = false;
                }
                boolean zH = z2 | z | wceVar.h(j39Var) | wceVar.e(f) | wceVar.e(fA);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    co3 co3Var = new co3(j39Var, f, fA, tfgVar, num, uabVar);
                    wceVar.R0(co3Var);
                    objO0 = co3Var;
                }
                jq6.k(l7lVar, (Function2) objO0, wceVar, (i4 >> 9) & 14, 0);
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b3 = 1;
            function2 = new Function2() { // from class: zab
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = b3;
                    int i5 = i;
                    uab uabVar2 = uabVar;
                    Integer num2 = num;
                    tfg tfgVar2 = tfgVar;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            hbb.k(tfgVar2, num2, uabVar2, rk5Var2, p45.i0(i5 | 1));
                            break;
                        default:
                            hbb.k(tfgVar2, num2, uabVar2, rk5Var2, p45.i0(i5 | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v2, types: [wce] */
    /* JADX WARN: Type inference failed for: r0v8, types: [wce] */
    /* JADX WARN: Type inference failed for: r0v9, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r3v25, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r3v33, types: [wce] */
    /* JADX WARN: Type inference failed for: r3v35, types: [wce] */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44, types: [wce] */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r7v13, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v18, types: [wce] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v29, types: [rk5] */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v41, types: [rk5, wce] */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v44 */
    /* JADX WARN: Type inference failed for: r8v45 */
    /* JADX WARN: Type inference failed for: r8v46 */
    /* JADX WARN: Type inference failed for: r8v48 */
    /* JADX WARN: Type inference failed for: r8v5, types: [int] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    public static final void l(tfg tfgVar, Integer num, uab uabVar, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        int i3;
        o7l o7lVar3;
        ?? r0;
        int i4;
        pk5 pk5Var;
        ?? r12;
        Object z7bVar;
        ?? r1;
        ?? r3;
        ?? r7;
        uab uabVar2;
        char c;
        char c2;
        uab uabVar3 = uabVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-402483742);
        int i5 = i | (wceVar.h(tfgVar) ? 4 : 2) | (wceVar.h(num) ? 32 : 16) | (wceVar.h(uabVar3) ? 256 : 128);
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 = i5 | 3072;
            o7lVar2 = o7lVar;
        } else {
            o7lVar2 = o7lVar;
            i3 = i5 | (wceVar.h(o7lVar2) ? 2048 : 1024);
        }
        int i7 = i3;
        if (wceVar.t0(i7 & 1, (i7 & 1171) != 1170)) {
            l7l l7lVar = l7l.b;
            o7l o7lVar4 = i6 != 0 ? l7lVar : o7lVar2;
            zfx.b.getClass();
            float f = y29.G;
            o7l o7lVarJ0 = ut3.J0(o7lVar4, f, 0.0f, f, 0.0f, 10);
            o7l o7lVar5 = o7lVar4;
            x05 x05VarA = v05.a(al6.d, jy9.o, wceVar, 0);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarJ0);
            jk5.j0.getClass();
            vuh vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, x05VarA, ik5.g);
            h7z.f(wceVar, q2qVarP, ik5.f);
            h7z.b(wceVar, Integer.valueOf(iHashCode), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF, ik5.d);
            int i8 = i7 & 896;
            boolean z = i8 == 256;
            Object objO0 = wceVar.o0();
            pk5 pk5Var2 = qk5.a;
            if (z || objO0 == pk5Var2) {
                i4 = i8;
                pk5Var = pk5Var2;
                r12 = 0;
                z7b z7bVar2 = new z7b(0, uabVar3, uab.class, "onClearFilters", "onClearFilters()V", 0, (byte) 6);
                wceVar.R0(z7bVar2);
                objO0 = z7bVar2;
            } else {
                i4 = i8;
                pk5Var = pk5Var2;
                r12 = 0;
            }
            Function0 function0 = (Function0) ((dfh) objO0);
            o7l o7lVarJ1 = ut3.J0(l7lVar, 0.0f, y29.E, 0.0f, 0.0f, 13);
            kab kabVar = (kab) CollectionsKt.firstOrNull(tfgVar);
            h(6, 0, wceVar, o7lVarJ1, kabVar != null ? kabVar.getTitle() : null, function0, true);
            wce wceVar2 = wceVar;
            wceVar2.F0(-1393430420);
            ?? r8 = r12;
            ?? r9 = wceVar2;
            for (Object obj : tfgVar.b) {
                int i9 = r8 + 1;
                if (r8 < 0) {
                    iz4.p();
                    throw null;
                }
                kab kabVar2 = (kab) obj;
                r9.A0(1345862046, kabVar2.a());
                if (kabVar2 instanceof fab) {
                    r9.F0(-1227892740);
                    fab fabVar = (fab) kabVar2;
                    int i10 = (r9.h(kabVar2) ? 1 : 0) | (i4 != 256 ? r12 : 1);
                    Object objO1 = r9.o0();
                    if (i10 != 0 || objO1 == pk5Var) {
                        objO1 = new dbb(uabVar3, kabVar2, r12);
                        r9.R0(objO1);
                    }
                    e(fabVar, (Function1) objO1, null, false, r9, 3072, 4);
                    r9.w(r12);
                    Unit unit = Unit.a;
                    r3 = r9;
                } else if (kabVar2 instanceof gab) {
                    r9.F0(-1227517082);
                    gab gabVar = (gab) kabVar2;
                    int i11 = (r9.h(kabVar2) ? 1 : 0) | (i4 != 256 ? r12 : 1);
                    Object objO2 = r9.o0();
                    if (i11 != 0 || objO2 == pk5Var) {
                        objO2 = new dbb(uabVar3, kabVar2, (byte) 1);
                        r9.R0(objO2);
                    }
                    Function1 function1 = (Function1) objO2;
                    int i12 = (r9.h(kabVar2) ? 1 : 0) | (i4 != 256 ? r12 : 1);
                    Object objO3 = r9.o0();
                    if (i12 != 0 || objO3 == pk5Var) {
                        c2 = 2;
                        objO3 = new dbb(uabVar3, kabVar2, (byte) 2);
                        r9.R0(objO3);
                    } else {
                        c2 = 2;
                    }
                    Function1 function2 = (Function1) objO3;
                    ?? r10 = r9;
                    f(gabVar, function1, function2, null, false, r10, 24576, 8);
                    r10.w(r12);
                    Unit unit2 = Unit.a;
                    uabVar3 = uabVar;
                    r3 = r10;
                } else {
                    if (kabVar2 instanceof iab) {
                        r9.F0(-1226965127);
                        iab iabVar = (iab) kabVar2;
                        int i13 = (r9.h(kabVar2) ? 1 : 0) | (i4 != 256 ? r12 : 1);
                        Object objO4 = r9.o0();
                        if (i13 != 0 || objO4 == pk5Var) {
                            uabVar2 = uabVar;
                            objO4 = new dbb(uabVar2, kabVar2, (byte) 3);
                            r9.R0(objO4);
                        } else {
                            uabVar2 = uabVar;
                        }
                        Function1 function3 = (Function1) objO4;
                        int i14 = (i4 != 256 ? r12 : 1) | (r9.h(kabVar2) ? 1 : 0);
                        Object objO5 = r9.o0();
                        if (i14 != 0 || objO5 == pk5Var) {
                            c = 4;
                            objO5 = new dbb(uabVar2, kabVar2, (byte) 4);
                            r9.R0(objO5);
                        } else {
                            c = 4;
                        }
                        ?? r11 = r9;
                        i(iabVar, function3, (Function1) objO5, null, false, r11, 24576, 8);
                        ?? r13 = r11;
                        r13.w(r12);
                        Unit unit3 = Unit.a;
                        uabVar3 = uabVar;
                        r7 = r13;
                    } else if (kabVar2 instanceof jab) {
                        r9.F0(-1226412521);
                        jab jabVar = (jab) kabVar2;
                        int i15 = (r9.h(kabVar2) ? 1 : 0) | (i4 != 256 ? r12 : 1);
                        Object objO6 = r9.o0();
                        if (i15 != 0 || objO6 == pk5Var) {
                            uabVar3 = uabVar;
                            objO6 = new dbb(uabVar3, kabVar2, (byte) 5);
                            r9.R0(objO6);
                        } else {
                            uabVar3 = uabVar;
                        }
                        j(jabVar, (Function1) objO6, null, false, r9, 3072, 4);
                        r9.w(r12);
                        Unit unit4 = Unit.a;
                        r7 = r9;
                    } else {
                        uabVar3 = uabVar;
                        if (!(kabVar2 instanceof hab)) {
                            throw yjx.p(r9, 1345863303, r12);
                        }
                        r9.F0(-1226031407);
                        hab habVar = (hab) kabVar2;
                        int i16 = (r9.h(kabVar2) ? 1 : 0) | (i4 != 256 ? r12 : 1);
                        Object objO7 = r9.o0();
                        if (i16 != 0 || objO7 == pk5Var) {
                            objO7 = new yab(uabVar3, kabVar2, (byte) 1);
                            r9.R0(objO7);
                        }
                        g(habVar, (Function2) objO7, null, false, r9, 3072, 4);
                        r3 = r9;
                        r3.w(r12);
                        Unit unit5 = Unit.a;
                    }
                    r3 = r7;
                }
                r3.w(r12);
                r9 = r3;
                r8 = i9;
            }
            ?? r4 = r9;
            r4.w(r12);
            zfx.b.getClass();
            e78.d(r4, phw.g(l7lVar, y29.G));
            ?? r14 = i4 != 256 ? r12 : 1;
            Object objO8 = r4.o0();
            if (r14 != 0 || objO8 == pk5Var) {
                ?? r2 = r4;
                z7bVar = new z7b(0, uabVar, uab.class, "onShowTrailsCtaClicked", "onShowTrailsCtaClicked()V", 0, (byte) 7);
                r2.R0(z7bVar);
                r1 = r2;
            } else {
                z7bVar = objO8;
                r1 = r4;
            }
            m(num, (Function0) ((dfh) z7bVar), new e0g(jy9.p), r1, (i7 >> 3) & 14);
            r1.w(true);
            o7lVar3 = o7lVar5;
            r0 = r1;
        } else {
            wceVar.w0();
            o7lVar3 = o7lVar2;
            r0 = wceVar;
        }
        f6s f6sVarE = r0.E();
        if (f6sVarE != null) {
            f6sVarE.d = new n49(tfgVar, num, uabVar, o7lVar3, i, i2);
        }
    }

    public static final void m(Integer num, Function0 function0, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        o7l o7lVar2;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1636814335);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(num) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.j(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            o7lVar2 = o7lVar;
            i2 |= wceVar2.h(o7lVar2) ? 256 : 128;
        } else {
            o7lVar2 = o7lVar;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
            Object objO0 = wceVar2.o0();
            if (objO0 == qk5.a) {
                objO0 = androidx.compose.runtime.b.d(Integer.valueOf(num != null ? num.intValue() : 0), vlf.t);
                wceVar2.R0(objO0);
            }
            uhl uhlVar = (uhl) objO0;
            if (num != null) {
                uhlVar.setValue(num);
            }
            jy9 jy9Var = jy9.r;
            apy apyVarF = dpy.f(uq50.c0(R.string.show_trails_with_count_no_parenthesis, new Object[]{Integer.valueOf(((Number) uhlVar.getValue()).intValue())}, wceVar2));
            apy apyVarF2 = dpy.f(uq50.c0(R.string.show_trails_with_count_no_parenthesis, new Object[]{Integer.valueOf(((Number) uhlVar.getValue()).intValue())}, wceVar2));
            boolean z = num == null;
            zfx.b.getClass();
            wceVar = wceVar2;
            jy9Var.E(apyVarF2, apyVarF, function0, ut3.J0(o7lVar2, 0.0f, 0.0f, 0.0f, y29.G, 7), null, false, z, null, null, 0, 0, wceVar, (i2 << 3) & 896, 4016);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new x0a((Object) num, (Object) function0, (Object) o7lVar, i, (byte) 3);
        }
    }
}
