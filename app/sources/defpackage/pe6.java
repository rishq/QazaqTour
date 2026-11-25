package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pe6 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ re6 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pe6(re6 re6Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = re6Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        re6 re6Var = this.j;
        switch (b) {
            case 0:
                pe6 pe6Var = new pe6(re6Var, continuation, (byte) 0);
                pe6Var.i = obj;
                return pe6Var;
            default:
                pe6 pe6Var2 = new pe6(re6Var, continuation, (byte) 1);
                pe6Var2.i = ((gct) obj).b;
                return pe6Var2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((pe6) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                gct gctVar = (gct) obj;
                Object obj3 = gctVar.b;
                return ((pe6) create(gctVar, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        re6 re6Var = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar = re6Var.I1;
                ArrayList arrayList = new ArrayList();
                for (d60 d60Var : (List) obj2) {
                    ArrayList<v30> arrayList2 = d60Var.b;
                    ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
                    for (v30 v30Var : arrayList2) {
                        long j = v30Var.a;
                        arrayList3.add(new Pair(v30Var, d60Var.a));
                    }
                    oz4.w(arrayList, arrayList3);
                }
                e6xVar.l(sjk.l(arrayList));
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                if (gct.b(obj2) == null) {
                    hpr hprVar = re6Var.W;
                    n640 n640Var = re6Var.j;
                    String name = ((j020) obj2).getName();
                    n640Var.getClass();
                    name.getClass();
                    hprVar.g(new k5o(name));
                }
                break;
        }
        return Unit.a;
    }
}
