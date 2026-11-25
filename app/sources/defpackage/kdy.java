package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kdy extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ a4r i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kdy(a4r a4rVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = a4rVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        a4r a4rVar = this.i;
        switch (b) {
            case 0:
                return new kdy(a4rVar, continuation, (byte) 0);
            case 1:
                return new kdy(a4rVar, continuation, (byte) 1);
            case 2:
                return new kdy(a4rVar, continuation, (byte) 2);
            case 3:
                return new kdy(a4rVar, continuation, (byte) 3);
            case 4:
                return new kdy(a4rVar, continuation, (byte) 4);
            case 5:
                return new kdy(a4rVar, continuation, (byte) 5);
            default:
                return new kdy(a4rVar, continuation, (byte) 6);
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
        }
        return ((kdy) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        a4r a4rVar = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                a4rVar.c();
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                a4rVar.c();
                break;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                a4rVar.a();
                break;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                a4rVar.c();
                break;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                a4rVar.c();
                break;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                a4rVar.a();
                break;
            default:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                a4rVar.c();
                break;
        }
        return Unit.a;
    }
}
