package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class b15 extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ ycd[] i;
    public final /* synthetic */ int j;
    public final /* synthetic */ AtomicInteger k;
    public final /* synthetic */ sm3 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b15(ycd[] ycdVarArr, int i, AtomicInteger atomicInteger, sm3 sm3Var, Continuation continuation) {
        super(2, continuation);
        this.i = ycdVarArr;
        this.j = i;
        this.k = atomicInteger;
        this.l = sm3Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new b15(this.i, this.j, this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((b15) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        AtomicInteger atomicInteger = this.k;
        sm3 sm3Var = this.l;
        try {
            if (!z) {
                hzg.W(obj);
                ycd[] ycdVarArr = this.i;
                int i = this.j;
                ycd ycdVar = ycdVarArr[i];
                a15 a15Var = new a15(sm3Var, i);
                this.h = true;
                if (ycdVar.collect(a15Var, this) == vo6Var) {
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
                sm3Var.close(null);
            }
            return Unit.a;
        } catch (Throwable th) {
            if (atomicInteger.decrementAndGet() == 0) {
                sm3Var.close(null);
            }
            throw th;
        }
    }
}
