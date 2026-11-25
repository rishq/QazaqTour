package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hwj extends lwx implements y3e {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hwj() {
        super(3, null);
        this.h = (byte) 0;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = 3;
        Continuation continuation = (Continuation) obj3;
        switch (this.h) {
            case 0:
                hwj hwjVar = new hwj(i, continuation, (byte) 0);
                hwjVar.i = obj;
                hwjVar.j = obj2;
                return hwjVar.invokeSuspend(Unit.a);
            default:
                hwj hwjVar2 = new hwj(i, continuation, (byte) 1);
                hwjVar2.i = obj;
                hwjVar2.j = obj2;
                return hwjVar2.invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                Object obj2 = this.i;
                Object obj3 = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Boolean bool = (Boolean) obj3;
                bool.booleanValue();
                return new Pair((jrj) obj2, bool);
            default:
                Object obj4 = this.i;
                Object obj5 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return new q8z(((Number) obj4).intValue(), (p8z) obj5);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hwj(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }
}
