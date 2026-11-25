package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dto extends lwx implements Function2 {
    public final /* synthetic */ byte h = 1;
    public boolean i;
    public final /* synthetic */ int j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dto(int i, List list, vyp vypVar, uhl uhlVar, fqw fqwVar, Continuation continuation) {
        super(2, continuation);
        this.j = i;
        this.k = list;
        this.l = vypVar;
        this.m = uhlVar;
        this.n = fqwVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.n;
        Object obj3 = this.m;
        Object obj4 = this.l;
        Object obj5 = this.k;
        switch (b) {
            case 0:
                return new dto((ycd) obj4, (AtomicInteger) obj3, (qcw) obj5, (f2w) obj2, this.j, continuation);
            default:
                return new dto(this.j, (List) obj5, (vyp) obj4, (uhl) obj3, (fqw) obj2, continuation);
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
        return ((dto) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        Object obj2 = this.l;
        Object obj3 = this.k;
        int i = this.j;
        Object obj4 = this.n;
        Object obj5 = this.m;
        switch (b) {
            case 0:
                qcw qcwVar = (qcw) obj3;
                AtomicInteger atomicInteger = (AtomicInteger) obj5;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                try {
                    if (!z) {
                        hzg.W(obj);
                        cto ctoVar = new cto((f2w) obj4, i, (byte) 0);
                        this.i = true;
                        if (((ycd) obj2).collect(ctoVar, this) == vo6Var) {
                            return vo6Var;
                        }
                    } else {
                        if (!z) {
                            k530.f("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        hzg.W(obj);
                    }
                    if (atomicInteger.decrementAndGet() == 0) {
                        qcwVar.close(null);
                    }
                    return Unit.a;
                } catch (Throwable th) {
                    if (atomicInteger.decrementAndGet() == 0) {
                        qcwVar.close(null);
                    }
                    throw th;
                }
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    ((uhl) obj5).setValue(Boolean.TRUE);
                    ((fqw) obj4).h(0.0f);
                    this.i = true;
                    if (cn1.I(600L, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                if (i == ((List) obj3).size() - 1) {
                    ((vyp) obj2).invoke();
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dto(ycd ycdVar, AtomicInteger atomicInteger, qcw qcwVar, f2w f2wVar, int i, Continuation continuation) {
        super(2, continuation);
        this.l = ycdVar;
        this.m = atomicInteger;
        this.n = f2wVar;
        this.j = i;
        this.k = qcwVar;
    }
}
