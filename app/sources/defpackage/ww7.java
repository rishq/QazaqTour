package defpackage;

import androidx.room.EmptyResultSetException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ww7 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public boolean i;
    public final /* synthetic */ bvt j;
    public final /* synthetic */ Function1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww7(bvt bvtVar, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.j = bvtVar;
        this.k = function1;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Function1 function1 = this.k;
        bvt bvtVar = this.j;
        switch (b) {
            case 0:
                return new ww7(continuation, bvtVar, function1);
            default:
                return new ww7(bvtVar, function1, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((ww7) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Function1 function1 = this.k;
        bvt bvtVar = this.j;
        Continuation continuation = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (z) {
                    if (z) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                zw7 zw7Var = new zw7(b2, bvtVar, continuation, function1);
                this.i = true;
                Object objY = bvtVar.y(false, zw7Var, this);
                return objY == vo6Var ? vo6Var : objY;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    obj = khg.z0(bvtVar, true, false, function1, this);
                    if (obj == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                if (obj != null) {
                    return obj;
                }
                throw new EmptyResultSetException("Query returned empty result set.");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww7(Continuation continuation, bvt bvtVar, Function1 function1) {
        super(2, continuation);
        this.j = bvtVar;
        this.k = function1;
    }
}
