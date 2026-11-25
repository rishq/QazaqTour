package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kgb extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ lgb j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kgb(lgb lgbVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = lgbVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        lgb lgbVar = this.j;
        switch (b) {
            case 0:
                kgb kgbVar = new kgb(lgbVar, continuation, (byte) 0);
                kgbVar.i = obj;
                return kgbVar;
            case 1:
                kgb kgbVar2 = new kgb(lgbVar, continuation, (byte) 1);
                kgbVar2.i = obj;
                return kgbVar2;
            case 2:
                kgb kgbVar3 = new kgb(lgbVar, continuation, (byte) 2);
                kgbVar3.i = obj;
                return kgbVar3;
            case 3:
                kgb kgbVar4 = new kgb(lgbVar, continuation, (byte) 3);
                kgbVar4.i = obj;
                return kgbVar4;
            case 4:
                kgb kgbVar5 = new kgb(lgbVar, continuation, (byte) 4);
                kgbVar5.i = obj;
                return kgbVar5;
            case 5:
                kgb kgbVar6 = new kgb(lgbVar, continuation, (byte) 5);
                kgbVar6.i = obj;
                return kgbVar6;
            case 6:
                kgb kgbVar7 = new kgb(lgbVar, continuation, (byte) 6);
                kgbVar7.i = obj;
                return kgbVar7;
            case 7:
                kgb kgbVar8 = new kgb(lgbVar, continuation, (byte) 7);
                kgbVar8.i = obj;
                return kgbVar8;
            default:
                kgb kgbVar9 = new kgb(lgbVar, continuation, (byte) 8);
                kgbVar9.i = obj;
                return kgbVar9;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((kgb) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((kgb) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((kgb) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((kgb) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((kgb) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((kgb) create((jgb) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((kgb) create((tfg) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((kgb) create((zkb) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((kgb) create((nuq) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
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
        Object value;
        Object agbVar;
        Object value2;
        Object value3;
        bgb bgbVarA;
        Object value4;
        byte b = this.h;
        byte b2 = 6;
        lgb lgbVar = this.j;
        Continuation continuation = null;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uq50.O(new ced(lgbVar.g, new kgb(lgbVar, continuation, (byte) 5), (byte) 2), (to6) obj2);
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uq50.O(new ced(lgbVar.b.d, new mf9(lgbVar, (Continuation) null, (byte) 6), (byte) 2), (to6) obj2);
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uq50.O(new ced(ued.c(lgbVar.b.d, new v8(continuation, (Object) lgbVar, (byte) 18)), new kgb(lgbVar, continuation, (byte) 8), (byte) 2), (to6) obj2);
                return Unit.a;
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uq50.O(new ced(j740.v(new nfd(lgbVar.i, lgbVar.j, new m01(3, null, (byte) 1))), new kgb(lgbVar, continuation, b2), (byte) 2), (to6) obj2);
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                uq50.O(new ced(lgbVar.h, new kgb(lgbVar, continuation, (byte) 7), (byte) 2), (to6) obj2);
                return Unit.a;
            case 5:
                jgb jgbVar = (jgb) obj2;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = lgbVar.e;
                do {
                    value = e6xVar.getValue();
                    agbVar = (bgb) value;
                    if (agbVar != null) {
                        if (agbVar instanceof agb) {
                            agbVar = agb.a((agb) agbVar, jgbVar.a(), null, null, 6);
                        } else if (agbVar instanceof yfb) {
                            if ((!Intrinsics.f(jgbVar, jgb.d) ? jgbVar : null) != null) {
                                agbVar = new agb(jgbVar.a(), null, (zkb) lgbVar.h.getValue());
                            }
                        }
                    }
                    k530.a();
                    return null;
                } while (!e6xVar.k(value, agbVar));
                return Unit.a;
            case 6:
                tfg tfgVar = (tfg) obj2;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar2 = lgbVar.h;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, zkb.a((zkb) value2, null, tfgVar, 1)));
                return Unit.a;
            case 7:
                zkb zkbVar = (zkb) obj2;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar3 = lgbVar.e;
                do {
                    value3 = e6xVar3.getValue();
                    bgbVarA = (bgb) value3;
                    agb agbVarV = ta20.v(bgbVarA);
                    if (agbVarV != null) {
                        bgbVarA = agb.a(agbVarV, null, null, zkbVar, 3);
                    }
                } while (!e6xVar3.k(value3, bgbVarA));
                return Unit.a;
            default:
                nuq nuqVar = (nuq) obj2;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar4 = lgbVar.h;
                do {
                    value4 = e6xVar4.getValue();
                } while (!e6xVar4.k(value4, zkb.a((zkb) value4, nuqVar, null, 2)));
                return Unit.a;
        }
    }
}
