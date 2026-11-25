package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class nn6 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ wsq j;
    public final /* synthetic */ aky k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nn6(wsq wsqVar, aky akyVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = wsqVar;
        this.k = akyVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new nn6(this.j, this.k, continuation, (byte) 0);
            case 1:
                return new nn6(this.j, this.k, continuation, (byte) 1);
            default:
                return new nn6(this.j, this.k, continuation, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((nn6) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    this.i = true;
                    if (fti.M(this.j, this.k, this) == vo6Var) {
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
                Object obj2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    Object objJ = bb20.j(this.j, new ijj(this.k, null), this);
                    if (objJ != obj2) {
                        objJ = Unit.a;
                    }
                    if (objJ == obj2) {
                        return obj2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                Object obj3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    this.i = true;
                    final byte b = 0;
                    final aky akyVar = this.k;
                    gjj gjjVar = new gjj(akyVar, (byte) 0);
                    Function0 function0 = new Function0() { // from class: hjj
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b2 = b;
                            aky akyVar2 = akyVar;
                            switch (b2) {
                                case 0:
                                    akyVar2.onStop();
                                    break;
                                default:
                                    akyVar2.onCancel();
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    final byte b2 = 1;
                    Object objH = tq9.h(this.j, gjjVar, function0, new Function0() { // from class: hjj
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b3 = b2;
                            aky akyVar2 = akyVar;
                            switch (b3) {
                                case 0:
                                    akyVar2.onStop();
                                    break;
                                default:
                                    akyVar2.onCancel();
                                    break;
                            }
                            return Unit.a;
                        }
                    }, new pbf(akyVar, (byte) 22), this);
                    if (objH != obj3) {
                        objH = Unit.a;
                    }
                    if (objH == obj3) {
                        return obj3;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
