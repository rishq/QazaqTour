package defpackage;

import java.util.ArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cp8 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ ArrayList k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cp8(ArrayList arrayList, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = arrayList;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ArrayList arrayList = this.k;
        switch (b) {
            case 0:
                cp8 cp8Var = new cp8(arrayList, continuation, (byte) 0);
                cp8Var.j = obj;
                return cp8Var;
            case 1:
                cp8 cp8Var2 = new cp8(arrayList, continuation, (byte) 1);
                cp8Var2.j = obj;
                return cp8Var2;
            default:
                cp8 cp8Var3 = new cp8(arrayList, continuation, (byte) 2);
                cp8Var3.j = obj;
                return cp8Var3;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((cp8) create((xej) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((cp8) create((ouw) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((cp8) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        ArrayList<Pair> arrayList = this.k;
        Continuation continuation = null;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    xej xejVar = (xej) this.j;
                    this.i = true;
                    if (((dp8) xejVar).a(arrayList) == vo6Var) {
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
                    ouw ouwVar = (ouw) this.j;
                    this.i = true;
                    if (((sq8) ouwVar).a(arrayList) == vo6Var2) {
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
                to6 to6Var = (to6) this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                    for (Pair pair : arrayList) {
                        arrayList2.add(ln1.f0(to6Var, null, null, new a10(pair.b, ((Boolean) pair.c).booleanValue(), continuation, (byte) 6), 3));
                    }
                    this.j = null;
                    this.i = true;
                    if (gn1.K(arrayList2, this) == vo6Var3) {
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
