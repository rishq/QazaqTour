package defpackage;

import java.util.UUID;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class mbp extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ybp j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mbp(ybp ybpVar, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ybpVar;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new mbp(this.j, this.k, continuation, (byte) 0);
            default:
                return new mbp(this.j, this.k, continuation, (byte) 1);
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
        return ((mbp) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        long j = this.k;
        ybp ybpVar = this.j;
        switch (b) {
            case 0:
                wvh wvhVar = ybpVar.a;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    y830 y830Var = (y830) wvhVar.get();
                    UUID uuidW = x9j.W(j);
                    y830Var.getClass();
                    c86 c86VarA = c86.a(y830Var, uuidW);
                    ((i930) y830Var.d).a.execute(c86VarA);
                    if (c86VarA.b().isDone()) {
                        return lbp.a;
                    }
                    Object obj2 = wvhVar.get();
                    obj2.getClass();
                    y830 y830Var2 = (y830) obj2;
                    y830Var2.d.a(new v64(y830Var2, x9j.W(j)));
                    kv8 kv8Var = ybpVar.j;
                    this.i = true;
                    if (kv8Var.a(j, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return kbp.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    kv8 kv8Var2 = ybpVar.j;
                    this.i = true;
                    if (kv8Var2.a(j, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
