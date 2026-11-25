package defpackage;

import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class dvj extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ MapDisplayFragment j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dvj(MapDisplayFragment mapDisplayFragment, Continuation continuation, byte b) {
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
                return new dvj(mapDisplayFragment, continuation, (byte) 0);
            case 1:
                return new dvj(mapDisplayFragment, continuation, (byte) 1);
            case 2:
                return new dvj(mapDisplayFragment, continuation, (byte) 2);
            case 3:
                return new dvj(mapDisplayFragment, continuation, (byte) 3);
            default:
                return new dvj(mapDisplayFragment, continuation, (byte) 4);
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
            case 3:
                break;
        }
        return ((dvj) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        MapDisplayFragment mapDisplayFragment = this.j;
        byte b2 = 1;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    l8i viewLifecycleOwner = mapDisplayFragment.getViewLifecycleOwner();
                    viewLifecycleOwner.getClass();
                    k7i k7iVar = k7i.DESTROYED;
                    rv6 rv6Var = new rv6(mapDisplayFragment, continuation, (byte) 4);
                    this.i = true;
                    if (e78.Q(viewLifecycleOwner, k7iVar, rv6Var, this) == vo6Var) {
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
                    ycd ycdVar = mapDisplayFragment.getViewModel().K;
                    evj evjVar = new evj(mapDisplayFragment, continuation, (byte) 0);
                    this.i = true;
                    if (uq50.r(ycdVar, evjVar, this) == vo6Var2) {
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
                    g1s g1sVar = mapDisplayFragment.getViewModel().Z;
                    ql8 ql8Var = new ql8(mapDisplayFragment, (byte) 2);
                    this.i = true;
                    if (g1sVar.b.collect(ql8Var, this) == vo6Var3) {
                        return vo6Var3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                lr6.f();
                return null;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    l8i viewLifecycleOwner2 = mapDisplayFragment.getViewLifecycleOwner();
                    viewLifecycleOwner2.getClass();
                    k7i k7iVar2 = k7i.STARTED;
                    evj evjVar2 = new evj(mapDisplayFragment, continuation, b2);
                    this.i = true;
                    if (e78.Q(viewLifecycleOwner2, k7iVar2, evjVar2, this) == vo6Var4) {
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
            default:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                boolean z5 = this.i;
                if (!z5) {
                    hzg.W(obj);
                    g1s g1sVar2 = mapDisplayFragment.getViewModel().N;
                    lvj lvjVar = new lvj(mapDisplayFragment, null);
                    this.i = true;
                    if (uq50.r(g1sVar2, lvjVar, this) == vo6Var5) {
                        return vo6Var5;
                    }
                } else {
                    if (!z5) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
