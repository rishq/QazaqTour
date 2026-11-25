package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mc5 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Function0 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mc5(Function0 function0, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = function0;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Function0 function0 = this.i;
        switch (b) {
            case 0:
                return new mc5(function0, continuation, (byte) 0);
            case 1:
                return new mc5(function0, continuation, (byte) 1);
            case 2:
                return new mc5(function0, continuation, (byte) 2);
            case 3:
                return new mc5(function0, continuation, (byte) 3);
            case 4:
                return new mc5(function0, continuation, (byte) 4);
            case 5:
                return new mc5(function0, continuation, (byte) 5);
            case 6:
                return new mc5(function0, continuation, (byte) 6);
            case 7:
                return new mc5(function0, continuation, (byte) 7);
            case 8:
                return new mc5(function0, continuation, (byte) 8);
            case 9:
                return new mc5(function0, continuation, (byte) 9);
            case 10:
                return new mc5(function0, continuation, (byte) 10);
            case 11:
                return new mc5(function0, continuation, (byte) 11);
            case 12:
                return new mc5(function0, continuation, (byte) 12);
            case 13:
                return new mc5(function0, continuation, HttpConstants.CR);
            case 14:
                return new mc5(function0, continuation, (byte) 14);
            case 15:
                return new mc5(function0, continuation, (byte) 15);
            case 16:
                return new mc5(function0, continuation, (byte) 16);
            case 17:
                return new mc5(function0, continuation, (byte) 17);
            case 18:
                return new mc5(function0, continuation, (byte) 18);
            case 19:
                return new mc5(function0, continuation, (byte) 19);
            case 20:
                return new mc5(function0, continuation, (byte) 20);
            case 21:
                return new mc5(function0, continuation, (byte) 21);
            case 22:
                return new mc5(function0, continuation, (byte) 22);
            case 23:
                return new mc5(function0, continuation, (byte) 23);
            case 24:
                return new mc5(function0, continuation, (byte) 24);
            default:
                return new mc5(function0, continuation, (byte) 25);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((mc5) create((ar9) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((mc5) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Function0 function0 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 18:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 20:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            case 24:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
            default:
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                function0.invoke();
                break;
        }
        return Unit.a;
    }
}
