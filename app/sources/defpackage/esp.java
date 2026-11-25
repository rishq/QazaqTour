package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class esp extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ m7i k;
    public final /* synthetic */ k7i l;
    public final /* synthetic */ Function2 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ esp(m7i m7iVar, k7i k7iVar, Function2 function2, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = m7iVar;
        this.l = k7iVar;
        this.m = function2;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                esp espVar = new esp(this.k, this.l, this.m, continuation, (byte) 0);
                espVar.j = obj;
                return espVar;
            default:
                esp espVar2 = new esp(this.k, this.l, this.m, continuation, (byte) 1);
                espVar2.j = obj;
                return espVar2;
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
        return ((esp) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        Throwable th;
        u7i u7iVar;
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (z) {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    u7iVar = (u7i) this.j;
                    try {
                        hzg.W(obj);
                        u7iVar.a();
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        u7iVar.a();
                        throw th;
                    }
                }
                hzg.W(obj);
                m7h m7hVar = (m7h) ((to6) this.j).getCoroutineContext().get(hct.j);
                if (m7hVar == null) {
                    k530.f("when[State] methods should have a parent job");
                    return null;
                }
                dsp dspVar = new dsp();
                u7i u7iVar2 = new u7i(this.k, this.l, dspVar.b, m7hVar);
                try {
                    Function2 function2 = this.m;
                    this.j = u7iVar2;
                    this.i = true;
                    obj = ln1.K0(dspVar, function2, this);
                    if (obj == vo6Var) {
                        return vo6Var;
                    }
                    u7iVar = u7iVar2;
                    u7iVar.a();
                    return obj;
                } catch (Throwable th3) {
                    th = th3;
                    u7iVar = u7iVar2;
                    u7iVar.a();
                    throw th;
                }
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    to6 to6Var = (to6) this.j;
                    pi9 pi9Var = pi9.a;
                    zhf zhfVar = boj.a.e;
                    doa doaVar = new doa(this.k, this.l, to6Var, this.m, null);
                    this.i = true;
                    if (ln1.K0(zhfVar, doaVar, this) == vo6Var2) {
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
