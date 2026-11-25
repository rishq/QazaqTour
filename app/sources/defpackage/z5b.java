package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class z5b extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z5b(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                z5b z5bVar = new z5b(2, continuation, (byte) 0);
                z5bVar.i = obj;
                return z5bVar;
            case 1:
                z5b z5bVar2 = new z5b(2, continuation, (byte) 1);
                z5bVar2.i = obj;
                return z5bVar2;
            default:
                z5b z5bVar3 = new z5b(2, continuation, (byte) 2);
                z5bVar3.i = obj;
                return z5bVar3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((z5b) create((sm2) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((z5b) create((j6s) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((z5b) create((h5w) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                sm2 sm2Var = (sm2) this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return sm2Var;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(((j6s) this.i) == j6s.ShutDown);
            default:
                h5w h5wVar = (h5w) this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(h5wVar != h5w.START);
        }
    }
}
