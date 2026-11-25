package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class bv3 extends lwx implements y3e {
    public final /* synthetic */ byte h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bv3(byte b) {
        super(3, null);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.h) {
            case 0:
                return new bv3(3, (Continuation) obj3, (byte) 0).invokeSuspend(Unit.a);
            case 1:
                long j = ((z1o) obj2).a;
                return new bv3(3, (Continuation) obj3, (byte) 1).invokeSuspend(Unit.a);
            case 2:
                long j2 = ((z1o) obj2).a;
                return new bv3(3, (Continuation) obj3, (byte) 2).invokeSuspend(Unit.a);
            default:
                ((Number) obj2).floatValue();
                return new bv3(3, (Continuation) obj3, (byte) 3).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                break;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                break;
            default:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bv3(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }
}
