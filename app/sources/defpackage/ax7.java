package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ax7 extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ bvt j;
    public final /* synthetic */ Function1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ax7(byte b, bvt bvtVar, Continuation continuation, Function1 function1) {
        super(1, continuation);
        this.h = b;
        this.j = bvtVar;
        this.k = function1;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        Function1 function1 = this.k;
        bvt bvtVar = this.j;
        switch (b) {
            case 0:
                return new ax7((byte) 0, bvtVar, continuation, function1);
            default:
                return new ax7((byte) 1, bvtVar, continuation, function1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((ax7) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Function1 function1 = this.k;
        bvt bvtVar = this.j;
        Continuation continuation = null;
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
                zw7 zw7Var = new zw7((byte) 0, bvtVar, continuation, function1);
                this.i = true;
                Object objY = bvtVar.y(false, zw7Var, this);
                return objY == vo6Var ? vo6Var : objY;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                try {
                    if (!z2) {
                        hzg.W(obj);
                        bvtVar.c();
                        this.i = true;
                        obj = function1.invoke(this);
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
                    bvtVar.x();
                    bvtVar.t();
                    return obj;
                } catch (Throwable th) {
                    bvtVar.t();
                    throw th;
                }
        }
    }
}
