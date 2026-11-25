package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class n4y extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ ywh j;
    public final /* synthetic */ j4y k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n4y(ywh ywhVar, j4y j4yVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ywhVar;
        this.k = j4yVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new n4y(this.j, this.k, continuation, (byte) 0);
            case 1:
                return new n4y(this.j, this.k, continuation, (byte) 1);
            default:
                return new n4y(this.j, this.k, continuation, (byte) 2);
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
        return ((n4y) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        j4y j4yVar = this.k;
        final ywh ywhVar = this.j;
        final byte b2 = 1;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    final byte b3 = 0;
                    cgu cguVarN0 = ut3.N0(new Function0() { // from class: m4y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b4 = b3;
                            boolean z2 = true;
                            ywh ywhVar2 = ywhVar;
                            switch (b4) {
                                case 0:
                                    return Boolean.valueOf(ywhVar2.d.k() == 0 && ywhVar2.d.l() == 0);
                                case 1:
                                    return Boolean.valueOf(ywhVar2.h.b());
                                default:
                                    if (!ywhVar2.d() && !ywhVar2.c()) {
                                        z2 = false;
                                    }
                                    return Boolean.valueOf(z2);
                            }
                        }
                    });
                    k4y k4yVar = new k4y(j4yVar, (byte) 3);
                    this.i = true;
                    if (cguVarN0.collect(k4yVar, this) == vo6Var) {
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
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    cgu cguVarN1 = ut3.N0(new Function0() { // from class: m4y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b4 = b2;
                            boolean z3 = true;
                            ywh ywhVar2 = ywhVar;
                            switch (b4) {
                                case 0:
                                    return Boolean.valueOf(ywhVar2.d.k() == 0 && ywhVar2.d.l() == 0);
                                case 1:
                                    return Boolean.valueOf(ywhVar2.h.b());
                                default:
                                    if (!ywhVar2.d() && !ywhVar2.c()) {
                                        z3 = false;
                                    }
                                    return Boolean.valueOf(z3);
                            }
                        }
                    });
                    k4y k4yVar2 = new k4y(j4yVar, (byte) 4);
                    this.i = true;
                    if (cguVarN1.collect(k4yVar2, this) == vo6Var2) {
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
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    final byte b4 = 2;
                    cgu cguVarN2 = ut3.N0(new Function0() { // from class: m4y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b5 = b4;
                            boolean z4 = true;
                            ywh ywhVar2 = ywhVar;
                            switch (b5) {
                                case 0:
                                    return Boolean.valueOf(ywhVar2.d.k() == 0 && ywhVar2.d.l() == 0);
                                case 1:
                                    return Boolean.valueOf(ywhVar2.h.b());
                                default:
                                    if (!ywhVar2.d() && !ywhVar2.c()) {
                                        z4 = false;
                                    }
                                    return Boolean.valueOf(z4);
                            }
                        }
                    });
                    k4y k4yVar3 = new k4y(j4yVar, (byte) 5);
                    this.i = true;
                    if (cguVarN2.collect(k4yVar3, this) == vo6Var3) {
                        return vo6Var3;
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
