package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class r7l implements PointerInputEventHandler {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ fbi c;
    public final /* synthetic */ xsq d;

    public r7l(fbi fbiVar, xsq xsqVar) {
        this.c = fbiVar;
        this.d = xsqVar;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(wsq wsqVar, Continuation continuation) {
        byte b = this.b;
        xsq xsqVar = this.d;
        fbi fbiVar = this.c;
        switch (b) {
            case 0:
                Object objE = sdy.e(wsqVar, new zsd(xsqVar, fbiVar, null), null, continuation, 11);
                return objE == vo6.COROUTINE_SUSPENDED ? objE : Unit.a;
            default:
                v5k v5kVar = new v5k((Object) fbiVar, (Object) xsqVar, (byte) 15);
                s7l s7lVar = new s7l(fbiVar, xsqVar, (byte) 0);
                s7l s7lVar2 = new s7l(fbiVar, xsqVar, (byte) 1);
                voh vohVar = new voh(fbiVar, xsqVar, (byte) 26);
                float f = tq9.a;
                Object objJ = bb20.j(wsqVar, new lq9((Function1) v5kVar, (Function2) vohVar, (Function0) s7lVar, (Function0) s7lVar2, (Continuation) null, (byte) 1), continuation);
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                if (objJ != vo6Var) {
                    objJ = Unit.a;
                }
                return objJ == vo6Var ? objJ : Unit.a;
        }
    }

    public r7l(xsq xsqVar, fbi fbiVar) {
        this.d = xsqVar;
        this.c = fbiVar;
    }
}
