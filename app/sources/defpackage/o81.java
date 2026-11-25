package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.compose.runtime.a;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.UUID;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class o81 {
    public static final bx9 a = new bx9(qp.m, (byte) 0);
    public static final bx9 b = new bx9(qp.l, (byte) 0);

    /* JADX WARN: Code duplicated, block: B:101:0x0223  */
    /* JADX WARN: Code duplicated, block: B:102:0x0227  */
    /* JADX WARN: Code duplicated, block: B:104:0x024d  */
    /* JADX WARN: Code duplicated, block: B:107:0x0257  */
    /* JADX WARN: Code duplicated, block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:25:0x0047  */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0057  */
    /* JADX WARN: Code duplicated, block: B:33:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:53:0x010b  */
    /* JADX WARN: Code duplicated, block: B:54:0x010d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0115  */
    /* JADX WARN: Code duplicated, block: B:58:0x0117  */
    /* JADX WARN: Code duplicated, block: B:62:0x012f  */
    /* JADX WARN: Code duplicated, block: B:65:0x014c  */
    /* JADX WARN: Code duplicated, block: B:66:0x014e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0154  */
    /* JADX WARN: Code duplicated, block: B:70:0x0156  */
    /* JADX WARN: Code duplicated, block: B:76:0x0172  */
    /* JADX WARN: Code duplicated, block: B:79:0x0192  */
    /* JADX WARN: Code duplicated, block: B:80:0x0194  */
    /* JADX WARN: Code duplicated, block: B:84:0x019e  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:98:0x01fd  */
    public static final void a(ewq ewqVar, Function0 function0, fwq fwqVar, gh5 gh5Var, rk5 rk5Var, int i, int i2) {
        int i3;
        Function0 function1;
        boolean z;
        Function0 function2;
        f6s f6sVarE;
        Function0 function3;
        View view;
        j39 j39Var;
        String str;
        huh huhVar;
        a aVarC;
        uhl uhlVarN0;
        Object objO0;
        pk5 pk5Var;
        Object obj;
        UUID uuid;
        boolean zBooleanValue;
        Object objO1;
        int i4;
        String str2;
        boolean z2;
        bwq bwqVar;
        int i5;
        boolean z3;
        int i6;
        boolean z4;
        boolean zH;
        Object objO2;
        boolean z5;
        boolean z6;
        boolean zH2;
        Object objO3;
        boolean z7;
        boolean z8;
        Object obj2;
        boolean zJ;
        Object obj3;
        boolean zJ2;
        byte b2;
        Object obj4;
        boolean zJ3;
        Object obj5;
        vuh vuhVar;
        int i7;
        int i8;
        ewq ewqVar2 = ewqVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1772091631);
        if ((i & 6) == 0) {
            i3 = (wceVar.h(ewqVar2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                function1 = function0;
                i3 |= wceVar.j(function1) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if (wceVar.h(fwqVar)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i3 |= i8;
            }
            if ((i & 3072) == 0) {
                if (wceVar.j(gh5Var)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (wceVar.t0(i3 & 1, z)) {
                if (i9 != 0) {
                    function3 = null;
                } else {
                    function3 = function1;
                }
                view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
                j39Var = (j39) wceVar.n(lm5.h);
                str = (String) wceVar.n(a);
                huhVar = (huh) wceVar.n(lm5.n);
                aVarC = wceVar.c();
                uhlVarN0 = al6.N0(gh5Var, wceVar);
                Object[] objArr = new Object[0];
                objO0 = wceVar.o0();
                pk5Var = qk5.a;
                obj = objO0;
                if (objO0 == pk5Var) {
                    qp qpVar = qp.n;
                    wceVar.R0(qpVar);
                    obj = qpVar;
                }
                uuid = (UUID) al6.M0(objArr, (Function0) obj, wceVar, 48);
                zBooleanValue = ((Boolean) wceVar.n(b)).booleanValue();
                objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    i4 = i3;
                    z2 = true;
                    bwq bwqVar2 = new bwq(function3, fwqVar, str, view, j39Var, ewqVar2, uuid, zBooleanValue);
                    str2 = str;
                    ewqVar2 = ewqVar2;
                    bwqVar2.m(aVarC, new gh5(true, -297523940, new n81(bwqVar2, uhlVarN0, true ? 1 : 0)));
                    wceVar.R0(bwqVar2);
                    objO1 = bwqVar2;
                } else {
                    i4 = i3;
                    str2 = str;
                    z2 = true;
                }
                bwqVar = (bwq) objO1;
                boolean zJ4 = wceVar.j(bwqVar);
                i5 = i4 & SyslogConstants.LOG_ALERT;
                if (i5 == 32) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                boolean z9 = zJ4 | z3;
                i6 = i4 & 896;
                if (i6 == 256) {
                    z4 = z2;
                } else {
                    z4 = false;
                }
                zH = z9 | z4 | wceVar.h(str2) | wceVar.f(huhVar.ordinal());
                objO2 = wceVar.o0();
                if (zH || objO2 == pk5Var) {
                    objO2 = new h81(bwqVar, function3, fwqVar, str2, huhVar);
                    wceVar.R0(objO2);
                }
                isg.f(bwqVar, (Function1) objO2, wceVar);
                boolean zJ5 = wceVar.j(bwqVar);
                if (i5 == 32) {
                    z5 = z2;
                } else {
                    z5 = false;
                }
                boolean z10 = zJ5 | z5;
                if (i6 == 256) {
                    z6 = z2;
                } else {
                    z6 = false;
                }
                zH2 = z10 | z6 | wceVar.h(str2) | wceVar.f(huhVar.ordinal());
                objO3 = wceVar.o0();
                if (zH2 || objO3 == pk5Var) {
                    objO3 = new i81(bwqVar, function3, fwqVar, str2, huhVar);
                    wceVar.R0(objO3);
                }
                wceVar.l0((Function0) objO3);
                boolean zJ6 = wceVar.j(bwqVar);
                if ((i4 & 14) == 4) {
                    z7 = z2;
                } else {
                    z7 = false;
                }
                z8 = zJ6 | z7;
                Object objO4 = wceVar.o0();
                obj2 = objO4;
                if (z8 == 0 || objO4 == pk5Var) {
                    d81 d81Var = new d81(bwqVar, ewqVar2, (byte) 2);
                    wceVar.R0(d81Var);
                    obj2 = d81Var;
                }
                isg.f(ewqVar2, (Function1) obj2, wceVar);
                zJ = wceVar.j(bwqVar);
                Object objO5 = wceVar.o0();
                obj3 = objO5;
                if (zJ || objO5 == pk5Var) {
                    e0 e0Var = new e0(bwqVar, null, (byte) 27);
                    wceVar.R0(e0Var);
                    obj3 = e0Var;
                }
                isg.k(wceVar, bwqVar, (Function2) obj3);
                zJ2 = wceVar.j(bwqVar);
                Object objO6 = wceVar.o0();
                if (!zJ2 || objO6 == pk5Var) {
                    b2 = 0;
                    k81 k81Var = new k81(bwqVar, (byte) 0);
                    wceVar.R0(k81Var);
                    obj4 = k81Var;
                } else {
                    b2 = 0;
                    obj4 = objO6;
                }
                o7l o7lVarF = eo1.F(l7l.b, (Function1) obj4);
                zJ3 = wceVar.j(bwqVar) | wceVar.f(huhVar.ordinal());
                Object objO7 = wceVar.o0();
                obj5 = objO7;
                if (zJ3 || objO7 == pk5Var) {
                    l81 l81Var = new l81(bwqVar, huhVar, b2);
                    wceVar.R0(l81Var);
                    obj5 = l81Var;
                }
                mok mokVar = (mok) obj5;
                int iHashCode = Long.hashCode(wceVar.T);
                q2q q2qVarP = wceVar.p();
                o7l o7lVarF2 = e78.F(wceVar, o7lVarF);
                jk5.j0.getClass();
                vuhVar = ik5.b;
                wceVar.J0();
                if (wceVar.S) {
                    wceVar.o(vuhVar);
                } else {
                    wceVar.U0();
                }
                h7z.f(wceVar, mokVar, ik5.g);
                h7z.f(wceVar, q2qVarP, ik5.f);
                h7z.f(wceVar, Integer.valueOf(iHashCode), ik5.j);
                h7z.e(wceVar, ik5.k);
                h7z.f(wceVar, o7lVarF2, ik5.d);
                wceVar.w(z2);
                function2 = function3;
            } else {
                wceVar.w0();
                function2 = function1;
            }
            f6sVarE = wceVar.E();
            if (f6sVarE != null) {
                f6sVarE.d = new m81((byte) 0, i, i2, ewqVar2, function2, fwqVar, gh5Var);
            }
        }
        i3 |= 48;
        function1 = function0;
        if ((i & 384) == 0) {
            if (wceVar.h(fwqVar)) {
                i8 = 256;
            } else {
                i8 = 128;
            }
            i3 |= i8;
        }
        if ((i & 3072) == 0) {
            if (wceVar.j(gh5Var)) {
                i7 = 2048;
            } else {
                i7 = 1024;
            }
            i3 |= i7;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (wceVar.t0(i3 & 1, z)) {
            if (i9 != 0) {
                function3 = null;
            } else {
                function3 = function1;
            }
            view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
            j39Var = (j39) wceVar.n(lm5.h);
            str = (String) wceVar.n(a);
            huhVar = (huh) wceVar.n(lm5.n);
            aVarC = wceVar.c();
            uhlVarN0 = al6.N0(gh5Var, wceVar);
            Object[] objArr2 = new Object[0];
            objO0 = wceVar.o0();
            pk5Var = qk5.a;
            obj = objO0;
            if (objO0 == pk5Var) {
                qp qpVar2 = qp.n;
                wceVar.R0(qpVar2);
                obj = qpVar2;
            }
            uuid = (UUID) al6.M0(objArr2, (Function0) obj, wceVar, 48);
            zBooleanValue = ((Boolean) wceVar.n(b)).booleanValue();
            objO1 = wceVar.o0();
            if (objO1 == pk5Var) {
                i4 = i3;
                z2 = true;
                bwq bwqVar3 = new bwq(function3, fwqVar, str, view, j39Var, ewqVar2, uuid, zBooleanValue);
                str2 = str;
                ewqVar2 = ewqVar2;
                bwqVar3.m(aVarC, new gh5(true, -297523940, new n81(bwqVar3, uhlVarN0, true ? 1 : 0)));
                wceVar.R0(bwqVar3);
                objO1 = bwqVar3;
            } else {
                i4 = i3;
                str2 = str;
                z2 = true;
            }
            bwqVar = (bwq) objO1;
            boolean zJ7 = wceVar.j(bwqVar);
            i5 = i4 & SyslogConstants.LOG_ALERT;
            if (i5 == 32) {
                z3 = z2;
            } else {
                z3 = false;
            }
            boolean z11 = zJ7 | z3;
            i6 = i4 & 896;
            if (i6 == 256) {
                z4 = z2;
            } else {
                z4 = false;
            }
            zH = z11 | z4 | wceVar.h(str2) | wceVar.f(huhVar.ordinal());
            objO2 = wceVar.o0();
            if (zH) {
                objO2 = new h81(bwqVar, function3, fwqVar, str2, huhVar);
                wceVar.R0(objO2);
            } else {
                objO2 = new h81(bwqVar, function3, fwqVar, str2, huhVar);
                wceVar.R0(objO2);
            }
            isg.f(bwqVar, (Function1) objO2, wceVar);
            boolean zJ8 = wceVar.j(bwqVar);
            if (i5 == 32) {
                z5 = z2;
            } else {
                z5 = false;
            }
            boolean z12 = zJ8 | z5;
            if (i6 == 256) {
                z6 = z2;
            } else {
                z6 = false;
            }
            zH2 = z12 | z6 | wceVar.h(str2) | wceVar.f(huhVar.ordinal());
            objO3 = wceVar.o0();
            if (zH2) {
                objO3 = new i81(bwqVar, function3, fwqVar, str2, huhVar);
                wceVar.R0(objO3);
            } else {
                objO3 = new i81(bwqVar, function3, fwqVar, str2, huhVar);
                wceVar.R0(objO3);
            }
            wceVar.l0((Function0) objO3);
            boolean zJ9 = wceVar.j(bwqVar);
            if ((i4 & 14) == 4) {
                z7 = z2;
            } else {
                z7 = false;
            }
            z8 = zJ9 | z7;
            Object objO8 = wceVar.o0();
            obj2 = objO8;
            if (z8 == 0) {
                d81 d81Var2 = new d81(bwqVar, ewqVar2, (byte) 2);
                wceVar.R0(d81Var2);
                obj2 = d81Var2;
            } else {
                d81 d81Var3 = new d81(bwqVar, ewqVar2, (byte) 2);
                wceVar.R0(d81Var3);
                obj2 = d81Var3;
            }
            isg.f(ewqVar2, (Function1) obj2, wceVar);
            zJ = wceVar.j(bwqVar);
            Object objO9 = wceVar.o0();
            obj3 = objO9;
            if (zJ) {
                e0 e0Var2 = new e0(bwqVar, null, (byte) 27);
                wceVar.R0(e0Var2);
                obj3 = e0Var2;
            } else {
                e0 e0Var3 = new e0(bwqVar, null, (byte) 27);
                wceVar.R0(e0Var3);
                obj3 = e0Var3;
            }
            isg.k(wceVar, bwqVar, (Function2) obj3);
            zJ2 = wceVar.j(bwqVar);
            Object objO10 = wceVar.o0();
            if (zJ2) {
                b2 = 0;
                k81 k81Var2 = new k81(bwqVar, (byte) 0);
                wceVar.R0(k81Var2);
                obj4 = k81Var2;
            } else {
                b2 = 0;
                k81 k81Var3 = new k81(bwqVar, (byte) 0);
                wceVar.R0(k81Var3);
                obj4 = k81Var3;
            }
            o7l o7lVarF3 = eo1.F(l7l.b, (Function1) obj4);
            zJ3 = wceVar.j(bwqVar) | wceVar.f(huhVar.ordinal());
            Object objO11 = wceVar.o0();
            obj5 = objO11;
            if (zJ3) {
                l81 l81Var2 = new l81(bwqVar, huhVar, b2);
                wceVar.R0(l81Var2);
                obj5 = l81Var2;
            } else {
                l81 l81Var3 = new l81(bwqVar, huhVar, b2);
                wceVar.R0(l81Var3);
                obj5 = l81Var3;
            }
            mok mokVar2 = (mok) obj5;
            int iHashCode2 = Long.hashCode(wceVar.T);
            q2q q2qVarP2 = wceVar.p();
            o7l o7lVarF4 = e78.F(wceVar, o7lVarF3);
            jk5.j0.getClass();
            vuhVar = ik5.b;
            wceVar.J0();
            if (wceVar.S) {
                wceVar.o(vuhVar);
            } else {
                wceVar.U0();
            }
            h7z.f(wceVar, mokVar2, ik5.g);
            h7z.f(wceVar, q2qVarP2, ik5.f);
            h7z.f(wceVar, Integer.valueOf(iHashCode2), ik5.j);
            h7z.e(wceVar, ik5.k);
            h7z.f(wceVar, o7lVarF4, ik5.d);
            wceVar.w(z2);
            function2 = function3;
        } else {
            wceVar.w0();
            function2 = function1;
        }
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new m81((byte) 0, i, i2, ewqVar2, function2, fwqVar, gh5Var);
        }
    }

    public static final void b(zy zyVar, Function0 function0, fwq fwqVar, gh5 gh5Var, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(71005054);
        int i2 = i | 54;
        if (wceVar.t0(i2 & 1, (i2 & 9363) != 9362)) {
            zyVar = jy9.c;
            boolean zF = wceVar.f(fwqVar.f) | wceVar.h(null);
            Object objO0 = wceVar.o0();
            if (zF || objO0 == qk5.a) {
                objO0 = new hz();
                wceVar.R0(objO0);
            }
            a((hz) objO0, function0, fwqVar, gh5Var, wceVar, 3504, 0);
        } else {
            wceVar.w0();
        }
        zy zyVar2 = zyVar;
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new g81(zyVar2, function0, fwqVar, gh5Var, i);
        }
    }

    public static final boolean c(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
