package defpackage;

import androidx.compose.runtime.b;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ub1 {
    public static final qzw a = uq50.b0(0.0f, 7, null);
    public static final qzw b;
    public static final qzw c;

    static {
        Map map = hp20.a;
        b = uq50.b0(0.0f, 3, new fp9(0.4f));
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        Float.floatToRawIntBits(1.0f);
        c = uq50.b0(0.0f, 3, new mug(4294967297L));
    }

    public static final w5x a(float f, j210 j210Var, String str, rk5 rk5Var, int i, int i2) {
        te1 te1Var = j210Var;
        if ((i2 & 2) != 0) {
            te1Var = b;
        }
        te1 te1Var2 = te1Var;
        if ((i2 & 4) != 0) {
            str = "DpAnimation";
        }
        int i3 = i << 6;
        return d(new fp9(f), szr.g, te1Var2, null, str, null, rk5Var, (i & 14) | ((i << 3) & 896) | (57344 & i3) | (i3 & 458752), 8);
    }

    public static final w5x b(float f, te1 te1Var, String str, rk5 rk5Var, int i, int i2) {
        te1 te1Var2;
        int i3 = i2 & 2;
        qzw qzwVar = a;
        if (i3 != 0) {
            te1Var = qzwVar;
        }
        if ((i2 & 8) != 0) {
            str = "FloatAnimation";
        }
        String str2 = str;
        if (te1Var == qzwVar) {
            wce wceVar = (wce) rk5Var;
            wceVar.F0(1144115775);
            boolean z = (((i & 896) ^ 384) > 256 && wceVar.e(0.01f)) || (i & 384) == 256;
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                objO0 = uq50.b0(0.0f, 3, Float.valueOf(0.01f));
                wceVar.R0(objO0);
            }
            wceVar.C();
            te1Var2 = (qzw) objO0;
        } else {
            wce wceVar2 = (wce) rk5Var;
            wceVar2.F0(1144225701);
            wceVar2.C();
            te1Var2 = te1Var;
        }
        int i4 = i << 3;
        return d(Float.valueOf(f), szr.e, te1Var2, null, str2, null, rk5Var, (i & 14) | (57344 & i4) | (i4 & 458752), 0);
    }

    public static final w5x c(long j, j210 j210Var, Function1 function1, rk5 rk5Var, int i, int i2) {
        te1 te1Var = j210Var;
        if ((i2 & 2) != 0) {
            te1Var = c;
        }
        te1 te1Var2 = te1Var;
        String str = (i2 & 4) != 0 ? "IntOffsetAnimation" : "selectedTierOffset";
        if ((i2 & 8) != 0) {
            function1 = null;
        }
        return d(new mug(j), szr.k, te1Var2, null, str, function1, rk5Var, ((i << 3) & 896) | ((i << 6) & 57344), 8);
    }

    public static final w5x d(Object obj, o210 o210Var, te1 te1Var, Float f, String str, Function1 function1, rk5 rk5Var, int i, int i2) {
        ch4 ch4Var;
        hb1 hb1Var;
        Float f2 = (i2 & 8) != 0 ? null : f;
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        pk5 pk5Var = qk5.a;
        if (objO0 == pk5Var) {
            objO0 = b.d(null, vlf.t);
            wceVar.R0(objO0);
        }
        uhl uhlVar = (uhl) objO0;
        Object objO1 = wceVar.o0();
        if (objO1 == pk5Var) {
            objO1 = new hb1(obj, o210Var, f2);
            wceVar.R0(objO1);
        }
        hb1 hb1Var2 = (hb1) objO1;
        uhl uhlVarN0 = al6.N0(function1, wceVar);
        if (f2 != null && (te1Var instanceof qzw)) {
            qzw qzwVar = (qzw) te1Var;
            if (!Intrinsics.f(qzwVar.c, f2)) {
                te1Var = new qzw(qzwVar.a, qzwVar.b, f2);
            }
        }
        uhl uhlVarN1 = al6.N0(te1Var, wceVar);
        Object objO2 = wceVar.o0();
        if (objO2 == pk5Var) {
            objO2 = ut3.I(-1, null, null, 6);
            wceVar.R0(objO2);
        }
        ch4 ch4Var2 = (ch4) objO2;
        byte b2 = 0;
        boolean zJ = wceVar.j(ch4Var2) | ((((i & 14) ^ 6) > 4 && wceVar.j(obj)) || (i & 6) == 4);
        Object objO3 = wceVar.o0();
        if (zJ || objO3 == pk5Var) {
            objO3 = new sb1(ch4Var2, obj, b2);
            wceVar.R0(objO3);
        }
        wceVar.l0((Function0) objO3);
        boolean zJ2 = wceVar.j(ch4Var2) | wceVar.j(hb1Var2) | wceVar.h(uhlVarN1) | wceVar.h(uhlVarN0);
        Object objO4 = wceVar.o0();
        if (zJ2 || objO4 == pk5Var) {
            ch4Var = ch4Var2;
            hb1Var = hb1Var2;
            tb1 tb1Var = new tb1(ch4Var, hb1Var, uhlVarN1, uhlVarN0, null);
            wceVar.R0(tb1Var);
            objO4 = tb1Var;
        } else {
            ch4Var = ch4Var2;
            hb1Var = hb1Var2;
        }
        isg.k(wceVar, ch4Var, (Function2) objO4);
        w5x w5xVar = (w5x) uhlVar.getValue();
        return w5xVar == null ? hb1Var.c : w5xVar;
    }
}
