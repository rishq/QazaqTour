package defpackage;

import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class evj extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ MapDisplayFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ evj(MapDisplayFragment mapDisplayFragment, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = mapDisplayFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        MapDisplayFragment mapDisplayFragment = this.j;
        switch (b) {
            case 0:
                evj evjVar = new evj(mapDisplayFragment, continuation, (byte) 0);
                evjVar.i = obj;
                return evjVar;
            default:
                evj evjVar2 = new evj(mapDisplayFragment, continuation, (byte) 1);
                evjVar2.i = obj;
                return evjVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((evj) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((evj) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        MapDisplayFragment mapDisplayFragment = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                Pair pair = (Pair) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                mapDisplayFragment.configureScaleBarPlugin(((Boolean) pair.b).booleanValue(), ((Boolean) pair.c).booleanValue());
                break;
            default:
                to6 to6Var = (to6) obj2;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Continuation continuation = null;
                ln1.f0(to6Var, null, null, new dvj(mapDisplayFragment, continuation, (byte) 1), 3);
                ln1.f0(to6Var, null, null, new dvj(mapDisplayFragment, continuation, (byte) 2), 3);
                ln1.f0(to6Var, null, null, new fvj(mapDisplayFragment, null, (byte) 0), 3);
                ln1.f0(to6Var, null, null, new fvj(mapDisplayFragment, null, (byte) 1), 3);
                break;
        }
        return Unit.a;
    }
}
