package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kn7 extends lwx implements Function2 {
    public /* synthetic */ Object h;
    public final /* synthetic */ yq7 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kn7(yq7 yq7Var, Continuation continuation) {
        super(2, continuation);
        this.i = yq7Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        kn7 kn7Var = new kn7(this.i, continuation);
        kn7Var.h = obj;
        return kn7Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((kn7) create((ih7) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        dm7 dm7Var;
        ih7 ih7Var = (ih7) this.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        hzg.W(obj);
        Continuation continuation = null;
        if (ih7Var != null) {
            boolean z = ih7Var instanceof hh7;
            yq7 yq7Var = this.i;
            if (z) {
                dm7Var = new dm7(((hh7) ih7Var).a);
            } else if (ih7Var instanceof gh7) {
                yq7Var.p1(((gh7) ih7Var).a);
                dm7Var = null;
            }
            if (dm7Var != null) {
                dl20 dl20Var = yq7Var.h;
                dl20Var.getClass();
                qxa qxaVar = dl20Var.c;
                if (qxaVar != null) {
                    ((p8b) qxaVar).b(dm7Var);
                }
                ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) dm7Var, continuation, (byte) 29), 3);
            }
            return Unit.a;
        }
        k530.a();
        return null;
    }
}
