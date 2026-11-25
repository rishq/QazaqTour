package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hm7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ yq7 j;
    public final /* synthetic */ int k;
    public final /* synthetic */ vie l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hm7(yq7 yq7Var, int i, vie vieVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = yq7Var;
        this.k = i;
        this.l = vieVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                return new hm7(this.j, this.k, this.l, continuation, (byte) 0);
            default:
                return new hm7(this.j, this.k, this.l, continuation, (byte) 1);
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
        return ((hm7) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object value;
        vie vieVar;
        tfg tfgVarC0;
        Object value2;
        ArrayList arrayList;
        vie vieVar2;
        byte b = this.h;
        int i = this.k;
        yq7 yq7Var = this.j;
        switch (b) {
            case 0:
                e6x e6xVar = yq7Var.V;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    br7 br7Var = (br7) e6xVar.getValue();
                    int i2 = i + 1;
                    tfg tfgVar = br7Var.a;
                    if (tfgVar.b.isEmpty() || i2 > tfgVar.b.size()) {
                        return Unit.a;
                    }
                    do {
                        value = e6xVar.getValue();
                        ArrayList arrayList2 = new ArrayList(tfgVar);
                        vieVar = this.l;
                        arrayList2.add(i2, new w0u(vieVar));
                        tfgVarC0 = isg.c0(arrayList2);
                    } while (!e6xVar.k(value, br7.a(br7Var, tfgVarC0, tfgVarC0.b.size() - 1, null, false, false, 28)));
                    at7 at7Var = yq7Var.N;
                    this.i = true;
                    if (at7Var.l(i, vieVar, br7Var, this) == vo6Var) {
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
                e6x e6xVar2 = yq7Var.V;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    yq7Var.E7();
                    br7 br7Var2 = (br7) e6xVar2.getValue();
                    do {
                        value2 = e6xVar2.getValue();
                        sx5 sx5Var = yq7Var.J;
                        tfg tfgVar2 = br7Var2.a;
                        int i3 = br7Var2.b;
                        sx5Var.getClass();
                        tfgVar2.getClass();
                        List list = tfgVar2.b;
                        arrayList = new ArrayList(tfgVar2);
                        b1u b1uVar = (b1u) list.get(i);
                        vieVar2 = this.l;
                        arrayList.set(i, b1uVar.e(vieVar2));
                        if (arrayList.size() > 1 && (CollectionsKt.d0(arrayList) instanceof z0u) && iz4.j(0, Integer.valueOf(arrayList.size() - 1)).contains(Integer.valueOf(i3))) {
                            vie vieVarC = ((b1u) list.get(0)).c();
                            if (i3 == 0) {
                                vie vieVarA = vie.a(vieVarC, 1.0E-7d + vieVarC.b, 0.0d, 6);
                                arrayList.set(0, new a1u(vieVar2));
                                arrayList.set(arrayList.size() - 1, new y0u(vieVarA));
                            } else if (i3 == list.size() - 1) {
                                arrayList.set(0, new a1u(vieVarC));
                                arrayList.set(arrayList.size() - 1, new y0u(vieVar2));
                            }
                        }
                    } while (!e6xVar2.k(value2, br7.a(br7Var2, isg.c0(arrayList), 0, null, false, false, 30)));
                    at7 at7Var2 = yq7Var.N;
                    pau pauVarI = yq7Var.d.i();
                    this.i = true;
                    if (at7Var2.o(pauVarI, this.k, vieVar2, br7Var2, this) == vo6Var2) {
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
        }
    }
}
