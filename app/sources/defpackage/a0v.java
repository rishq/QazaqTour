package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class a0v implements PointerInputEventHandler {
    public final /* synthetic */ float b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ to6 d;
    public final /* synthetic */ fqw e;
    public final /* synthetic */ fqw f;
    public final /* synthetic */ hb1 g;

    public a0v(float f, Function1 function1, to6 to6Var, fqw fqwVar, fqw fqwVar2, hb1 hb1Var) {
        this.b = f;
        this.c = function1;
        this.d = to6Var;
        this.e = fqwVar;
        this.f = fqwVar2;
        this.g = hb1Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(wsq wsqVar, Continuation continuation) {
        final float f = this.b;
        final Function1 function1 = this.c;
        final to6 to6Var = this.d;
        final fqw fqwVar = this.e;
        final fqw fqwVar2 = this.f;
        final hb1 hb1Var = this.g;
        Object objE = sdy.e(wsqVar, null, new Function1() { // from class: zzu
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                z1o z1oVar = (z1o) obj;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (z1oVar.a >> 32));
                fqw fqwVar3 = fqwVar;
                function1.invoke(Float.valueOf((Math.abs((f * 2.0f) + (fqwVar3.g() - Float.intBitsToFloat((int) (z1oVar.a >> 32)))) / fqwVar2.g()) * (fIntBitsToFloat > fqwVar3.g() ? 1 : -1)));
                ln1.f0(to6Var, null, null, new ea(hb1Var, null, (byte) 20), 3);
                return Unit.a;
            }
        }, continuation, 7);
        return objE == vo6.COROUTINE_SUSPENDED ? objE : Unit.a;
    }
}
