package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f400 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 2;
    public final /* synthetic */ n500 i;
    public /* synthetic */ long j;
    public boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f400(n500 n500Var, long j, boolean z, Continuation continuation) {
        super(2, continuation);
        this.i = n500Var;
        this.j = j;
        this.k = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        n500 n500Var = this.i;
        switch (b) {
            case 0:
                f400 f400Var = new f400(n500Var, continuation);
                f400Var.j = ((v30) obj).a;
                return f400Var;
            case 1:
                return new f400(this.i, this.j, this.k, continuation);
            default:
                return new f400(n500Var, this.j, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                v30 v30Var = (v30) obj;
                long j = v30Var.a;
                return ((f400) create(v30Var, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((f400) create((t1r) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((f400) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        n500 n500Var = this.i;
        switch (b) {
            case 0:
                long j = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.k;
                if (!z) {
                    hzg.W(obj);
                    this.j = j;
                    this.k = true;
                    if (n500Var.f.t(j, this) == vo6Var) {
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
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                n500Var.B6(this.j, this.k);
                return Unit.a;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.k;
                if (!z2) {
                    hzg.W(obj);
                    n500Var.k.a.b(new p200(Long.valueOf(this.j)));
                    this.k = true;
                    if (n500Var.E6(this) == vo6Var3) {
                        return vo6Var3;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f400(n500 n500Var, long j, Continuation continuation) {
        super(2, continuation);
        this.i = n500Var;
        this.j = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f400(n500 n500Var, Continuation continuation) {
        super(2, continuation);
        this.i = n500Var;
    }
}
