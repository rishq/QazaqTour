package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gs extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gs(int i, Continuation continuation, byte b) {
        super(i, continuation);
        this.h = b;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                gs gsVar = new gs(2, continuation, (byte) 0);
                gsVar.i = ((Boolean) obj).booleanValue();
                return gsVar;
            case 1:
                gs gsVar2 = new gs(2, continuation, (byte) 1);
                gsVar2.i = ((Boolean) obj).booleanValue();
                return gsVar2;
            case 2:
                gs gsVar3 = new gs(2, continuation, (byte) 2);
                gsVar3.i = ((Boolean) obj).booleanValue();
                return gsVar3;
            case 3:
                gs gsVar4 = new gs(2, continuation, (byte) 3);
                gsVar4.i = ((Boolean) obj).booleanValue();
                return gsVar4;
            case 4:
                gs gsVar5 = new gs(2, continuation, (byte) 4);
                gsVar5.i = ((Boolean) obj).booleanValue();
                return gsVar5;
            case 5:
                gs gsVar6 = new gs(2, continuation, (byte) 5);
                gsVar6.i = ((Boolean) obj).booleanValue();
                return gsVar6;
            case 6:
                gs gsVar7 = new gs(2, continuation, (byte) 6);
                gsVar7.i = ((Boolean) obj).booleanValue();
                return gsVar7;
            case 7:
                gs gsVar8 = new gs(2, continuation, (byte) 7);
                gsVar8.i = ((Boolean) obj).booleanValue();
                return gsVar8;
            case 8:
                gs gsVar9 = new gs(2, continuation, (byte) 8);
                gsVar9.i = ((Boolean) obj).booleanValue();
                return gsVar9;
            case 9:
                gs gsVar10 = new gs(2, continuation, (byte) 9);
                gsVar10.i = ((Boolean) obj).booleanValue();
                return gsVar10;
            case 10:
                gs gsVar11 = new gs(2, continuation, (byte) 10);
                gsVar11.i = ((Boolean) obj).booleanValue();
                return gsVar11;
            default:
                gs gsVar12 = new gs(2, continuation, (byte) 11);
                gsVar12.i = ((Boolean) obj).booleanValue();
                return gsVar12;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((gs) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return ((gs) create(bool2, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                return ((gs) create(bool3, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                return ((gs) create(bool4, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                Boolean bool5 = (Boolean) obj;
                bool5.booleanValue();
                return ((gs) create(bool5, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                Boolean bool6 = (Boolean) obj;
                bool6.booleanValue();
                return ((gs) create(bool6, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                Boolean bool7 = (Boolean) obj;
                bool7.booleanValue();
                return ((gs) create(bool7, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                Boolean bool8 = (Boolean) obj;
                bool8.booleanValue();
                return ((gs) create(bool8, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                Boolean bool9 = (Boolean) obj;
                bool9.booleanValue();
                return ((gs) create(bool9, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                Boolean bool10 = (Boolean) obj;
                bool10.booleanValue();
                return ((gs) create(bool10, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                Boolean bool11 = (Boolean) obj;
                bool11.booleanValue();
                return ((gs) create(bool11, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                Boolean bool12 = (Boolean) obj;
                bool12.booleanValue();
                return ((gs) create(bool12, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                boolean z = this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(z);
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(!this.i);
            case 2:
                boolean z2 = this.i;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                y.g("ExploreViewModel", "exploreSearchStartedObservable - " + z2);
                return Unit.a;
            case 3:
                boolean z3 = this.i;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(z3);
            case 4:
                boolean z4 = this.i;
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(z4);
            case 5:
                boolean z5 = this.i;
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(z5);
            case 6:
                boolean z6 = this.i;
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(z6);
            case 7:
                boolean z7 = this.i;
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(z7);
            case 8:
                boolean z8 = this.i;
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(z8);
            case 9:
                boolean z9 = this.i;
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(z9);
            case 10:
                boolean z10 = this.i;
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(!z10);
            default:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Boolean.valueOf(this.i);
        }
    }
}
