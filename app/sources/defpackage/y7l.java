package defpackage;

import android.graphics.Typeface;
import android.text.Spannable;
import androidx.compose.runtime.b;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y7l implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ y7l(Object obj, Object obj2, byte b) {
        this.b = b;
        this.c = obj;
        this.d = obj2;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Typeface typefaceL;
        byte b = this.b;
        byte b2 = 11;
        byte b3 = 16;
        Continuation continuation = null;
        pk5 pk5Var = qk5.a;
        Object obj4 = this.d;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                o7l o7lVar = (o7l) obj;
                ((Integer) obj3).getClass();
                o7lVar.getClass();
                wce wceVar = (wce) ((rk5) obj2);
                wceVar.F0(-677614562);
                zv2 zv2Var = (zv2) wceVar.n(lm5.b);
                ew2 ew2Var = new ew2((List) obj5, (gmu) obj4);
                ((fw2) wceVar.n(lm5.c)).a.put(Integer.valueOf(ew2Var.d), ew2Var);
                boolean zJ = wceVar.j(ew2Var);
                Object objO0 = wceVar.o0();
                if (zJ || objO0 == pk5Var) {
                    objO0 = new qyj(ew2Var, b2);
                    wceVar.R0(objO0);
                }
                o7l o7lVarF = eo1.F(o7lVar, (Function1) objO0);
                boolean zJ2 = wceVar.j(zv2Var) | wceVar.j(ew2Var);
                Object objO1 = wceVar.o0();
                if (zJ2 || objO1 == pk5Var) {
                    objO1 = new v5k(zv2Var, ew2Var, b3);
                    wceVar.R0(objO1);
                }
                o7l o7lVarT = uq50.T(o7lVarF, (Function1) objO1);
                wceVar.C();
                return o7lVarT;
            case 1:
                Function0 function0 = (Function0) obj5;
                Function1 function1 = (Function1) obj4;
                ((Integer) obj3).getClass();
                wce wceVar2 = (wce) ((rk5) obj2);
                wceVar2.F0(759876635);
                Object objO2 = wceVar2.o0();
                if (objO2 == pk5Var) {
                    objO2 = pqw.b(function0);
                    wceVar2.R0(objO2);
                }
                w5x w5xVar = (w5x) objO2;
                Object objO3 = wceVar2.o0();
                if (objO3 == pk5Var) {
                    z1o z1oVar = (z1o) w5xVar.getValue();
                    long j = z1oVar.a;
                    objO3 = new hb1(z1oVar, ogv.b, new z1o(ogv.c), 8);
                    wceVar2.R0(objO3);
                }
                hb1 hb1Var = (hb1) objO3;
                Unit unit = Unit.a;
                boolean zJ3 = wceVar2.j(hb1Var);
                Object objO4 = wceVar2.o0();
                if (zJ3 || objO4 == pk5Var) {
                    objO4 = new ed1(w5xVar, hb1Var, continuation, b2);
                    wceVar2.R0(objO4);
                }
                isg.k(wceVar2, unit, (Function2) objO4);
                ue1 ue1Var = hb1Var.c;
                boolean zH = wceVar2.h(ue1Var);
                Object objO5 = wceVar2.o0();
                if (zH || objO5 == pk5Var) {
                    objO5 = new rd1(ue1Var, (byte) 27);
                    wceVar2.R0(objO5);
                }
                o7l o7lVar2 = (o7l) function1.invoke((Function0) objO5);
                wceVar2.C();
                return o7lVar2;
            case 2:
                Spannable spannable = (Spannable) obj5;
                t71 t71Var = (t71) obj4;
                nvw nvwVar = (nvw) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int iIntValue2 = ((Integer) obj3).intValue();
                gqd gqdVar = nvwVar.f;
                grd grdVar = nvwVar.c;
                if (grdVar == null) {
                    grdVar = grd.h;
                }
                crd crdVar = nvwVar.d;
                int i = crdVar != null ? crdVar.a : 0;
                drd drdVar = nvwVar.e;
                int i2 = drdVar != null ? drdVar.a : 65535;
                u71 u71Var = (u71) t71Var.c;
                m510 m510VarB = ((hqd) u71Var.f).b(gqdVar, grdVar, i, i2);
                if (m510VarB instanceof l510) {
                    Object obj6 = ((l510) m510VarB).b;
                    obj6.getClass();
                    typefaceL = (Typeface) obj6;
                } else {
                    hys hysVar = new hys(m510VarB, u71Var.k);
                    u71Var.k = hysVar;
                    typefaceL = hysVar.l();
                }
                spannable.setSpan(new jqd(typefaceL, (byte) 1), iIntValue, iIntValue2, 33);
                return Unit.a;
            default:
                m0c m0cVar = (m0c) obj5;
                lgl lglVar = (lgl) obj4;
                ((Integer) obj3).getClass();
                wce wceVar3 = (wce) ((rk5) obj2);
                wceVar3.F0(-102778667);
                Object objO6 = wceVar3.o0();
                if (objO6 == pk5Var) {
                    objO6 = isg.y(h.b, wceVar3);
                    wceVar3.R0(objO6);
                }
                to6 to6Var = (to6) objO6;
                Object objO7 = wceVar3.o0();
                if (objO7 == pk5Var) {
                    objO7 = b.d(null, vlf.t);
                    wceVar3.R0(objO7);
                }
                uhl uhlVar = (uhl) objO7;
                uhl uhlVarN0 = al6.N0(m0cVar, wceVar3);
                boolean zH2 = wceVar3.h(lglVar);
                Object objO8 = wceVar3.o0();
                if (zH2 || objO8 == pk5Var) {
                    objO8 = new mdw(uhlVar, lglVar, b3);
                    wceVar3.R0(objO8);
                }
                isg.f(lglVar, (Function1) objO8, wceVar3);
                boolean zJ4 = wceVar3.j(to6Var) | wceVar3.h(lglVar) | wceVar3.h(uhlVarN0);
                Object objO9 = wceVar3.o0();
                if (zJ4 || objO9 == pk5Var) {
                    objO9 = new ow9(to6Var, uhlVar, lglVar, uhlVarN0);
                    wceVar3.R0(objO9);
                }
                o7l o7lVarA = owx.a(l7l.b, lglVar, (PointerInputEventHandler) objO9);
                wceVar3.C();
                return o7lVarA;
        }
    }
}
