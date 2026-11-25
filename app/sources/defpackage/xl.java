package defpackage;

import android.os.Bundle;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xl implements a4e {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ xl(tfg tfgVar, String str, ycd ycdVar, j4y j4yVar, int i, Map map, uhl uhlVar) {
        this.d = tfgVar;
        this.e = str;
        this.f = ycdVar;
        this.g = j4yVar;
        this.c = i;
        this.h = map;
        this.i = uhlVar;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.b;
        pk5 pk5Var = qk5.a;
        Object obj5 = this.i;
        Object obj6 = this.h;
        Object obj7 = this.g;
        Object obj8 = this.f;
        Object obj9 = this.e;
        Object obj10 = this.d;
        switch (b) {
            case 0:
                tfg tfgVar = (tfg) obj10;
                String str = (String) obj9;
                ycd ycdVar = (ycd) obj8;
                j4y j4yVar = (j4y) obj7;
                Map map = (Map) obj6;
                uhl uhlVar = (uhl) obj5;
                int iIntValue = ((Integer) obj2).intValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((wzo) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    d3i d3iVar = (d3i) tfgVar.b.get(iIntValue);
                    String strName = d3iVar.b().name();
                    boolean zF = Intrinsics.f(strName, str);
                    l7l l7lVar = l7l.b;
                    if (zF || ((List) uhlVar.getValue()).contains(strName)) {
                        wceVar.F0(-1649178889);
                        boolean zF2 = wceVar.f(d3iVar.b().ordinal()) | wceVar.h(ycdVar);
                        Object objO0 = wceVar.o0();
                        if (zF2 || objO0 == pk5Var) {
                            objO0 = new dm(new a9(ycdVar, d3iVar, (byte) 2), (byte) 0);
                            wceVar.R0(objO0);
                        }
                        ycd ycdVar2 = (ycd) objO0;
                        boolean z = iIntValue == this.c;
                        Bundle bundle = (Bundle) map.get(d3iVar.b());
                        if (bundle == null) {
                            bundle = Bundle.EMPTY;
                        }
                        bundle.getClass();
                        j4yVar.getClass();
                        ycdVar2.getClass();
                        boolean zH = wceVar.h(j4yVar) | wceVar.h(bundle) | wceVar.h(ycdVar2);
                        Object objO1 = wceVar.o0();
                        if (zH || objO1 == pk5Var) {
                            objO1 = new jk8(j4yVar, bundle, ycdVar2, z);
                            wceVar.R0(objO1);
                        }
                        jk8 jk8Var = (jk8) objO1;
                        ((nqw) jk8Var.d).setValue(Boolean.valueOf(z));
                        d3iVar.a(jk8Var, phw.d(l7lVar, 1.0f), wceVar, 48);
                        wceVar.w(false);
                    } else {
                        wceVar.F0(-2131389661);
                        rj3.a(phw.d(l7lVar, 1.0f), wceVar, 6);
                        wceVar.w(false);
                    }
                } else {
                    wceVar.w0();
                }
                return Unit.a;
            default:
                Function1 function1 = (Function1) obj10;
                Function0 function0 = (Function0) obj9;
                h44 h44Var = (h44) obj8;
                ky1 ky1Var = (ky1) obj7;
                cph cphVar = (cph) obj6;
                dol dolVar = (dol) obj5;
                ((Integer) obj4).getClass();
                ((ic1) obj).getClass();
                ((nml) obj2).getClass();
                Unit unit = Unit.a;
                wce wceVar2 = (wce) ((rk5) obj3);
                boolean zH2 = wceVar2.h(function1);
                Object objO2 = wceVar2.o0();
                if (zH2 || objO2 == pk5Var) {
                    objO2 = new hv1((byte) 12, null, function1);
                    wceVar2.R0(objO2);
                }
                isg.k(wceVar2, unit, (Function2) objO2);
                boolean zH3 = wceVar2.h(function0);
                Object objO3 = wceVar2.o0();
                if (zH3 || objO3 == pk5Var) {
                    objO3 = new k6k(function0, (byte) 25);
                    wceVar2.R0(objO3);
                }
                yg8.b(0, 1, wceVar2, (Function0) objO3, false);
                dbg dbgVar = h44Var.a;
                boolean zJ = wceVar2.j(dolVar);
                Object objO4 = wceVar2.o0();
                if (zJ || objO4 == pk5Var) {
                    objO4 = new sj2(dolVar, (byte) 3);
                    wceVar2.R0(objO4);
                }
                Function1 function2 = (Function1) objO4;
                boolean zJ2 = wceVar2.j(dolVar);
                Object objO5 = wceVar2.o0();
                if (zJ2 || objO5 == pk5Var) {
                    objO5 = new sj2(dolVar, (byte) 4);
                    wceVar2.R0(objO5);
                }
                t4x t4xVar = ky1.P;
                cvt.j(ky1Var, cphVar, dbgVar, function2, (Function1) objO5, this.c, wceVar2, 8);
                return unit;
        }
    }

    public /* synthetic */ xl(Function1 function1, Function0 function0, h44 h44Var, ky1 ky1Var, cph cphVar, dol dolVar, int i) {
        this.d = function1;
        this.e = function0;
        this.f = h44Var;
        this.g = ky1Var;
        this.h = cphVar;
        this.i = dolVar;
        this.c = i;
    }
}
