package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public abstract class yor {
    public static final void a(tfg tfgVar, String str, Function1 function1, rk5 rk5Var, int i) {
        int i2;
        tfgVar.getClass();
        str.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1850424780);
        if ((i & 6) == 0) {
            i2 = (wceVar.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar.h(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar.j(function1) ? 256 : 128;
        }
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            b(tfgVar, new vd20(0L, 14L, d6e.B("https://", str, "/wmts/overlay/publicLands/{z}/{x}/{y}"), "public-lands-source"), 1.0d, function1, wceVar, ((i2 << 3) & 7168) | (i2 & 14) | 384);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new j0m((byte) 21, i, (Object) tfgVar, (Object) str, function1);
        }
    }

    public static final void b(final tfg tfgVar, final vd20 vd20Var, final double d, final Function1 function1, rk5 rk5Var, final int i) {
        int i2;
        tfg tfgVar2;
        vd20 vd20Var2;
        Function1 function2;
        wce wceVar;
        f6s f6sVarE;
        Function2 function3;
        tfgVar.getClass();
        List list = tfgVar.b;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1492753091);
        if ((i & 6) == 0) {
            i2 = (wceVar2.h(tfgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= wceVar2.h(vd20Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= wceVar2.d(d) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= wceVar2.j(function1) ? 2048 : 1024;
        }
        if (wceVar2.t0(i2 & 1, (i2 & 1171) != 1170)) {
            if (list.isEmpty()) {
                f6sVarE = wceVar2.E();
                if (f6sVarE == null) {
                    return;
                }
                final byte b = 0;
                function3 = new Function2() { // from class: xor
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        byte b2 = b;
                        int i3 = i;
                        switch (b2) {
                            case 0:
                                ((Integer) obj2).getClass();
                                yor.b(tfgVar, vd20Var, d, function1, (rk5) obj, p45.i0(i3 | 1));
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                yor.b(tfgVar, vd20Var, d, function1, (rk5) obj, p45.i0(i3 | 1));
                                break;
                        }
                        return Unit.a;
                    }
                };
            } else {
                tfgVar2 = tfgVar;
                vd20Var2 = vd20Var;
                function2 = function1;
                String str = vd20Var2.b;
                ce ceVar = new ce(vd20Var2, (byte) 3);
                wceVar2.G0(-1894474827);
                wceVar = wceVar2;
                ud20 ud20Var = (ud20) al6.K0(new Object[0], ud20.B, null, new ge(str, ceVar, (byte) 20), wceVar, 72, 0);
                wceVar.w(false);
                int i3 = i2 & 14;
                boolean z = i3 == 4;
                Object objO0 = wceVar.o0();
                byte b2 = 8;
                pk5 pk5Var = qk5.a;
                if (z || objO0 == pk5Var) {
                    wl wlVar = new wl(tfgVar2, b2);
                    y4c y4cVar = new y4c("match");
                    wlVar.invoke(y4cVar);
                    objO0 = y4cVar.c();
                    wceVar.R0(objO0);
                }
                b5c b5cVar = (b5c) objO0;
                boolean z2 = i3 == 4;
                Object objO1 = wceVar.o0();
                if (z2 || objO1 == pk5Var) {
                    ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar2));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((wor) it.next()).a);
                    }
                    y4c y4cVar2 = new y4c("in");
                    y4cVar2.e("mang_name");
                    y4cVar2.i(arrayList);
                    Unit unit = Unit.a;
                    objO1 = y4cVar2.c();
                    wceVar.R0(objO1);
                }
                b5c b5cVar2 = (b5c) objO1;
                Object objD = d6e.d(-700871750, -492369756, wceVar);
                if (objD == pk5Var) {
                    objD = new iyc();
                    wceVar.R0(objD);
                }
                wceVar.w(false);
                iyc iycVar = (iyc) objD;
                ((nqw) iycVar.F).setValue(new jdx("publicLands"));
                ((nqw) iycVar.i).setValue(new s05(b5cVar));
                ((nqw) iycVar.n).setValue(new rl9(d * 0.5d));
                ((nqw) iycVar.G).setValue(new lyc(b5cVar2));
                Unit unit2 = Unit.a;
                d0f.g(ud20Var, "public-lands-fill", iycVar, wceVar, 56);
                wceVar.w(false);
                if (function2 != null) {
                    wceVar.F0(-514888484);
                    boolean z3 = (i2 & 7168) == 2048;
                    Object objO2 = wceVar.o0();
                    if (z3 || objO2 == pk5Var) {
                        objO2 = new s5p(function2, (byte) 8);
                        wceVar.R0(objO2);
                    }
                    wv7.h("public-lands-fill", (Function2) objO2, wceVar, 6);
                    wceVar.w(false);
                } else {
                    wceVar.F0(-513957275);
                    wceVar.w(false);
                }
            }
            f6sVarE.d = function3;
        }
        tfgVar2 = tfgVar;
        vd20Var2 = vd20Var;
        function2 = function1;
        wceVar = wceVar2;
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            final byte b3 = 1;
            final tfg tfgVar3 = tfgVar2;
            final vd20 vd20Var3 = vd20Var2;
            final Function1 function4 = function2;
            function3 = new Function2() { // from class: xor
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = b3;
                    int i4 = i;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).getClass();
                            yor.b(tfgVar3, vd20Var3, d, function4, (rk5) obj, p45.i0(i4 | 1));
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            yor.b(tfgVar3, vd20Var3, d, function4, (rk5) obj, p45.i0(i4 | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function3;
        }
    }
}
