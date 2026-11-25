package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class uw7 extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public Object j;
    public boolean k;
    public /* synthetic */ boolean l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw7(bvt bvtVar, boolean z, boolean z2, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.j = bvtVar;
        this.k = z;
        this.l = z2;
        this.m = function1;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                return new uw7((bvt) this.j, this.k, this.l, (Function1) obj2, continuation);
            case 1:
                return new uw7(continuation, (bvt) this.j, this.k, this.l, (Function1) obj2);
            default:
                ife ifeVar = ife.b;
                uw7 uw7Var = new uw7((kpe) obj2, continuation);
                uw7Var.l = ((Boolean) obj).booleanValue();
                return uw7Var;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((uw7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((uw7) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((uw7) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        kpe kpeVar;
        byte b = this.h;
        Object obj2 = this.m;
        switch (b) {
            case 0:
                bvt bvtVar = (bvt) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (z) {
                    if (z) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                boolean z2 = !(bvtVar.r() && bvtVar.s()) && this.k;
                bvt bvtVar2 = (bvt) this.j;
                boolean z3 = this.l;
                tw7 tw7Var = new tw7(z2, z3, bvtVar2, null, (Function1) obj2, (byte) 0);
                this.i = true;
                Object objY = bvtVar2.y(z3, tw7Var, this);
                return objY == vo6Var ? vo6Var : objY;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (z4) {
                    if (z4) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                bvt bvtVar3 = (bvt) this.j;
                boolean z5 = this.k;
                tw7 tw7Var2 = new tw7(this.l, z5, bvtVar3, null, (Function1) obj2, (byte) 1);
                this.i = true;
                Object objY2 = bvtVar3.y(z5, tw7Var2, this);
                return objY2 == vo6Var2 ? vo6Var2 : objY2;
            default:
                boolean z6 = this.l;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z7 = this.k;
                if (!z7) {
                    hzg.W(obj);
                    kpe kpeVar2 = (kpe) obj2;
                    bte bteVar = kpeVar2.b;
                    ife ifeVar = ife.b;
                    this.j = kpeVar2;
                    this.l = z6;
                    this.i = z6;
                    this.k = true;
                    Comparable comparableA = bteVar.a(ifeVar, this);
                    if (comparableA == vo6Var3) {
                        return vo6Var3;
                    }
                    obj = comparableA;
                    kpeVar = kpeVar2;
                } else {
                    if (!z7) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z6 = this.i;
                    kpeVar = (kpe) this.j;
                    hzg.W(obj);
                }
                i1r i1rVarZ = chj.Z((nnx) obj);
                kpeVar.getClass();
                return z6 ? gpe.a : new hpe(i1rVarZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw7(kpe kpeVar, Continuation continuation) {
        super(2, continuation);
        ife ifeVar = ife.b;
        this.m = kpeVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uw7(Continuation continuation, bvt bvtVar, boolean z, boolean z2, Function1 function1) {
        super(2, continuation);
        this.j = bvtVar;
        this.k = z;
        this.l = z2;
        this.m = function1;
    }
}
