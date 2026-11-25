package defpackage;

import androidx.fragment.app.Fragment;
import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bvj extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ycd j;
    public final /* synthetic */ MapDisplayFragment k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bvj(ycd ycdVar, Continuation continuation, MapDisplayFragment mapDisplayFragment, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ycdVar;
        this.k = mapDisplayFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        MapDisplayFragment mapDisplayFragment = this.k;
        ycd ycdVar = this.j;
        switch (b) {
            case 0:
                return new bvj(ycdVar, continuation, mapDisplayFragment, (byte) 0);
            case 1:
                return new bvj(ycdVar, continuation, mapDisplayFragment, (byte) 1);
            case 2:
                return new bvj(ycdVar, continuation, mapDisplayFragment, (byte) 2);
            default:
                return new bvj(ycdVar, continuation, mapDisplayFragment, (byte) 3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((bvj) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        MapDisplayFragment mapDisplayFragment = this.k;
        ycd ycdVar = this.j;
        Continuation continuation = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    avj avjVar = new avj(mapDisplayFragment, (byte) 0);
                    this.i = true;
                    if (ycdVar.collect(avjVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    avj avjVar2 = new avj(mapDisplayFragment, b2);
                    this.i = true;
                    if (ycdVar.collect(avjVar2, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    avj avjVar3 = new avj(mapDisplayFragment, (byte) 3);
                    this.i = true;
                    if (ycdVar.collect(avjVar3, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    tzf tzfVar = new tzf(continuation, (Fragment) mapDisplayFragment, (byte) 27);
                    this.i = true;
                    if (uq50.r(ycdVar, tzfVar, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
