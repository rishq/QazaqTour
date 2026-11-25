package defpackage;

import android.content.Context;
import androidx.compose.foundation.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class cac {
    static {
        List listJ = iz4.j("This week", "Sep 29", "Oct 6", "Oct 13", "Oct 20", "Oct 27", "Nov 3", "Nov 10");
        ArrayList arrayList = new ArrayList(jz4.q(10, listJ));
        int i = 0;
        for (Object obj : listJ) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            String strF = fbu.f(i, "foliage-week-");
            apy apyVarF = dpy.f((String) obj);
            vu9 vu9Var = wu9.c;
            long jG0 = bb20.G0(i * 7, cv9.DAYS);
            int i3 = xty.b;
            arrayList.add(new vnd(strF, apyVarF, jG0));
            i = i2;
        }
        isg.c0(arrayList);
        y29 y29Var = y29.a;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0050  */
    /* JADX WARN: Code duplicated, block: B:25:0x0052  */
    /* JADX WARN: Code duplicated, block: B:28:0x005b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x007a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0096  */
    /* JADX WARN: Code duplicated, block: B:38:0x009a  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:65:0x011b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0136  */
    /* JADX WARN: Code duplicated, block: B:72:0x0153  */
    /* JADX WARN: Code duplicated, block: B:73:0x015e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0162  */
    /* JADX WARN: Code duplicated, block: B:78:0x0176  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:84:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:90:? A[RETURN, SYNTHETIC] */
    public static final void a(tfg tfgVar, bpy bpyVar, o7l o7lVar, rk5 rk5Var, int i, int i2) {
        o7l o7lVar2;
        int i3;
        boolean z;
        wce wceVar;
        o7l o7lVar3;
        f6s f6sVarE;
        Context applicationContext;
        boolean zH;
        Object objO0;
        ft ftVar;
        ol20 ol20VarA;
        hw6 defaultViewModelCreationExtras;
        Class<fac> cls;
        Continuation continuation;
        fac facVar;
        boolean zJ;
        Object objO1;
        uhl uhlVarU;
        boolean zJ2;
        Object objO2;
        boolean zJ3;
        Object objO3;
        jac jacVar;
        boolean zJ4;
        Object objO4;
        tfg tfgVar2 = tfgVar;
        bpy bpyVar2 = bpyVar;
        tfgVar2.getClass();
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(1956315438);
        int i4 = (wceVar2.h(tfgVar2) ? 4 : 2) | i | (wceVar2.h(bpyVar2) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                o7lVar2 = o7lVar;
                i4 |= wceVar2.h(o7lVar2) ? 256 : 128;
            }
            i3 = i4;
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar2.t0(i3 & 1, z)) {
                if (i5 != 0) {
                    o7lVar2 = l7l.b;
                }
                applicationContext = ((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
                zH = wceVar2.h(applicationContext);
                objO0 = wceVar2.o0();
                pk5 pk5Var = qk5.a;
                if (zH || objO0 == pk5Var) {
                    objO0 = ((p28) ((gac) ml6.D(gac.class, applicationContext))).o9;
                    wceVar2.R0(objO0);
                }
                ftVar = new ft((eor) objO0, (byte) 2);
                ol20VarA = r7j.a(wceVar2);
                if (ol20VarA != null) {
                    k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    return;
                }
                if (ol20VarA instanceof ijf) {
                    defaultViewModelCreationExtras = ((ijf) ol20VarA).getDefaultViewModelCreationExtras();
                } else {
                    defaultViewModelCreationExtras = fw6.b;
                }
                cls = fac.class;
                continuation = null;
                facVar = (fac) s9j.A(ol20VarA, tos.a.b(fac.class), null, ftVar, defaultViewModelCreationExtras);
                zJ = wceVar2.j(facVar) | ((((i3 & 14) ^ 6) <= 4 && wceVar2.h(tfgVar2)) || (i3 & 6) == 4) | ((((i3 & SyslogConstants.LOG_ALERT) ^ 48) <= 32 && wceVar2.h(bpyVar2)) || (i3 & 48) == 32);
                objO1 = wceVar2.o0();
                if (zJ || objO1 == pk5Var) {
                    qs qsVar = new qs(facVar, tfgVar2, bpyVar2, continuation, (byte) 23);
                    wceVar2.R0(qsVar);
                    objO1 = qsVar;
                }
                isg.m(tfgVar2, bpyVar2, (Function2) objO1, wceVar2);
                uhl uhlVarU2 = hvo.u(facVar.e, wceVar2, 0);
                uhlVarU = hvo.u(p510.Z(wceVar2).g, wceVar2, 0);
                zJ2 = wceVar2.j(facVar);
                objO2 = wceVar2.o0();
                if (zJ2 || objO2 == pk5Var) {
                    objO2 = new oq9((Object) facVar, (byte) 21);
                    wceVar2.R0(objO2);
                }
                isg.f(facVar, (Function1) objO2, wceVar2);
                zJ3 = wceVar2.j(facVar);
                objO3 = wceVar2.o0();
                if (zJ3 || objO3 == pk5Var) {
                    objO3 = new r07((Object) facVar, (byte) 17);
                    wceVar2.R0(objO3);
                }
                v5g.v((Function2) objO3, wceVar2, 0);
                jacVar = (jac) uhlVarU2.getValue();
                if (Intrinsics.f(jacVar, hac.a)) {
                    wceVar2.F0(-1176512238);
                    wceVar2.w(false);
                    wceVar = wceVar2;
                } else {
                    if (jacVar instanceof iac) {
                        throw yjx.p(wceVar2, -1176514403, false);
                    }
                    wceVar2.F0(-1176510410);
                    iac iacVar = (iac) jacVar;
                    zJ4 = wceVar2.j(facVar);
                    objO4 = wceVar2.o0();
                    if (zJ4 || objO4 == pk5Var) {
                        adb adbVar = new adb(1, facVar, cls, "onEvent", "onEvent(Lcom/alltrails/overlays/ui/foliage/FallFoliageMapKeyEvent;)V", 0, (byte) 20);
                        wceVar2.R0(adbVar);
                        objO4 = adbVar;
                    }
                    wceVar = wceVar2;
                    o7lVar3 = o7lVar2;
                    b(iacVar, (Function1) ((dfh) objO4), o7lVar3, (t9c) uhlVarU.getValue(), wceVar, i3 & 896);
                    wceVar.w(false);
                }
                f6sVarE = wceVar.E();
                if (f6sVarE != null) {
                    f6sVarE.d = new z9c((byte) 0, i, i2, o7lVar3, tfgVar2, bpyVar2);
                }
            }
            tfgVar2 = tfgVar2;
            bpyVar2 = bpyVar2;
            wceVar = wceVar2;
            wceVar.w0();
            o7lVar3 = o7lVar2;
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new z9c((byte) 0, i, i2, o7lVar3, tfgVar2, bpyVar2);
            }
        }
        i4 |= 384;
        o7lVar2 = o7lVar;
        i3 = i4;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar2.t0(i3 & 1, z)) {
            if (i5 != 0) {
                o7lVar2 = l7l.b;
            }
            applicationContext = ((Context) wceVar2.n(AndroidCompositionLocals_androidKt.b)).getApplicationContext();
            zH = wceVar2.h(applicationContext);
            objO0 = wceVar2.o0();
            pk5 pk5Var2 = qk5.a;
            if (zH) {
                objO0 = ((p28) ((gac) ml6.D(gac.class, applicationContext))).o9;
                wceVar2.R0(objO0);
            } else {
                objO0 = ((p28) ((gac) ml6.D(gac.class, applicationContext))).o9;
                wceVar2.R0(objO0);
            }
            ftVar = new ft((eor) objO0, (byte) 2);
            ol20VarA = r7j.a(wceVar2);
            if (ol20VarA != null) {
                k530.f("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                return;
            }
            if (ol20VarA instanceof ijf) {
                defaultViewModelCreationExtras = ((ijf) ol20VarA).getDefaultViewModelCreationExtras();
            } else {
                defaultViewModelCreationExtras = fw6.b;
            }
            cls = fac.class;
            continuation = null;
            facVar = (fac) s9j.A(ol20VarA, tos.a.b(fac.class), null, ftVar, defaultViewModelCreationExtras);
            zJ = wceVar2.j(facVar) | ((((i3 & 14) ^ 6) <= 4 && wceVar2.h(tfgVar2)) || (i3 & 6) == 4) | ((((i3 & SyslogConstants.LOG_ALERT) ^ 48) <= 32 && wceVar2.h(bpyVar2)) || (i3 & 48) == 32);
            objO1 = wceVar2.o0();
            if (zJ) {
                qs qsVar2 = new qs(facVar, tfgVar2, bpyVar2, continuation, (byte) 23);
                wceVar2.R0(qsVar2);
                objO1 = qsVar2;
            } else {
                qs qsVar3 = new qs(facVar, tfgVar2, bpyVar2, continuation, (byte) 23);
                wceVar2.R0(qsVar3);
                objO1 = qsVar3;
            }
            isg.m(tfgVar2, bpyVar2, (Function2) objO1, wceVar2);
            uhl uhlVarU3 = hvo.u(facVar.e, wceVar2, 0);
            uhlVarU = hvo.u(p510.Z(wceVar2).g, wceVar2, 0);
            zJ2 = wceVar2.j(facVar);
            objO2 = wceVar2.o0();
            if (zJ2) {
                objO2 = new oq9((Object) facVar, (byte) 21);
                wceVar2.R0(objO2);
            } else {
                objO2 = new oq9((Object) facVar, (byte) 21);
                wceVar2.R0(objO2);
            }
            isg.f(facVar, (Function1) objO2, wceVar2);
            zJ3 = wceVar2.j(facVar);
            objO3 = wceVar2.o0();
            if (zJ3) {
                objO3 = new r07((Object) facVar, (byte) 17);
                wceVar2.R0(objO3);
            } else {
                objO3 = new r07((Object) facVar, (byte) 17);
                wceVar2.R0(objO3);
            }
            v5g.v((Function2) objO3, wceVar2, 0);
            jacVar = (jac) uhlVarU3.getValue();
            if (Intrinsics.f(jacVar, hac.a)) {
                wceVar2.F0(-1176512238);
                wceVar2.w(false);
                wceVar = wceVar2;
            } else {
                if (jacVar instanceof iac) {
                    throw yjx.p(wceVar2, -1176514403, false);
                }
                wceVar2.F0(-1176510410);
                iac iacVar2 = (iac) jacVar;
                zJ4 = wceVar2.j(facVar);
                objO4 = wceVar2.o0();
                if (zJ4) {
                    adb adbVar2 = new adb(1, facVar, cls, "onEvent", "onEvent(Lcom/alltrails/overlays/ui/foliage/FallFoliageMapKeyEvent;)V", 0, (byte) 20);
                    wceVar2.R0(adbVar2);
                    objO4 = adbVar2;
                } else {
                    adb adbVar3 = new adb(1, facVar, cls, "onEvent", "onEvent(Lcom/alltrails/overlays/ui/foliage/FallFoliageMapKeyEvent;)V", 0, (byte) 20);
                    wceVar2.R0(adbVar3);
                    objO4 = adbVar3;
                }
                wceVar = wceVar2;
                o7lVar3 = o7lVar2;
                b(iacVar2, (Function1) ((dfh) objO4), o7lVar3, (t9c) uhlVarU.getValue(), wceVar, i3 & 896);
                wceVar.w(false);
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new z9c((byte) 0, i, i2, o7lVar3, tfgVar2, bpyVar2);
            }
        }
        tfgVar2 = tfgVar2;
        bpyVar2 = bpyVar2;
        wceVar = wceVar2;
        wceVar.w0();
        o7lVar3 = o7lVar2;
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new z9c((byte) 0, i, i2, o7lVar3, tfgVar2, bpyVar2);
        }
    }

    public static final void b(iac iacVar, Function1 function1, o7l o7lVar, t9c t9cVar, rk5 rk5Var, int i) {
        int i2;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-221728531);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(iacVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.j(function1) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.h(o7lVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar.j(t9cVar) ? 2048 : 1024;
        }
        if (wceVar.t0(i2 & 1, (i2 & 1171) != 1170)) {
            b39.a((k8) wceVar.n(b39.b), true, (phy) wceVar.n(b39.h), szr.K(-1204646109, wceVar, new kk7((byte) 17, (Object) o7lVar, (Object) t9cVar, (Object) iacVar, function1)), wceVar, 3120, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ee((byte) 19, i, (Object) iacVar, (Object) o7lVar, (Object) t9cVar, function1);
        }
    }

    public static final void c(iac iacVar, Function1 function1, rk5 rk5Var, int i) {
        ex8 ex8Var;
        boolean z = iacVar.c;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1491809334);
        int i2 = (wceVar.h(iacVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            int i3 = z ? R.string.accessibility_fall_foliage_pause : R.string.accessibility_fall_foliage_play;
            o7l o7lVarN = phw.n(l7l.b, y29.t);
            put putVar = new put(0);
            boolean z2 = (i2 & SyslogConstants.LOG_ALERT) == 32;
            Object objO0 = wceVar.o0();
            if (z2 || objO0 == qk5.a) {
                objO0 = new kp5(function1, (byte) 12);
                wceVar.R0(objO0);
            }
            o7l o7lVarC = b.c(o7lVarN, false, null, putVar, (Function0) objO0, 11);
            mok mokVarC = rj3.c(jy9.g, false);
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
            ofj ofjVar = ofj.p;
            if (z) {
                mx8 mx8Var = mx8.a;
                ex8Var = ex8.m;
            } else {
                mx8 mx8Var2 = mx8.a;
                ex8Var = ex8.q;
            }
            String strD0 = uq50.d0(wceVar, i3);
            m8g m8gVar = m8g.Small;
            mx8 mx8Var3 = zfx.a;
            ofjVar.o(ex8Var, strD0, null, m8gVar, f29.d, wceVar, 3072, 4);
            wceVar.w(true);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new aac(iacVar, function1, i, b);
        }
    }
}
