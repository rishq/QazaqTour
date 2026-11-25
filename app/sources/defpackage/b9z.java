package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b9z extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ j9z j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b9z(j9z j9zVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = j9zVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        j9z j9zVar = this.j;
        switch (b) {
            case 0:
                return new b9z(j9zVar, continuation, (byte) 0);
            default:
                return new b9z(j9zVar, continuation, (byte) 1);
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
        return ((b9z) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        j9z j9zVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    j9zVar.g.f(y7e.d);
                    w8b w8bVar = new w8b(new atu(j9zVar.k, (byte) 3), (byte) 1);
                    vkm vkmVar = new vkm(j9zVar, (byte) 27);
                    this.i = true;
                    if (w8bVar.collect(vkmVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    yif yifVar = j9zVar.h;
                    hfe hfeVar = hfe.b;
                    this.i = true;
                    obj = ((zif) yifVar).b(hfeVar, this);
                    if (obj == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                if (!((Boolean) obj).booleanValue()) {
                    m8z m8zVar = j9zVar.f;
                    m8zVar.a.a(Boolean.valueOf(!((Boolean) m8zVar.c.b.getValue()).booleanValue()));
                }
                return Unit.a;
        }
    }
}
