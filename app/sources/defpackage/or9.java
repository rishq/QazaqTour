package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class or9 {
    public static final bv3 a = new bv3(2);
    public static final bv3 b = new bv3(3);

    public static o7l a(o7l o7lVar, qr9 qr9Var, lbo lboVar, boolean z, lgl lglVar, boolean z2, y3e y3eVar, y3e y3eVar2, boolean z3, int i) {
        if ((i & 4) != 0) {
            z = true;
        }
        boolean z4 = z;
        if ((i & 8) != 0) {
            lglVar = null;
        }
        return o7lVar.d(new lr9(qr9Var, lboVar, z4, lglVar, (i & 16) != 0 ? false : z2, (i & 32) != 0 ? a : y3eVar, (i & 64) != 0 ? b : y3eVar2, (i & 128) != 0 ? false : z3));
    }

    public static final qr9 b(rk5 rk5Var, Function1 function1) {
        uhl uhlVarN0 = al6.N0(function1, rk5Var);
        wce wceVar = (wce) rk5Var;
        Object objO0 = wceVar.o0();
        if (objO0 == qk5.a) {
            im8 im8Var = new im8(new vf(uhlVarN0, (byte) 23));
            wceVar.R0(im8Var);
            objO0 = im8Var;
        }
        return (qr9) objO0;
    }

    public static final long c(long j) {
        return p2j.D(Float.isNaN(ge20.d(j)) ? 0.0f : ge20.d(j), Float.isNaN(ge20.e(j)) ? 0.0f : ge20.e(j));
    }
}
