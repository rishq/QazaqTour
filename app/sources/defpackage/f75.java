package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class f75 extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ Long i;
    public /* synthetic */ i1r j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f75(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = 3;
        Long l = (Long) obj;
        i1r i1rVar = (i1r) obj2;
        Continuation continuation = (Continuation) obj3;
        switch (this.h) {
            case 0:
                f75 f75Var = new f75(b, continuation, (byte) 0);
                f75Var.i = l;
                f75Var.j = i1rVar;
                return f75Var.invokeSuspend(Unit.a);
            case 1:
                f75 f75Var2 = new f75(b, continuation, (byte) 1);
                f75Var2.i = l;
                f75Var2.j = i1rVar;
                return f75Var2.invokeSuspend(Unit.a);
            case 2:
                f75 f75Var3 = new f75(b, continuation, (byte) 2);
                f75Var3.i = l;
                f75Var3.j = i1rVar;
                return f75Var3.invokeSuspend(Unit.a);
            default:
                f75 f75Var4 = new f75(b, continuation, b);
                f75Var4.i = l;
                f75Var4.j = i1rVar;
                return f75Var4.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                Long l = this.i;
                i1r i1rVar = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new ncr(l, i1rVar);
            case 1:
                Long l2 = this.i;
                i1r i1rVar2 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new ncr(l2, i1rVar2);
            case 2:
                Long l3 = this.i;
                i1r i1rVar3 = this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new ncr(l3, i1rVar3);
            default:
                Long l4 = this.i;
                i1r i1rVar4 = this.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new ncr(l4, i1rVar4);
        }
    }
}
