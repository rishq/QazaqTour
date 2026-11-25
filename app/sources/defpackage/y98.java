package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class y98 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public byte i;
    public /* synthetic */ boolean j;
    public final /* synthetic */ ca8 k;
    public final /* synthetic */ int l;
    public Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y98(ca8 ca8Var, int i, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = ca8Var;
        this.l = i;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        int i = this.l;
        ca8 ca8Var = this.k;
        switch (b) {
            case 0:
                y98 y98Var = new y98(ca8Var, i, continuation, (byte) 0);
                y98Var.j = ((Boolean) obj).booleanValue();
                return y98Var;
            default:
                y98 y98Var2 = new y98(ca8Var, i, continuation, (byte) 1);
                y98Var2.j = ((Boolean) obj).booleanValue();
                return y98Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        Continuation continuation = (Continuation) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((y98) create(bool, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0068  */
    /* JADX WARN: Code duplicated, block: B:23:0x006d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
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
        Throwable th;
        boolean z;
        s5x g0sVar;
        boolean z2;
        boolean z3;
        Object obj2;
        int iHashCode;
        byte b = this.h;
        int iIntValue = this.l;
        boolean z4 = "call to 'resume' before 'invoke' with coroutine";
        ca8 ca8Var = this.k;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                byte b2 = this.i;
                try {
                    if (b2 == 0) {
                        hzg.W(obj);
                        boolean z5 = this.j;
                        this.j = z5;
                        this.i = (byte) 1;
                        obj = ca8Var.h(z5, this);
                        z4 = z5;
                        if (obj == vo6Var) {
                            return vo6Var;
                        }
                    } else {
                        if (b2 != 1) {
                            if (b2 != 2) {
                                k530.f("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            z = this.j;
                            th = (Throwable) this.m;
                            hzg.W(obj);
                            iIntValue = ((Number) obj).intValue();
                            th = th;
                            z4 = z;
                            g0sVar = new g0s(th, iIntValue);
                            z2 = z4;
                            return new Pair(g0sVar, Boolean.valueOf(z2));
                        }
                        boolean z6 = this.j;
                        hzg.W(obj);
                        z4 = z6;
                    }
                    g0sVar = (s5x) obj;
                    z2 = z4;
                    break;
                } catch (Throwable th2) {
                    th = th2;
                    if (z4 != 0) {
                        rfw rfwVarC = ca8Var.c();
                        this.m = th;
                        this.j = z4;
                        this.i = (byte) 2;
                        Integer numA = rfwVarC.a();
                        if (numA != vo6Var) {
                            obj = numA;
                            th = th;
                            z = z4 ? 1 : 0;
                        }
                        return vo6Var;
                    }
                }
                return new Pair(g0sVar, Boolean.valueOf(z2));
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                byte b3 = this.i;
                if (b3 == 0) {
                    hzg.W(obj);
                    z3 = this.j;
                    this.j = z3;
                    this.i = (byte) 1;
                    obj = ((gax) ca8Var.j.getValue()).e(new v61(3, continuation, (byte) 21), this);
                    if (obj != vo6Var2) {
                    }
                    return vo6Var2;
                }
                if (b3 == 1) {
                    z3 = this.j;
                    hzg.W(obj);
                } else {
                    if (b3 != 2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj2 = this.m;
                    hzg.W(obj);
                }
                iIntValue = ((Number) obj).intValue();
                obj = obj2;
                if (obj != null) {
                    iHashCode = obj.hashCode();
                } else {
                    iHashCode = 0;
                }
                return new a68(iHashCode, iIntValue, obj);
                if (z3) {
                    rfw rfwVarC2 = ca8Var.c();
                    this.m = obj;
                    this.i = (byte) 2;
                    Integer numA2 = rfwVarC2.a();
                    if (numA2 != vo6Var2) {
                        Object obj3 = obj;
                        obj = numA2;
                        obj2 = obj3;
                        iIntValue = ((Number) obj).intValue();
                        obj = obj2;
                    }
                    return vo6Var2;
                }
                if (obj != null) {
                    iHashCode = obj.hashCode();
                } else {
                    iHashCode = 0;
                }
                return new a68(iHashCode, iIntValue, obj);
        }
    }
}
