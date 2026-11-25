package defpackage;

import com.alltrails.alltrails.R;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class sqg extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ uqg j;
    public final /* synthetic */ long k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sqg(uqg uqgVar, long j, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = uqgVar;
        this.k = j;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new sqg(this.j, this.k, continuation, (byte) 0);
            default:
                return new sqg(this.j, this.k, continuation, (byte) 1);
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
        return ((sqg) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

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
        Object objK0;
        Object value;
        Object objA;
        Object objK1;
        byte b = this.h;
        uqg uqgVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    uqgVar.H6();
                    opg opgVar = uqgVar.d;
                    this.i = true;
                    objK0 = ln1.K0(opgVar.e, new npg(opgVar, this.k, null, (byte) 0), this);
                    if (objK0 == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objK0 = obj;
                }
                y7h y7hVar = (y7h) objK0;
                if (y7hVar != null) {
                    if (y7hVar instanceof w7h) {
                        uqgVar.J6(R.string.challenges_toast_joined_offline_message);
                    } else if (y7hVar instanceof v7h) {
                        uqgVar.J6(R.string.challenges_toast_joined_error_message);
                    } else if (y7hVar instanceof x7h) {
                        ld4 ld4Var = ((x7h) y7hVar).a;
                        uqgVar.c.c(Boolean.FALSE, "auto_join_challenge");
                        uqgVar.K6(new uxd(ld4Var, uqgVar, (byte) 17));
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    uqgVar.B6();
                    e6x e6xVar = uqgVar.m;
                    do {
                        value = e6xVar.getValue();
                        objA = (yrg) value;
                        if (objA instanceof prg) {
                            prg prgVar = (prg) objA;
                            frg frgVar = prgVar.n;
                            if (frgVar instanceof erg) {
                                erg ergVar = (erg) frgVar;
                                objA = prg.a(prgVar, null, null, null, null, false, false, new erg(ergVar.a, ergVar.b, true), null, null, 57343);
                            } else {
                                objA = prgVar;
                            }
                        }
                    } while (!e6xVar.k(value, objA));
                    opg opgVar2 = uqgVar.d;
                    this.i = true;
                    objK1 = ln1.K0(opgVar2.e, new npg(opgVar2, this.k, null, (byte) 1), this);
                    if (objK1 == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objK1 = obj;
                }
                q2i q2iVar = (q2i) objK1;
                if (q2iVar != null) {
                    if (q2iVar instanceof o2i) {
                        uqgVar.J6(R.string.challenges_toast_joined_offline_message);
                    } else if (q2iVar instanceof n2i) {
                        uqgVar.J6(R.string.challenges_toast_joined_error_message);
                    } else if (q2iVar instanceof p2i) {
                        ld4 ld4Var2 = ((p2i) q2iVar).a;
                        uqgVar.getClass();
                        uqgVar.K6(new uxd(ld4Var2, uqgVar, (byte) 17));
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
        }
    }
}
