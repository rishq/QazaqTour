package defpackage;

import androidx.compose.runtime.b;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.net.SyslogConstants;
import io.ktor.utils.io.ByteChannelKt;
import io.netty.channel.AdaptiveRecvByteBufAllocator;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class rjw {
    public static final o7l a = phw.i(phw.t(l7l.b, 144.0f, 0.0f, 2), 0.0f, 48.0f, 1);
    public static final j210 b = new j210(100, (ux9) null, 6);

    public static final void a(Function1 function1, pr4 pr4Var, or4 or4Var, uhl uhlVar, float f, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(357451524);
        int i2 = i | (wceVar.j(function1) ? 4 : 2) | (wceVar.h(pr4Var) ? 32 : 16) | (wceVar.h(or4Var) ? 256 : 128) | (wceVar.e(f) ? 16384 : 8192);
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            boolean z = ((i2 & 14) == 4) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((57344 & i2) == 16384) | ((i2 & 896) == 256);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                t03 t03Var = new t03(pr4Var, function1, f, uhlVar, or4Var);
                wceVar.R0(t03Var);
                objO0 = t03Var;
            }
            wceVar.l0((Function0) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new qqi(function1, pr4Var, or4Var, uhlVar, f, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x015b  */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00da  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:90:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x010c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:94:0x010e  */
    /* JADX WARN: Code duplicated, block: B:96:0x014a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0150  */
    public static final void b(final pr4 pr4Var, Function1 function1, o7l o7lVar, pr4 pr4Var2, final int i, Function0 function0, final qq8 qq8Var, rk5 rk5Var, int i2, int i3) {
        int i4;
        final pr4 pr4Var3;
        Function0 function2;
        boolean z;
        wce wceVar;
        Function0 function3;
        f6s f6sVarE;
        final Function0 function4;
        Object objO0;
        pk5 pk5Var;
        final lgl lglVar;
        Object objO1;
        final lgl lglVar2;
        boolean z2;
        Object objO2;
        int i5;
        pr4Var.getClass();
        function1.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(616797129);
        if ((i2 & 6) == 0) {
            i4 = (wceVar2.h(pr4Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= wceVar2.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= wceVar2.h(o7lVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= wceVar2.i(true) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            pr4Var3 = pr4Var2;
            i4 |= wceVar2.h(pr4Var3) ? 16384 : 8192;
        } else {
            pr4Var3 = pr4Var2;
        }
        if ((196608 & i2) == 0) {
            i4 |= wceVar2.f(i) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        int i6 = i3 & 64;
        if (i6 == 0) {
            if ((1572864 & i2) == 0) {
                function2 = function0;
                i4 |= wceVar2.j(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
            }
            if ((12582912 & i2) == 0) {
                if (wceVar2.h(qq8Var)) {
                    i5 = 8388608;
                } else {
                    i5 = 4194304;
                }
                i4 |= i5;
            }
            if ((4793491 & i4) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i4 & 1, z)) {
                wceVar2.y0();
                if ((i2 & 1) != 0 || wceVar2.R()) {
                    if (i6 != 0) {
                        function4 = null;
                    }
                    wceVar2.x();
                    objO0 = wceVar2.o0();
                    pk5Var = qk5.a;
                    if (objO0 == pk5Var) {
                        objO0 = u.d(wceVar2);
                    }
                    lglVar = (lgl) objO0;
                    objO1 = wceVar2.o0();
                    if (objO1 == pk5Var) {
                        objO1 = u.d(wceVar2);
                    }
                    lglVar2 = (lgl) objO1;
                    if (i < 0) {
                        k530.l("steps should be >= 0");
                        return;
                    }
                    final uhl uhlVarN0 = al6.N0(function1, wceVar2);
                    z2 = (i4 & 458752) == 131072;
                    objO2 = wceVar2.o0();
                    if (z2 || objO2 == pk5Var) {
                        objO2 = n(i);
                        wceVar2.R0(objO2);
                    }
                    final List list = (List) objO2;
                    bx9 bx9Var = lvg.a;
                    o7l o7lVarM = phw.m(o7lVar.d(q4l.c), 40.0f, 20.0f, 0.0f, 0.0f, 12);
                    Function0 function5 = function4;
                    gh5 gh5VarK = szr.K(-1606781409, wceVar2, new y3e() { // from class: djw
                        @Override // defpackage.y3e
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            Function0 function6;
                            uhl uhlVar;
                            pr4 pr4Var4;
                            ik3 ik3Var = (ik3) obj;
                            rk5 rk5Var2 = (rk5) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ik3Var.getClass();
                            if ((iIntValue & 6) == 0) {
                                iIntValue |= ((wce) rk5Var2).h(ik3Var) ? 4 : 2;
                            }
                            wce wceVar3 = (wce) rk5Var2;
                            if (wceVar3.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                                boolean z3 = wceVar3.n(lm5.n) == huh.Rtl;
                                float fH = b96.h(ik3Var.b);
                                bls blsVar = new bls();
                                bls blsVar2 = new bls();
                                j39 j39Var = (j39) wceVar3.n(lm5.h);
                                blsVar.b = fH - j39Var.x0(10.0f);
                                blsVar2.b = j39Var.x0(10.0f);
                                Object objO3 = wceVar3.o0();
                                pr4 pr4Var5 = pr4Var3;
                                pr4 pr4Var6 = pr4Var;
                                pk5 pk5Var2 = qk5.a;
                                if (objO3 == pk5Var2) {
                                    objO3 = b.a(rjw.c(pr4Var5, blsVar2, blsVar, ((Number) pr4Var6.f()).floatValue()));
                                    wceVar3.R0(objO3);
                                }
                                fqw fqwVar = (fqw) objO3;
                                Object objO4 = wceVar3.o0();
                                if (objO4 == pk5Var2) {
                                    objO4 = b.a(rjw.c(pr4Var5, blsVar2, blsVar, ((Number) pr4Var6.l()).floatValue()));
                                    wceVar3.R0(objO4);
                                }
                                fqw fqwVar2 = (fqw) objO4;
                                boolean zH = wceVar3.h(pr4Var5) | wceVar3.e(blsVar2.b) | wceVar3.e(blsVar.b);
                                Object objO5 = wceVar3.o0();
                                if (zH || objO5 == pk5Var2) {
                                    objO5 = new ejw(pr4Var5, blsVar2, blsVar, (byte) 0);
                                    wceVar3.R0(objO5);
                                }
                                rjw.a((Function1) ((dfh) objO5), pr4Var5, new or4(blsVar2.b, blsVar.b), fqwVar, ((Number) pr4Var6.f()).floatValue(), wceVar3, 3072);
                                boolean zH2 = wceVar3.h(pr4Var5) | wceVar3.e(blsVar2.b) | wceVar3.e(blsVar.b);
                                Object objO6 = wceVar3.o0();
                                if (zH2 || objO6 == pk5Var2) {
                                    objO6 = new ejw(pr4Var5, blsVar2, blsVar, (byte) 1);
                                    wceVar3.R0(objO6);
                                }
                                rjw.a((Function1) ((dfh) objO6), pr4Var5, new or4(blsVar2.b, blsVar.b), fqwVar2, ((Number) pr4Var6.l()).floatValue(), wceVar3, 3072);
                                Object objO7 = wceVar3.o0();
                                if (objO7 == pk5Var2) {
                                    objO7 = isg.y(h.b, wceVar3);
                                    wceVar3.R0(objO7);
                                }
                                to6 to6Var = (to6) objO7;
                                List list2 = list;
                                boolean zJ = wceVar3.j(list2) | wceVar3.e(blsVar2.b) | wceVar3.e(blsVar.b);
                                Function0 function7 = function4;
                                boolean zH3 = zJ | wceVar3.h(function7) | wceVar3.j(to6Var);
                                uhl uhlVar2 = uhlVarN0;
                                boolean zH4 = zH3 | wceVar3.h(uhlVar2) | wceVar3.h(pr4Var5);
                                Object objO8 = wceVar3.o0();
                                if (zH4 || objO8 == pk5Var2) {
                                    objO8 = new l4g(fqwVar, fqwVar2, list2, blsVar2, blsVar, function7, to6Var, uhlVar2, pr4Var5, (byte) 1);
                                    function6 = function7;
                                    uhlVar = uhlVar2;
                                    wceVar3.R0(objO8);
                                } else {
                                    function6 = function7;
                                    uhlVar = uhlVar2;
                                }
                                uhl uhlVarN1 = al6.N0((Function1) objO8, wceVar3);
                                boolean zH5 = wceVar3.h(pr4Var5) | wceVar3.e(blsVar2.b) | wceVar3.e(blsVar.b) | wceVar3.h(pr4Var6) | wceVar3.h(uhlVar);
                                Object objO9 = wceVar3.o0();
                                if (zH5 || objO9 == pk5Var2) {
                                    pr4Var4 = pr4Var6;
                                    objO9 = new yf((Object) fqwVar, (Object) fqwVar2, (Object) pr4Var4, (Object) blsVar2, (Object) blsVar, (Object) uhlVar, (Object) pr4Var5, (byte) 21);
                                    wceVar3.R0(objO9);
                                } else {
                                    pr4Var4 = pr4Var6;
                                }
                                uhl uhlVarN2 = al6.N0((Function2) objO9, wceVar3);
                                Float fValueOf = Float.valueOf(fH);
                                Boolean boolValueOf = Boolean.valueOf(z3);
                                lgl lglVar3 = lglVar;
                                lgl lglVar4 = lglVar2;
                                Object[] objArr = {lglVar3, lglVar4, fValueOf, boolValueOf, pr4Var5};
                                ojw ojwVar = new ojw(lglVar3, lglVar4, fqwVar, fqwVar2, uhlVarN2, z3, fH, uhlVarN1);
                                msq msqVar = owx.a;
                                mwx mwxVar = new mwx(null, null, objArr, ojwVar, 3);
                                float fC = ixr.c(((Number) pr4Var4.f()).floatValue(), ((Number) pr4Var5.f()).floatValue(), ((Number) pr4Var4.l()).floatValue());
                                float fC2 = ixr.c(((Number) pr4Var4.l()).floatValue(), ((Number) pr4Var4.f()).floatValue(), ((Number) pr4Var5.l()).floatValue());
                                float fJ = rjw.j(((Number) pr4Var5.f()).floatValue(), ((Number) pr4Var5.l()).floatValue(), fC);
                                float fJ2 = rjw.j(((Number) pr4Var5.f()).floatValue(), ((Number) pr4Var5.l()).floatValue(), fC2);
                                float f = i;
                                int iFloor = (int) Math.floor(f * fJ2);
                                int iFloor2 = (int) Math.floor((1.0f - fJ) * f);
                                boolean zH6 = wceVar3.h(uhlVar) | wceVar3.e(fC2);
                                Object objO10 = wceVar3.o0();
                                if (zH6 || objO10 == pk5Var2) {
                                    objO10 = new ng7(uhlVar, fC2, (byte) 1);
                                    wceVar3.R0(objO10);
                                }
                                Function1 function8 = (Function1) objO10;
                                or4 or4Var = new or4(((Number) pr4Var5.f()).floatValue(), fC2);
                                l7l l7lVar = l7l.b;
                                Function0 function9 = function6;
                                o7l o7lVarL = rjw.l(l7lVar, fC, function8, function9, or4Var, iFloor);
                                boolean zH7 = wceVar3.h(uhlVar) | wceVar3.e(fC);
                                Object objO11 = wceVar3.o0();
                                if (zH7 || objO11 == pk5Var2) {
                                    objO11 = new ng7(uhlVar, fC, (byte) 2);
                                    wceVar3.R0(objO11);
                                }
                                rjw.d(fJ, fJ2, list2, qq8Var, blsVar.b - blsVar2.b, lglVar3, lglVar4, o7lVarL, rjw.l(l7lVar, fC2, (Function1) objO11, function9, new or4(fC, ((Number) pr4Var5.l()).floatValue()), iFloor2), mwxVar, wceVar3, 14155776);
                            } else {
                                wceVar3.w0();
                            }
                            return Unit.a;
                        }
                    });
                    wceVar = wceVar2;
                    e250.c(o7lVarM, null, false, gh5VarK, wceVar, 3072, 6);
                    function3 = function5;
                } else {
                    wceVar2.w0();
                }
                function4 = function2;
                wceVar2.x();
                objO0 = wceVar2.o0();
                pk5Var = qk5.a;
                if (objO0 == pk5Var) {
                    objO0 = u.d(wceVar2);
                }
                lglVar = (lgl) objO0;
                objO1 = wceVar2.o0();
                if (objO1 == pk5Var) {
                    objO1 = u.d(wceVar2);
                }
                lglVar2 = (lgl) objO1;
                if (i < 0) {
                    k530.l("steps should be >= 0");
                    return;
                }
                final uhl uhlVarN1 = al6.N0(function1, wceVar2);
                if ((i4 & 458752) == 131072) {
                }
                objO2 = wceVar2.o0();
                if (z2) {
                    objO2 = n(i);
                    wceVar2.R0(objO2);
                } else {
                    objO2 = n(i);
                    wceVar2.R0(objO2);
                }
                final List list2 = (List) objO2;
                bx9 bx9Var2 = lvg.a;
                o7l o7lVarM2 = phw.m(o7lVar.d(q4l.c), 40.0f, 20.0f, 0.0f, 0.0f, 12);
                Function0 function6 = function4;
                gh5 gh5VarK2 = szr.K(-1606781409, wceVar2, new y3e() { // from class: djw
                    @Override // defpackage.y3e
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Function0 function7;
                        uhl uhlVar;
                        pr4 pr4Var4;
                        ik3 ik3Var = (ik3) obj;
                        rk5 rk5Var2 = (rk5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ik3Var.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= ((wce) rk5Var2).h(ik3Var) ? 4 : 2;
                        }
                        wce wceVar3 = (wce) rk5Var2;
                        if (wceVar3.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                            boolean z3 = wceVar3.n(lm5.n) == huh.Rtl;
                            float fH = b96.h(ik3Var.b);
                            bls blsVar = new bls();
                            bls blsVar2 = new bls();
                            j39 j39Var = (j39) wceVar3.n(lm5.h);
                            blsVar.b = fH - j39Var.x0(10.0f);
                            blsVar2.b = j39Var.x0(10.0f);
                            Object objO3 = wceVar3.o0();
                            pr4 pr4Var5 = pr4Var3;
                            pr4 pr4Var6 = pr4Var;
                            pk5 pk5Var2 = qk5.a;
                            if (objO3 == pk5Var2) {
                                objO3 = b.a(rjw.c(pr4Var5, blsVar2, blsVar, ((Number) pr4Var6.f()).floatValue()));
                                wceVar3.R0(objO3);
                            }
                            fqw fqwVar = (fqw) objO3;
                            Object objO4 = wceVar3.o0();
                            if (objO4 == pk5Var2) {
                                objO4 = b.a(rjw.c(pr4Var5, blsVar2, blsVar, ((Number) pr4Var6.l()).floatValue()));
                                wceVar3.R0(objO4);
                            }
                            fqw fqwVar2 = (fqw) objO4;
                            boolean zH = wceVar3.h(pr4Var5) | wceVar3.e(blsVar2.b) | wceVar3.e(blsVar.b);
                            Object objO5 = wceVar3.o0();
                            if (zH || objO5 == pk5Var2) {
                                objO5 = new ejw(pr4Var5, blsVar2, blsVar, (byte) 0);
                                wceVar3.R0(objO5);
                            }
                            rjw.a((Function1) ((dfh) objO5), pr4Var5, new or4(blsVar2.b, blsVar.b), fqwVar, ((Number) pr4Var6.f()).floatValue(), wceVar3, 3072);
                            boolean zH2 = wceVar3.h(pr4Var5) | wceVar3.e(blsVar2.b) | wceVar3.e(blsVar.b);
                            Object objO6 = wceVar3.o0();
                            if (zH2 || objO6 == pk5Var2) {
                                objO6 = new ejw(pr4Var5, blsVar2, blsVar, (byte) 1);
                                wceVar3.R0(objO6);
                            }
                            rjw.a((Function1) ((dfh) objO6), pr4Var5, new or4(blsVar2.b, blsVar.b), fqwVar2, ((Number) pr4Var6.l()).floatValue(), wceVar3, 3072);
                            Object objO7 = wceVar3.o0();
                            if (objO7 == pk5Var2) {
                                objO7 = isg.y(h.b, wceVar3);
                                wceVar3.R0(objO7);
                            }
                            to6 to6Var = (to6) objO7;
                            List list3 = list2;
                            boolean zJ = wceVar3.j(list3) | wceVar3.e(blsVar2.b) | wceVar3.e(blsVar.b);
                            Function0 function8 = function4;
                            boolean zH3 = zJ | wceVar3.h(function8) | wceVar3.j(to6Var);
                            uhl uhlVar2 = uhlVarN1;
                            boolean zH4 = zH3 | wceVar3.h(uhlVar2) | wceVar3.h(pr4Var5);
                            Object objO8 = wceVar3.o0();
                            if (zH4 || objO8 == pk5Var2) {
                                objO8 = new l4g(fqwVar, fqwVar2, list3, blsVar2, blsVar, function8, to6Var, uhlVar2, pr4Var5, (byte) 1);
                                function7 = function8;
                                uhlVar = uhlVar2;
                                wceVar3.R0(objO8);
                            } else {
                                function7 = function8;
                                uhlVar = uhlVar2;
                            }
                            uhl uhlVarN2 = al6.N0((Function1) objO8, wceVar3);
                            boolean zH5 = wceVar3.h(pr4Var5) | wceVar3.e(blsVar2.b) | wceVar3.e(blsVar.b) | wceVar3.h(pr4Var6) | wceVar3.h(uhlVar);
                            Object objO9 = wceVar3.o0();
                            if (zH5 || objO9 == pk5Var2) {
                                pr4Var4 = pr4Var6;
                                objO9 = new yf((Object) fqwVar, (Object) fqwVar2, (Object) pr4Var4, (Object) blsVar2, (Object) blsVar, (Object) uhlVar, (Object) pr4Var5, (byte) 21);
                                wceVar3.R0(objO9);
                            } else {
                                pr4Var4 = pr4Var6;
                            }
                            uhl uhlVarN3 = al6.N0((Function2) objO9, wceVar3);
                            Float fValueOf = Float.valueOf(fH);
                            Boolean boolValueOf = Boolean.valueOf(z3);
                            lgl lglVar3 = lglVar;
                            lgl lglVar4 = lglVar2;
                            Object[] objArr = {lglVar3, lglVar4, fValueOf, boolValueOf, pr4Var5};
                            ojw ojwVar = new ojw(lglVar3, lglVar4, fqwVar, fqwVar2, uhlVarN3, z3, fH, uhlVarN2);
                            msq msqVar = owx.a;
                            mwx mwxVar = new mwx(null, null, objArr, ojwVar, 3);
                            float fC = ixr.c(((Number) pr4Var4.f()).floatValue(), ((Number) pr4Var5.f()).floatValue(), ((Number) pr4Var4.l()).floatValue());
                            float fC2 = ixr.c(((Number) pr4Var4.l()).floatValue(), ((Number) pr4Var4.f()).floatValue(), ((Number) pr4Var5.l()).floatValue());
                            float fJ = rjw.j(((Number) pr4Var5.f()).floatValue(), ((Number) pr4Var5.l()).floatValue(), fC);
                            float fJ2 = rjw.j(((Number) pr4Var5.f()).floatValue(), ((Number) pr4Var5.l()).floatValue(), fC2);
                            float f = i;
                            int iFloor = (int) Math.floor(f * fJ2);
                            int iFloor2 = (int) Math.floor((1.0f - fJ) * f);
                            boolean zH6 = wceVar3.h(uhlVar) | wceVar3.e(fC2);
                            Object objO10 = wceVar3.o0();
                            if (zH6 || objO10 == pk5Var2) {
                                objO10 = new ng7(uhlVar, fC2, (byte) 1);
                                wceVar3.R0(objO10);
                            }
                            Function1 function9 = (Function1) objO10;
                            or4 or4Var = new or4(((Number) pr4Var5.f()).floatValue(), fC2);
                            l7l l7lVar = l7l.b;
                            Function0 function10 = function7;
                            o7l o7lVarL = rjw.l(l7lVar, fC, function9, function10, or4Var, iFloor);
                            boolean zH7 = wceVar3.h(uhlVar) | wceVar3.e(fC);
                            Object objO11 = wceVar3.o0();
                            if (zH7 || objO11 == pk5Var2) {
                                objO11 = new ng7(uhlVar, fC, (byte) 2);
                                wceVar3.R0(objO11);
                            }
                            rjw.d(fJ, fJ2, list3, qq8Var, blsVar.b - blsVar2.b, lglVar3, lglVar4, o7lVarL, rjw.l(l7lVar, fC2, (Function1) objO11, function10, new or4(fC, ((Number) pr4Var5.l()).floatValue()), iFloor2), mwxVar, wceVar3, 14155776);
                        } else {
                            wceVar3.w0();
                        }
                        return Unit.a;
                    }
                });
                wceVar = wceVar2;
                e250.c(o7lVarM2, null, false, gh5VarK2, wceVar, 3072, 6);
                function3 = function6;
            } else {
                wceVar = wceVar2;
                wceVar.w0();
                function3 = function2;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new riw(pr4Var, function1, o7lVar, pr4Var2, i, function3, qq8Var, i2, i3);
            }
        }
        i4 |= 1572864;
        function2 = function0;
        if ((12582912 & i2) == 0) {
            if (wceVar2.h(qq8Var)) {
                i5 = 8388608;
            } else {
                i5 = 4194304;
            }
            i4 |= i5;
        }
        if ((4793491 & i4) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i4 & 1, z)) {
            wceVar2.y0();
            if ((i2 & 1) != 0) {
                if (i6 != 0) {
                    function4 = null;
                } else {
                    function4 = function2;
                }
            } else if (i6 != 0) {
                function4 = null;
            } else {
                function4 = function2;
            }
            wceVar2.x();
            objO0 = wceVar2.o0();
            pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = u.d(wceVar2);
            }
            lglVar = (lgl) objO0;
            objO1 = wceVar2.o0();
            if (objO1 == pk5Var) {
                objO1 = u.d(wceVar2);
            }
            lglVar2 = (lgl) objO1;
            if (i < 0) {
                k530.l("steps should be >= 0");
                return;
            }
            final uhl uhlVarN2 = al6.N0(function1, wceVar2);
            if ((i4 & 458752) == 131072) {
            }
            objO2 = wceVar2.o0();
            if (z2) {
                objO2 = n(i);
                wceVar2.R0(objO2);
            } else {
                objO2 = n(i);
                wceVar2.R0(objO2);
            }
            final List list3 = (List) objO2;
            bx9 bx9Var3 = lvg.a;
            o7l o7lVarM3 = phw.m(o7lVar.d(q4l.c), 40.0f, 20.0f, 0.0f, 0.0f, 12);
            Function0 function7 = function4;
            gh5 gh5VarK3 = szr.K(-1606781409, wceVar2, new y3e() { // from class: djw
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Function0 function8;
                    uhl uhlVar;
                    pr4 pr4Var4;
                    ik3 ik3Var = (ik3) obj;
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ik3Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((wce) rk5Var2).h(ik3Var) ? 4 : 2;
                    }
                    wce wceVar3 = (wce) rk5Var2;
                    if (wceVar3.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                        boolean z3 = wceVar3.n(lm5.n) == huh.Rtl;
                        float fH = b96.h(ik3Var.b);
                        bls blsVar = new bls();
                        bls blsVar2 = new bls();
                        j39 j39Var = (j39) wceVar3.n(lm5.h);
                        blsVar.b = fH - j39Var.x0(10.0f);
                        blsVar2.b = j39Var.x0(10.0f);
                        Object objO3 = wceVar3.o0();
                        pr4 pr4Var5 = pr4Var3;
                        pr4 pr4Var6 = pr4Var;
                        pk5 pk5Var2 = qk5.a;
                        if (objO3 == pk5Var2) {
                            objO3 = b.a(rjw.c(pr4Var5, blsVar2, blsVar, ((Number) pr4Var6.f()).floatValue()));
                            wceVar3.R0(objO3);
                        }
                        fqw fqwVar = (fqw) objO3;
                        Object objO4 = wceVar3.o0();
                        if (objO4 == pk5Var2) {
                            objO4 = b.a(rjw.c(pr4Var5, blsVar2, blsVar, ((Number) pr4Var6.l()).floatValue()));
                            wceVar3.R0(objO4);
                        }
                        fqw fqwVar2 = (fqw) objO4;
                        boolean zH = wceVar3.h(pr4Var5) | wceVar3.e(blsVar2.b) | wceVar3.e(blsVar.b);
                        Object objO5 = wceVar3.o0();
                        if (zH || objO5 == pk5Var2) {
                            objO5 = new ejw(pr4Var5, blsVar2, blsVar, (byte) 0);
                            wceVar3.R0(objO5);
                        }
                        rjw.a((Function1) ((dfh) objO5), pr4Var5, new or4(blsVar2.b, blsVar.b), fqwVar, ((Number) pr4Var6.f()).floatValue(), wceVar3, 3072);
                        boolean zH2 = wceVar3.h(pr4Var5) | wceVar3.e(blsVar2.b) | wceVar3.e(blsVar.b);
                        Object objO6 = wceVar3.o0();
                        if (zH2 || objO6 == pk5Var2) {
                            objO6 = new ejw(pr4Var5, blsVar2, blsVar, (byte) 1);
                            wceVar3.R0(objO6);
                        }
                        rjw.a((Function1) ((dfh) objO6), pr4Var5, new or4(blsVar2.b, blsVar.b), fqwVar2, ((Number) pr4Var6.l()).floatValue(), wceVar3, 3072);
                        Object objO7 = wceVar3.o0();
                        if (objO7 == pk5Var2) {
                            objO7 = isg.y(h.b, wceVar3);
                            wceVar3.R0(objO7);
                        }
                        to6 to6Var = (to6) objO7;
                        List list4 = list3;
                        boolean zJ = wceVar3.j(list4) | wceVar3.e(blsVar2.b) | wceVar3.e(blsVar.b);
                        Function0 function9 = function4;
                        boolean zH3 = zJ | wceVar3.h(function9) | wceVar3.j(to6Var);
                        uhl uhlVar2 = uhlVarN2;
                        boolean zH4 = zH3 | wceVar3.h(uhlVar2) | wceVar3.h(pr4Var5);
                        Object objO8 = wceVar3.o0();
                        if (zH4 || objO8 == pk5Var2) {
                            objO8 = new l4g(fqwVar, fqwVar2, list4, blsVar2, blsVar, function9, to6Var, uhlVar2, pr4Var5, (byte) 1);
                            function8 = function9;
                            uhlVar = uhlVar2;
                            wceVar3.R0(objO8);
                        } else {
                            function8 = function9;
                            uhlVar = uhlVar2;
                        }
                        uhl uhlVarN3 = al6.N0((Function1) objO8, wceVar3);
                        boolean zH5 = wceVar3.h(pr4Var5) | wceVar3.e(blsVar2.b) | wceVar3.e(blsVar.b) | wceVar3.h(pr4Var6) | wceVar3.h(uhlVar);
                        Object objO9 = wceVar3.o0();
                        if (zH5 || objO9 == pk5Var2) {
                            pr4Var4 = pr4Var6;
                            objO9 = new yf((Object) fqwVar, (Object) fqwVar2, (Object) pr4Var4, (Object) blsVar2, (Object) blsVar, (Object) uhlVar, (Object) pr4Var5, (byte) 21);
                            wceVar3.R0(objO9);
                        } else {
                            pr4Var4 = pr4Var6;
                        }
                        uhl uhlVarN4 = al6.N0((Function2) objO9, wceVar3);
                        Float fValueOf = Float.valueOf(fH);
                        Boolean boolValueOf = Boolean.valueOf(z3);
                        lgl lglVar3 = lglVar;
                        lgl lglVar4 = lglVar2;
                        Object[] objArr = {lglVar3, lglVar4, fValueOf, boolValueOf, pr4Var5};
                        ojw ojwVar = new ojw(lglVar3, lglVar4, fqwVar, fqwVar2, uhlVarN4, z3, fH, uhlVarN3);
                        msq msqVar = owx.a;
                        mwx mwxVar = new mwx(null, null, objArr, ojwVar, 3);
                        float fC = ixr.c(((Number) pr4Var4.f()).floatValue(), ((Number) pr4Var5.f()).floatValue(), ((Number) pr4Var4.l()).floatValue());
                        float fC2 = ixr.c(((Number) pr4Var4.l()).floatValue(), ((Number) pr4Var4.f()).floatValue(), ((Number) pr4Var5.l()).floatValue());
                        float fJ = rjw.j(((Number) pr4Var5.f()).floatValue(), ((Number) pr4Var5.l()).floatValue(), fC);
                        float fJ2 = rjw.j(((Number) pr4Var5.f()).floatValue(), ((Number) pr4Var5.l()).floatValue(), fC2);
                        float f = i;
                        int iFloor = (int) Math.floor(f * fJ2);
                        int iFloor2 = (int) Math.floor((1.0f - fJ) * f);
                        boolean zH6 = wceVar3.h(uhlVar) | wceVar3.e(fC2);
                        Object objO10 = wceVar3.o0();
                        if (zH6 || objO10 == pk5Var2) {
                            objO10 = new ng7(uhlVar, fC2, (byte) 1);
                            wceVar3.R0(objO10);
                        }
                        Function1 function10 = (Function1) objO10;
                        or4 or4Var = new or4(((Number) pr4Var5.f()).floatValue(), fC2);
                        l7l l7lVar = l7l.b;
                        Function0 function11 = function8;
                        o7l o7lVarL = rjw.l(l7lVar, fC, function10, function11, or4Var, iFloor);
                        boolean zH7 = wceVar3.h(uhlVar) | wceVar3.e(fC);
                        Object objO11 = wceVar3.o0();
                        if (zH7 || objO11 == pk5Var2) {
                            objO11 = new ng7(uhlVar, fC, (byte) 2);
                            wceVar3.R0(objO11);
                        }
                        rjw.d(fJ, fJ2, list4, qq8Var, blsVar.b - blsVar2.b, lglVar3, lglVar4, o7lVarL, rjw.l(l7lVar, fC2, (Function1) objO11, function11, new or4(fC, ((Number) pr4Var5.l()).floatValue()), iFloor2), mwxVar, wceVar3, 14155776);
                    } else {
                        wceVar3.w0();
                    }
                    return Unit.a;
                }
            });
            wceVar = wceVar2;
            e250.c(o7lVarM3, null, false, gh5VarK3, wceVar, 3072, 6);
            function3 = function7;
        } else {
            wceVar = wceVar2;
            wceVar.w0();
            function3 = function2;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new riw(pr4Var, function1, o7lVar, pr4Var2, i, function3, qq8Var, i2, i3);
        }
    }

    public static final float c(pr4 pr4Var, bls blsVar, bls blsVar2, float f) {
        return k(((Number) pr4Var.f()).floatValue(), ((Number) pr4Var.l()).floatValue(), f, blsVar.b, blsVar2.b);
    }

    public static final void d(float f, float f2, List list, qq8 qq8Var, float f3, lgl lglVar, lgl lglVar2, o7l o7lVar, o7l o7lVar2, o7l o7lVar3, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1689166939);
        int i2 = i | (wceVar.i(true) ? 4 : 2) | (wceVar.e(f) ? 32 : 16) | (wceVar.e(f2) ? 256 : 128) | (wceVar.h(list) ? 2048 : 1024) | (wceVar.h(qq8Var) ? 16384 : 8192) | (wceVar.e(f3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.h(o7lVar) ? 67108864 : 33554432) | (wceVar.h(o7lVar2) ? 536870912 : 268435456);
        if (wceVar.t0(i2 & 1, ((306783379 & i2) == 306783378 && ((wceVar.h(o7lVar3) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            String strResolve = l8.SliderStartValue.resolve(wceVar, 6);
            String strResolve2 = l8.SliderEndValue.resolve(wceVar, 6);
            o7l o7lVarD = o7lVar3.d(a);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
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
            j39 j39Var = (j39) wceVar.n(lm5.h);
            float fX0 = j39Var.x0(4.0f);
            float fX1 = j39Var.x0(10.0f);
            float fQ0 = j39Var.q0(f3);
            float f4 = fQ0 * f;
            float f5 = fQ0 * f2;
            ka3 ka3Var = jy9.f;
            fk3 fk3Var = fk3.a;
            l7l l7lVar = l7l.b;
            o7l o7lVarD2 = phw.d(fk3Var.a(l7lVar, ka3Var), 1.0f);
            int i3 = i2 << 3;
            h(qq8Var, f, f2, list, fX1, fX0, o7lVarD2, wceVar, (i3 & 896) | ((i2 >> 12) & 14) | (i3 & SyslogConstants.LOG_ALERT) | (i3 & 7168) | (i3 & 57344));
            wceVar = wceVar;
            boolean zH = wceVar.h(strResolve);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new nln(strResolve, (byte) 21);
                wceVar.R0(objO0);
            }
            int i4 = (i2 >> 3) & 7168;
            int i5 = (i2 << 12) & 57344;
            g(f4, lglVar, qq8Var, o41.w(yhv.c(l7lVar, true, (Function1) objO0), true, lglVar).d(o7lVar), wceVar, 196998 | i4 | i5);
            boolean zH2 = wceVar.h(strResolve2);
            Object objO1 = wceVar.o0();
            if (zH2 || objO1 == pk5Var) {
                objO1 = new nln(strResolve2, (byte) 22);
                wceVar.R0(objO1);
            }
            g(f5, lglVar2, qq8Var, o41.w(yhv.c(l7lVar, true, (Function1) objO1), true, lglVar2).d(o7lVar2), wceVar, 196998 | i4 | i5);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new bdq(f, f2, list, qq8Var, f3, lglVar, lglVar2, o7lVar, o7lVar2, o7lVar3, i);
        }
    }

    public static final void e(final float f, final Function1 function1, final o7l o7lVar, final pr4 pr4Var, final int i, final Function0 function0, final qq8 qq8Var, rk5 rk5Var, final int i2) {
        int i3;
        Function0 function2;
        qq8 qq8Var2;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-213269152);
        if ((i2 & 6) == 0) {
            i3 = (wceVar.e(f) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= wceVar.i(true) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= wceVar.h(pr4Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= wceVar.f(i) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i2) == 0) {
            function2 = function0;
            i3 |= wceVar.j(function2) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        } else {
            function2 = function0;
        }
        int i4 = i3 | 12582912;
        if ((100663296 & i2) == 0) {
            qq8Var2 = qq8Var;
            i4 |= wceVar.h(qq8Var2) ? 67108864 : 33554432;
        } else {
            qq8Var2 = qq8Var;
        }
        if (wceVar.t0(i4 & 1, (38347923 & i4) != 38347922)) {
            wceVar.y0();
            if ((i2 & 1) != 0 && !wceVar.R()) {
                wceVar.w0();
            }
            wceVar.x();
            wceVar.F0(-1244204037);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = u.d(wceVar);
            }
            final lgl lglVar = (lgl) objO0;
            wceVar.w(false);
            if (i < 0) {
                k530.l("steps should be >= 0");
                return;
            }
            final uhl uhlVarN0 = al6.N0(function1, wceVar);
            boolean z = (i4 & 458752) == 131072;
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = n(i);
                wceVar.R0(objO1);
            }
            final List list = (List) objO1;
            bx9 bx9Var = lvg.a;
            final qq8 qq8Var3 = qq8Var2;
            e250.c(o41.w(l(phw.m(o7lVar.d(q4l.c), 20.0f, 20.0f, 0.0f, 0.0f, 12), f, function1, function2, pr4Var, i), true, lglVar), null, false, szr.K(-424727094, wceVar, new y3e() { // from class: ziw
                @Override // defpackage.y3e
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    Object wiwVar;
                    bls blsVar;
                    Object tx4Var;
                    bls blsVar2;
                    wiw wiwVar2;
                    ik3 ik3Var = (ik3) obj;
                    rk5 rk5Var2 = (rk5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ik3Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= ((wce) rk5Var2).h(ik3Var) ? 4 : 2;
                    }
                    wce wceVar2 = (wce) rk5Var2;
                    if (wceVar2.t0(iIntValue & 1, (iIntValue & 19) != 18)) {
                        boolean z2 = wceVar2.n(lm5.n) == huh.Rtl;
                        float fH = b96.h(ik3Var.b);
                        bls blsVar3 = new bls();
                        bls blsVar4 = new bls();
                        j39 j39Var = (j39) wceVar2.n(lm5.h);
                        blsVar3.b = Math.max(fH - j39Var.x0(10.0f), 0.0f);
                        blsVar4.b = Math.min(j39Var.x0(10.0f), blsVar3.b);
                        Object objO2 = wceVar2.o0();
                        pk5 pk5Var2 = qk5.a;
                        if (objO2 == pk5Var2) {
                            objO2 = isg.y(h.b, wceVar2);
                            wceVar2.R0(objO2);
                        }
                        to6 to6Var = (to6) objO2;
                        Object objO3 = wceVar2.o0();
                        pr4 pr4Var2 = pr4Var;
                        float f2 = f;
                        if (objO3 == pk5Var2) {
                            objO3 = b.a(rjw.k(((Number) pr4Var2.f()).floatValue(), ((Number) pr4Var2.l()).floatValue(), f2, blsVar4.b, blsVar3.b));
                            wceVar2.R0(objO3);
                        }
                        fqw fqwVar = (fqw) objO3;
                        Object objO4 = wceVar2.o0();
                        if (objO4 == pk5Var2) {
                            objO4 = b.a(0.0f);
                            wceVar2.R0(objO4);
                        }
                        fqw fqwVar2 = (fqw) objO4;
                        boolean zE = wceVar2.e(blsVar4.b) | wceVar2.e(blsVar3.b) | wceVar2.h(pr4Var2);
                        Object objO5 = wceVar2.o0();
                        if (zE || objO5 == pk5Var2) {
                            wiwVar = new wiw(new nw1(fqwVar, fqwVar2, blsVar4, blsVar3, uhlVarN0, pr4Var2));
                            wceVar2.R0(wiwVar);
                        } else {
                            wiwVar = objO5;
                        }
                        wiw wiwVar3 = (wiw) wiwVar;
                        boolean zH = wceVar2.h(pr4Var2) | wceVar2.e(blsVar4.b) | wceVar2.e(blsVar3.b);
                        Object objO6 = wceVar2.o0();
                        if (zH || objO6 == pk5Var2) {
                            objO6 = new ejw(pr4Var2, blsVar4, blsVar3, (byte) 2);
                            wceVar2.R0(objO6);
                        }
                        rjw.a((Function1) ((dfh) objO6), pr4Var2, new or4(blsVar4.b, blsVar3.b), fqwVar, f2, wceVar2, 3072);
                        List list2 = list;
                        boolean zJ = wceVar2.j(list2) | wceVar2.e(blsVar4.b) | wceVar2.e(blsVar3.b) | wceVar2.j(to6Var) | wceVar2.j(wiwVar3);
                        Function0 function3 = function0;
                        boolean zH2 = zJ | wceVar2.h(function3);
                        Object objO7 = wceVar2.o0();
                        if (zH2 || objO7 == pk5Var2) {
                            blsVar = blsVar3;
                            blsVar2 = blsVar4;
                            tx4Var = new tx4(fqwVar, list2, blsVar2, blsVar, to6Var, wiwVar3, function3);
                            wiwVar2 = wiwVar3;
                            fqwVar = fqwVar;
                            wceVar2.R0(tx4Var);
                        } else {
                            blsVar = blsVar3;
                            tx4Var = objO7;
                            wiwVar2 = wiwVar3;
                            blsVar2 = blsVar4;
                        }
                        uhl uhlVarN1 = al6.N0((Function1) tx4Var, wceVar2);
                        lgl lglVar2 = lglVar;
                        cng cngVar = new cng(wiwVar2, lglVar2, fH, z2, fqwVar2, fqwVar, uhlVarN1);
                        wiw wiwVar4 = wiwVar2;
                        l7l l7lVar = l7l.b;
                        o7l o7lVarP = e78.p(l7lVar, cngVar);
                        boolean z3 = z2;
                        lbo lboVar = lbo.Horizontal;
                        boolean zBooleanValue = ((Boolean) ((nqw) wiwVar4.b).getValue()).booleanValue();
                        boolean zH3 = wceVar2.h(uhlVarN1);
                        Object objO8 = wceVar2.o0();
                        if (zH3 || objO8 == pk5Var2) {
                            objO8 = new hjw(uhlVarN1, null);
                            wceVar2.R0(objO8);
                        }
                        rjw.f(rjw.j(((Number) pr4Var2.f()).floatValue(), ((Number) pr4Var2.l()).floatValue(), ixr.c(f2, ((Number) pr4Var2.f()).floatValue(), ((Number) pr4Var2.l()).floatValue())), list2, qq8Var3, blsVar.b - blsVar2.b, lglVar2, o7lVarP.d(or9.a(l7lVar, wiwVar4, lboVar, true, lglVar2, zBooleanValue, null, (y3e) objO8, z3, 32)), wceVar2, 0);
                    } else {
                        wceVar2.w0();
                    }
                    return Unit.a;
                }
            }), wceVar, 3072, 6);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: ajw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    rjw.e(f, function1, o7lVar, pr4Var, i, function0, qq8Var, (rk5) obj, p45.i0(i2 | 1));
                    return Unit.a;
                }
            };
        }
    }

    public static final void f(float f, List list, qq8 qq8Var, float f2, lgl lglVar, o7l o7lVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1110334109);
        int i2 = i | (wceVar.i(true) ? 4 : 2) | (wceVar.e(f) ? 32 : 16) | (wceVar.h(list) ? 256 : 128) | (wceVar.h(qq8Var) ? 2048 : 1024) | (wceVar.e(f2) ? 16384 : 8192) | (wceVar.h(lglVar) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM) | (wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288);
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            o7l o7lVarD = o7lVar.d(a);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarD);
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
            j39 j39Var = (j39) wceVar.n(lm5.h);
            float fX0 = j39Var.x0(4.0f);
            float fX1 = j39Var.x0(10.0f);
            float fQ0 = j39Var.q0(f2) * f;
            l7l l7lVar = l7l.b;
            int i3 = i2 >> 9;
            int i4 = i2 << 6;
            h(qq8Var, 0.0f, f, list, fX1, fX0, phw.d(l7lVar, 1.0f), wceVar, (i4 & 57344) | (i4 & 7168) | (i3 & 14) | 12583296 | ((i2 << 3) & SyslogConstants.LOG_ALERT));
            wceVar = wceVar;
            g(fQ0, lglVar, qq8Var, l7lVar, wceVar, (i3 & 896) | 1769478 | (i2 & 7168) | ((i2 << 12) & 57344));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new co3(f, list, qq8Var, f2, lglVar, o7lVar, i);
        }
    }

    public static final void g(float f, lgl lglVar, qq8 qq8Var, o7l o7lVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1842523506);
        int i3 = i & 6;
        fk3 fk3Var = fk3.a;
        if (i3 == 0) {
            i2 = (wceVar.h(fk3Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.e(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(lglVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.h(qq8Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= wceVar.i(true) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.e(20.0f) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            i2 |= wceVar.h(o7lVar) ? ByteChannelKt.CHANNEL_MAX_SIZE : 524288;
        }
        if (wceVar.t0(i2 & 1, (599187 & i2) != 599186)) {
            o7l o7lVarA = fk3Var.a(ut3.J0(l7l.b, f, 0.0f, 0.0f, 0.0f, 14), jy9.f);
            mok mokVarC = rj3.c(jy9.c, false);
            int iHashCode = Long.hashCode(wceVar.T);
            q2q q2qVarP = wceVar.p();
            o7l o7lVarF = e78.F(wceVar, o7lVarA);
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
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                objO0 = new SnapshotStateList();
                wceVar.R0(objO0);
            }
            SnapshotStateList snapshotStateList = (SnapshotStateList) objO0;
            boolean z = (i2 & 896) == 256;
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new mtv((Object) lglVar, (Object) snapshotStateList, (Continuation) null, (byte) 11);
                wceVar.R0(objO1);
            }
            isg.k(wceVar, lglVar, (Function2) objO1);
            float f2 = !snapshotStateList.isEmpty() ? 6.0f : 4.0f;
            o7l o7lVarZ = cn3.Z(tig.a(phw.o(o7lVar, 20.0f, 20.0f), lglVar, kut.a(4, 0L, false)), lglVar);
            owt owtVar = pwt.a;
            o7l o7lVarX = isg.X(o7lVarZ, f2, owtVar, false, 24);
            wceVar.F0(-1733795637);
            uhl uhlVarN0 = al6.N0(new vz4(qq8Var.a), wceVar);
            wceVar.w(false);
            e78.d(wceVar, yg8.n(o7lVarX, ((vz4) uhlVarN0.getValue()).a, owtVar));
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ov1(f, lglVar, qq8Var, o7lVar, i);
        }
    }

    public static final void h(final qq8 qq8Var, final float f, final float f2, final List list, final float f3, final float f4, final o7l o7lVar, rk5 rk5Var, final int i) {
        int i2;
        float f5;
        float f6;
        int i3;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1742112804);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(qq8Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.i(true) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.e(f) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            f5 = f2;
            i2 |= wceVar.e(f5) ? 2048 : 1024;
        } else {
            f5 = f2;
        }
        if ((i & 24576) == 0) {
            i2 |= (i & 32768) == 0 ? wceVar.h(list) : wceVar.j(list) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= wceVar.e(f3) ? 131072 : AdaptiveRecvByteBufAllocator.DEFAULT_MAXIMUM;
        }
        if ((1572864 & i) == 0) {
            f6 = f4;
            i2 |= wceVar.e(f6) ? 1048576 : 524288;
        } else {
            f6 = f4;
        }
        if ((i & 12582912) == 0) {
            i2 |= wceVar.h(o7lVar) ? 8388608 : 4194304;
        }
        if (wceVar.t0(i2 & 1, (i2 & 4793491) != 4793490)) {
            final uhl uhlVarB = qq8Var.b(false, wceVar);
            final uhl uhlVarB2 = qq8Var.b(true, wceVar);
            final uhl uhlVarA = qq8Var.a(false, wceVar);
            final uhl uhlVarA2 = qq8Var.a(true, wceVar);
            boolean zH = ((i2 & 458752) == 131072) | wceVar.h(uhlVarB) | ((3670016 & i2) == 1048576) | ((i2 & 7168) == 2048) | ((i2 & 896) == 256) | wceVar.h(uhlVarB2) | ((57344 & i2) == 16384 || ((i2 & 32768) != 0 && wceVar.j(list))) | wceVar.h(uhlVarA) | wceVar.h(uhlVarA2);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                i3 = i2;
                final float f7 = f6;
                final float f8 = f5;
                Function1 function1 = new Function1() { // from class: bjw
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        long j;
                        long j2;
                        yr9 yr9Var = (yr9) obj;
                        yr9Var.getClass();
                        boolean z = yr9Var.getLayoutDirection() == huh.Rtl;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (yr9Var.H0() & 4294967295L));
                        float f9 = f3;
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f9)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.H0() & 4294967295L)))) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.e() >> 32)) - f9)) << 32);
                        if (z) {
                            j2 = jFloatToRawIntBits;
                            j = jFloatToRawIntBits2;
                        } else {
                            j = jFloatToRawIntBits;
                            j2 = j;
                        }
                        if (!z) {
                            j2 = jFloatToRawIntBits2;
                        }
                        long j3 = ((vz4) uhlVarB.getValue()).a;
                        float f10 = f7;
                        yr9.O0(yr9Var, j3, j, j2, f10, 1, null, 480);
                        int i4 = (int) (j >> 32);
                        float fIntBitsToFloat2 = Float.intBitsToFloat(i4);
                        int i5 = (int) (j2 >> 32);
                        float fIntBitsToFloat3 = Float.intBitsToFloat(i5) - Float.intBitsToFloat(i4);
                        float f11 = f8;
                        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits((fIntBitsToFloat3 * f11) + fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.H0() & 4294967295L)))) & 4294967295L);
                        float fIntBitsToFloat4 = Float.intBitsToFloat(i4);
                        float fIntBitsToFloat5 = Float.intBitsToFloat(i5) - Float.intBitsToFloat(i4);
                        float f12 = f;
                        float fIntBitsToFloat6 = Float.intBitsToFloat((int) (yr9Var.H0() & 4294967295L));
                        long jFloatToRawIntBits4 = Float.floatToRawIntBits((fIntBitsToFloat5 * f12) + fIntBitsToFloat4);
                        long j4 = j;
                        long j5 = j2;
                        yr9.O0(yr9Var, ((vz4) uhlVarB2.getValue()).a, (((long) Float.floatToRawIntBits(fIntBitsToFloat6)) & 4294967295L) | (jFloatToRawIntBits4 << 32), jFloatToRawIntBits3, f10, 1, null, 480);
                        List list2 = list;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Object obj2 : list2) {
                            float fFloatValue = ((Number) obj2).floatValue();
                            Boolean boolValueOf = Boolean.valueOf(fFloatValue > f11 || fFloatValue < f12);
                            Object arrayList = linkedHashMap.get(boolValueOf);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                linkedHashMap.put(boolValueOf, arrayList);
                            }
                            ((List) arrayList).add(obj2);
                        }
                        Iterator it = linkedHashMap.entrySet().iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            boolean zBooleanValue = ((Boolean) entry.getKey()).booleanValue();
                            List list3 = (List) entry.getValue();
                            ArrayList arrayList2 = new ArrayList(list3.size());
                            int size = list3.size();
                            int i6 = 0;
                            while (i6 < size) {
                                arrayList2.add(new z1o((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (hzg.I(((Number) list3.get(i6)).floatValue(), j4, j5) >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (yr9Var.H0() & 4294967295L)))) & 4294967295L)));
                                i6++;
                                it = it;
                                list3 = list3;
                            }
                            Iterator it2 = it;
                            yr9Var.E0(arrayList2, ((vz4) (zBooleanValue ? uhlVarA : uhlVarA2).getValue()).a, f10);
                            it = it2;
                        }
                        return Unit.a;
                    }
                };
                wceVar.R0(function1);
                objO0 = function1;
            } else {
                i3 = i2;
            }
            o41.a((i3 >> 21) & 14, wceVar, o7lVar, (Function1) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new Function2() { // from class: cjw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    rjw.h(qq8Var, f, f2, list, f3, f4, o7lVar, (rk5) obj, p45.i0(i | 1));
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Serializable i(swx swxVar, long j, int i, x23 x23Var) {
        ljw ljwVar;
        bls blsVar;
        if (x23Var instanceof ljw) {
            ljwVar = (ljw) x23Var;
            int i2 = ljwVar.j;
            if ((i2 & Level.ALL_INT) != 0) {
                ljwVar.j = i2 - Level.ALL_INT;
            } else {
                ljwVar = new ljw(x23Var);
            }
        } else {
            ljwVar = new ljw(x23Var);
        }
        ljw ljwVar2 = ljwVar;
        Object obj = ljwVar2.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = ljwVar2.j;
        if (i3 == 0) {
            hzg.W(obj);
            bls blsVar2 = new bls();
            nq9 nq9Var = new nq9(blsVar2, (byte) 2);
            ljwVar2.h = blsVar2;
            ljwVar2.j = 1;
            Object objA = qlk.a(swxVar, j, i, nq9Var, ljwVar2);
            if (objA == vo6Var) {
                return vo6Var;
            }
            obj = objA;
            blsVar = blsVar2;
        } else {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            blsVar = ljwVar2.h;
            hzg.W(obj);
        }
        ssq ssqVar = (ssq) obj;
        if (ssqVar != null) {
            return new Pair(ssqVar, new Float(blsVar.b));
        }
        return null;
    }

    public static final float j(float f, float f2, float f3) {
        float f4 = f2 - f;
        float f5 = f4 == 0.0f ? 0.0f : (f3 - f) / f4;
        float f6 = f5 >= 0.0f ? f5 : 0.0f;
        if (f6 > 1.0f) {
            return 1.0f;
        }
        return f6;
    }

    public static final float k(float f, float f2, float f3, float f4, float f5) {
        return p45.V(f4, f5, j(f, f2, f3));
    }

    public static final o7l l(o7l o7lVar, float f, Function1 function1, Function0 function0, pr4 pr4Var, int i) {
        return yhv.c(yhv.c(o7lVar, false, new yiw(pr4Var, i, ixr.c(f, ((Number) pr4Var.f()).floatValue(), ((Number) pr4Var.l()).floatValue()), function1, function0, (byte) 1)), true, new ugr(f, pr4Var, i));
    }

    public static final float m(float f, List list, float f2, float f3) {
        Object obj;
        if (list.isEmpty()) {
            obj = null;
        } else {
            Object obj2 = list.get(0);
            float fAbs = Math.abs(p45.V(f2, f3, ((Number) obj2).floatValue()) - f);
            int i = 1;
            int size = list.size() - 1;
            if (1 <= size) {
                while (true) {
                    Object obj3 = list.get(i);
                    float fAbs2 = Math.abs(p45.V(f2, f3, ((Number) obj3).floatValue()) - f);
                    if (Float.compare(fAbs, fAbs2) > 0) {
                        obj2 = obj3;
                        fAbs = fAbs2;
                    }
                    if (i == size) {
                        break;
                    }
                    i++;
                }
            }
            obj = obj2;
        }
        Float f4 = (Float) obj;
        return f4 != null ? p45.V(f2, f3, f4.floatValue()) : f;
    }

    public static final List n(int i) {
        if (i == 0) {
            return y9a.b;
        }
        int i2 = i + 2;
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            arrayList.add(Float.valueOf(i3 / (i + 1)));
        }
        return arrayList;
    }
}
