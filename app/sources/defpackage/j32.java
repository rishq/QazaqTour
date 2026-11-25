package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class j32 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ vmd i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j32(vmd vmdVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = vmdVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new j32(this.i, continuation, (byte) 0);
            case 1:
                return new j32(this.i, continuation, (byte) 1);
            case 2:
                return new j32(this.i, continuation, (byte) 2);
            case 3:
                return new j32(this.i, continuation, (byte) 3);
            case 4:
                return new j32(this.i, continuation, (byte) 4);
            case 5:
                return new j32(this.i, continuation, (byte) 5);
            default:
                return new j32(this.i, continuation, (byte) 6);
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
        return ((j32) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        vmd vmdVar = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                vmd.a(vmdVar);
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                vmd.a(vmdVar);
                break;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                vmd.a(vmdVar);
                break;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                vmd.a(vmdVar);
                break;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                vmd.a(vmdVar);
                break;
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                vmd.a(vmdVar);
                break;
            default:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                vmd.a(vmdVar);
                break;
        }
        return Unit.a;
    }
}
