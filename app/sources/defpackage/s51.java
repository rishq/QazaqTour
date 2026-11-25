package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s51 implements PointerInputEventHandler {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ s51(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(wsq wsqVar, Continuation continuation) {
        byte b = this.b;
        byte b2 = 8;
        final byte b3 = 1;
        final byte b4 = 0;
        byte b5 = 2;
        Continuation continuation2 = null;
        Object obj = this.c;
        switch (b) {
            case 0:
                Object objJ = bb20.j(wsqVar, new r51((t51) obj, continuation2, b4), continuation);
                return objJ == vo6.COROUTINE_SUSPENDED ? objJ : Unit.a;
            case 1:
                final xp9 xp9Var = (xp9) obj;
                Object objI = tq9.i(wsqVar, new oq9(xp9Var, b5), new Function0() { // from class: nr9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b6 = b4;
                        xp9 xp9Var2 = xp9Var;
                        switch (b6) {
                            case 0:
                                xp9Var2.g = null;
                                ((nqw) xp9Var2.d).setValue(null);
                                xp9Var2.e.h(0.0f);
                                break;
                            default:
                                xp9Var2.g = null;
                                ((nqw) xp9Var2.d).setValue(null);
                                xp9Var2.e.h(0.0f);
                                break;
                        }
                        return Unit.a;
                    }
                }, new Function0() { // from class: nr9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b6 = b3;
                        xp9 xp9Var2 = xp9Var;
                        switch (b6) {
                            case 0:
                                xp9Var2.g = null;
                                ((nqw) xp9Var2.d).setValue(null);
                                xp9Var2.e.h(0.0f);
                                break;
                            default:
                                xp9Var2.g = null;
                                ((nqw) xp9Var2.d).setValue(null);
                                xp9Var2.e.h(0.0f);
                                break;
                        }
                        return Unit.a;
                    }
                }, new r07(xp9Var, b2), continuation);
                return objI == vo6.COROUTINE_SUSPENDED ? objI : Unit.a;
            case 2:
                final rp9 rp9Var = (rp9) obj;
                Object objI2 = tq9.i(wsqVar, new kiu(rp9Var, (byte) 12), new Function0() { // from class: rcv
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b6 = b4;
                        rp9 rp9Var2 = rp9Var;
                        switch (b6) {
                            case 0:
                                rp9Var2.c.invoke();
                                break;
                            default:
                                rp9Var2.d.invoke();
                                break;
                        }
                        return Unit.a;
                    }
                }, new Function0() { // from class: rcv
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        byte b6 = b3;
                        rp9 rp9Var2 = rp9Var;
                        switch (b6) {
                            case 0:
                                rp9Var2.c.invoke();
                                break;
                            default:
                                rp9Var2.d.invoke();
                                break;
                        }
                        return Unit.a;
                    }
                }, new sau(rp9Var, b2), continuation);
                return objI2 == vo6.COROUTINE_SUSPENDED ? objI2 : Unit.a;
            case 3:
                Object objJ2 = bb20.j(wsqVar, new rzh((bgx) obj, continuation2, b5), continuation);
                return objJ2 == vo6.COROUTINE_SUSPENDED ? objJ2 : Unit.a;
            case 4:
                Object objJ3 = bb20.j(wsqVar, new r51(new ylx(1, (ijy) obj, ijy.class, "tryShowContextMenu", "tryShowContextMenu-k-4lQ0M(J)V", 0, (byte) 7), continuation2, b5), continuation);
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                if (objJ3 != vo6Var) {
                    objJ3 = Unit.a;
                }
                return objJ3 == vo6Var ? objJ3 : Unit.a;
            default:
                lly llyVar = (lly) obj;
                Object objK = ln1.k(wsqVar, llyVar.A, llyVar.z, continuation);
                return objK == vo6.COROUTINE_SUSPENDED ? objK : Unit.a;
        }
    }
}
