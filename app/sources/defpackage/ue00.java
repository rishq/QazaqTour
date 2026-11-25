package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ue00 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ ze00 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ue00(ze00 ze00Var, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = ze00Var;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        ze00 ze00Var = this.j;
        switch (b) {
            case 0:
                ue00 ue00Var = new ue00(ze00Var, continuation, (byte) 0);
                ue00Var.i = obj;
                return ue00Var;
            case 1:
                ue00 ue00Var2 = new ue00(ze00Var, continuation, (byte) 1);
                ue00Var2.i = obj;
                return ue00Var2;
            case 2:
                ue00 ue00Var3 = new ue00(ze00Var, continuation, (byte) 2);
                ue00Var3.i = obj;
                return ue00Var3;
            default:
                ue00 ue00Var4 = new ue00(ze00Var, continuation, (byte) 3);
                ue00Var4.i = obj;
                return ue00Var4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((ue00) create((h6q) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((ue00) create((aaq) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((ue00) create((aaq) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((ue00) create((ocq) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        Object fctVar2;
        Object fctVar3;
        byte b = this.h;
        ze00 ze00Var = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                h6q h6qVar = (h6q) obj2;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                re00 re00Var = ze00Var.b;
                h6qVar.getClass();
                try {
                    ect ectVar = gct.c;
                    List<s9q> locations = h6qVar.getLocations();
                    ArrayList arrayList = new ArrayList(jz4.q(10, locations));
                    for (s9q s9qVar : locations) {
                        re00Var.a.getClass();
                        s9qVar.getClass();
                        try {
                            ect ectVar2 = gct.c;
                            fctVar2 = rzi.W(s9qVar);
                        } catch (Throwable th) {
                            ect ectVar3 = gct.c;
                            fctVar2 = new fct(th);
                        }
                        hzg.W(fctVar2);
                        arrayList.add((q9q) fctVar2);
                    }
                    fctVar = new qd00(arrayList);
                    break;
                } catch (Throwable th2) {
                    ect ectVar4 = gct.c;
                    fctVar = new fct(th2);
                }
                hzg.W(fctVar);
                return fctVar;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Object objA = d9e.a((aaq) obj2, l1p.Trail);
                hzg.W(objA);
                return objA;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Object objA2 = d9e.a((aaq) obj2, l1p.Trail);
                hzg.W(objA2);
                return objA2;
            default:
                ocq ocqVar = (ocq) obj2;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                re00 re00Var2 = ze00Var.b;
                ocqVar.getClass();
                try {
                    ect ectVar5 = gct.c;
                    fctVar3 = re00Var2.a(ocqVar);
                    break;
                } catch (Throwable th3) {
                    ect ectVar6 = gct.c;
                    fctVar3 = new fct(th3);
                }
                hzg.W(fctVar3);
                return fctVar3;
        }
    }
}
