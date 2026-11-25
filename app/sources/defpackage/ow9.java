package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ow9 implements PointerInputEventHandler {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ to6 c;
    public final /* synthetic */ uhl d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ uhl f;

    public ow9(hb1 hb1Var, to6 to6Var, hqw hqwVar, uhl uhlVar) {
        this.e = hb1Var;
        this.c = to6Var;
        this.f = hqwVar;
        this.d = uhlVar;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(wsq wsqVar, Continuation continuation) {
        byte b = this.b;
        uhl uhlVar = this.f;
        Object obj = this.e;
        switch (b) {
            case 0:
                ke20 ke20Var = new ke20();
                uwx uwxVar = (uwx) wsqVar;
                float fB = uwxVar.b() * 400.0f;
                oq9 oq9Var = new oq9(ke20Var, (byte) 3);
                hb1 hb1Var = (hb1) obj;
                to6 to6Var = this.c;
                lw9 lw9Var = new lw9(ke20Var, fB, hb1Var, to6Var, (hqw) uhlVar, this.d);
                x87 x87Var = new x87(ke20Var, to6Var, hb1Var, (byte) 11);
                float f = tq9.a;
                Object objJ = bb20.j(uwxVar, new lq9(oq9Var, x87Var, lw9Var, new ga9((byte) 17), (Continuation) null, (byte) 2), continuation);
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                if (objJ != vo6Var) {
                    objJ = Unit.a;
                }
                return objJ == vo6Var ? objJ : Unit.a;
            default:
                bly blyVar = new bly(this.c, this.d, (lgl) obj, null);
                kbx kbxVar = new kbx(uhlVar, (byte) 5);
                qxs qxsVar = sdy.a;
                Object objA0 = al6.a0(new kn6(wsqVar, blyVar, kbxVar, new a4r(wsqVar), null), continuation);
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                if (objA0 != vo6Var2) {
                    objA0 = Unit.a;
                }
                return objA0 == vo6Var2 ? objA0 : Unit.a;
        }
    }

    public ow9(to6 to6Var, uhl uhlVar, lgl lglVar, uhl uhlVar2) {
        this.c = to6Var;
        this.d = uhlVar;
        this.e = lglVar;
        this.f = uhlVar2;
    }
}
