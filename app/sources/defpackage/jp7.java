package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jp7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ yq7 j;
    public final /* synthetic */ long k;
    public final /* synthetic */ boolean l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jp7(yq7 yq7Var, long j, boolean z, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = yq7Var;
        this.k = j;
        this.l = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new jp7(this.j, this.k, this.l, continuation, (byte) 0);
            default:
                return new jp7(this.j, this.k, this.l, continuation, (byte) 1);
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
        return ((jp7) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [ip7] */
    /* JADX WARN: Type inference failed for: r5v1, types: [ip7] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    final yq7 yq7Var = this.j;
                    dl dlVar = yq7Var.G;
                    final byte b = 0;
                    final long j = this.k;
                    final boolean z2 = this.l;
                    ?? r5 = new Function0() { // from class: ip7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b2 = b;
                            boolean z3 = z2;
                            long j2 = j;
                            yq7 yq7Var2 = yq7Var;
                            switch (b2) {
                                case 0:
                                    sp0 sp0Var = sp0.Photos;
                                    yq7Var2.t.c(new rnq(Boolean.valueOf(z3), Long.valueOf(j2), qp0.CustomRoute, sp0Var));
                                    break;
                                default:
                                    sp0 sp0Var2 = sp0.Reviews;
                                    yq7Var2.t.c(new rnq(Boolean.valueOf(z3), Long.valueOf(j2), qp0.CustomRoute, sp0Var2));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    this.i = true;
                    if (dlVar.g(j, r5, this) == vo6Var) {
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
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    final yq7 yq7Var2 = this.j;
                    dl dlVar2 = yq7Var2.G;
                    final byte b2 = 1;
                    final long j2 = this.k;
                    final boolean z4 = this.l;
                    ?? r6 = new Function0() { // from class: ip7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            byte b3 = b2;
                            boolean z5 = z4;
                            long j3 = j2;
                            yq7 yq7Var3 = yq7Var2;
                            switch (b3) {
                                case 0:
                                    sp0 sp0Var = sp0.Photos;
                                    yq7Var3.t.c(new rnq(Boolean.valueOf(z5), Long.valueOf(j3), qp0.CustomRoute, sp0Var));
                                    break;
                                default:
                                    sp0 sp0Var2 = sp0.Reviews;
                                    yq7Var3.t.c(new rnq(Boolean.valueOf(z5), Long.valueOf(j3), qp0.CustomRoute, sp0Var2));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                    this.i = true;
                    if (dlVar2.h(j2, r6, this) == vo6Var2) {
                        return vo6Var2;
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
