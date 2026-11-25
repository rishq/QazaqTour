package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hv1 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Function1 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hv1(byte b, Continuation continuation, Function1 function1) {
        super(2, continuation);
        this.h = b;
        this.i = function1;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new hv1((byte) 0, continuation, this.i);
            case 1:
                return new hv1((byte) 1, continuation, this.i);
            case 2:
                return new hv1((byte) 2, continuation, this.i);
            case 3:
                return new hv1((byte) 3, continuation, this.i);
            case 4:
                return new hv1((byte) 4, continuation, this.i);
            case 5:
                return new hv1((byte) 5, continuation, this.i);
            case 6:
                return new hv1((byte) 6, continuation, this.i);
            case 7:
                return new hv1((byte) 7, continuation, this.i);
            case 8:
                return new hv1((byte) 8, continuation, this.i);
            case 9:
                return new hv1((byte) 9, continuation, this.i);
            case 10:
                return new hv1((byte) 10, continuation, this.i);
            case 11:
                return new hv1((byte) 11, continuation, this.i);
            case 12:
                return new hv1((byte) 12, continuation, this.i);
            case 13:
                return new hv1(HttpConstants.CR, continuation, this.i);
            case 14:
                return new hv1((byte) 14, continuation, this.i);
            case 15:
                return new hv1((byte) 15, continuation, this.i);
            default:
                return new hv1((byte) 16, continuation, this.i);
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
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
            case 14:
                break;
            case 15:
                break;
        }
        return ((hv1) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        q3m q3mVar = q3m.b;
        Function1 function1 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(Boolean.FALSE);
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(ts1.a);
                break;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(kzt.a);
                break;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(q3mVar);
                break;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(vl9.a);
                break;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(odc.a);
                break;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(k7e.a);
                break;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(ds1.a);
                break;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(Boolean.FALSE);
                break;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(hti.CHEER);
                break;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(hti.CHECK);
                break;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(q3mVar);
                break;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(Boolean.TRUE);
                break;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(xqs.a);
                break;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(mss.a);
                break;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(ozt.a);
                break;
            default:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function1.invoke(m8l.a);
                break;
        }
        return Unit.a;
    }
}
