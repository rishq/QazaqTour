package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class x8b extends lwx implements Function2 {
    public boolean h;
    public final /* synthetic */ int i;
    public final /* synthetic */ long j;
    public final /* synthetic */ ce0 k;
    public final /* synthetic */ s39 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8b(int i, long j, ce0 ce0Var, s39 s39Var, Continuation continuation) {
        super(2, continuation);
        this.i = i;
        this.j = j;
        this.k = ce0Var;
        this.l = s39Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        return new x8b(this.i, this.j, this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((x8b) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        boolean z = this.h;
        if (!z) {
            hzg.W(obj);
            int i = this.i;
            if (i > -1) {
                y8b y8bVar = new y8b(this.j, i, this.k, false);
                m4w m4wVar = (m4w) this.l.d;
                this.h = true;
                if (m4wVar.emit(y8bVar, this) == vo6Var) {
                    return vo6Var;
                }
            }
        } else {
            if (!z) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }
}
