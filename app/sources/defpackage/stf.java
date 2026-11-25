package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class stf extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ auf j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ stf(auf aufVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = aufVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        auf aufVar = this.j;
        switch (b) {
            case 0:
                stf stfVar = new stf(aufVar, continuation, (byte) 0);
                stfVar.i = obj;
                return stfVar;
            case 1:
                stf stfVar2 = new stf(aufVar, continuation, (byte) 1);
                stfVar2.i = obj;
                return stfVar2;
            case 2:
                stf stfVar3 = new stf(aufVar, continuation, (byte) 2);
                stfVar3.i = obj;
                return stfVar3;
            case 3:
                stf stfVar4 = new stf(aufVar, continuation, (byte) 3);
                stfVar4.i = obj;
                return stfVar4;
            case 4:
                stf stfVar5 = new stf(aufVar, continuation, (byte) 4);
                stfVar5.i = obj;
                return stfVar5;
            default:
                stf stfVar6 = new stf(aufVar, continuation, (byte) 5);
                stfVar6.i = obj;
                return stfVar6;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((stf) create((xwa) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((stf) create((pya) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((stf) create((pya) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((stf) create((qx10) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((stf) create((xwa) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((stf) create((pya) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        hrf hrfVarI;
        hrf hrfVarI2;
        Boolean bool;
        hrf hrfVarI3;
        byte b = this.h;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return auf.h((xwa) obj2);
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                rwa rwaVar = ((pya) obj2).a;
                if (rwaVar != null && (hrfVarI = auf.i(rwaVar)) != null) {
                    return hrfVarI;
                }
                k530.f("Unable to map event response");
                return null;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                rwa rwaVar2 = ((pya) obj2).a;
                if (rwaVar2 != null && (hrfVarI2 = auf.i(rwaVar2)) != null) {
                    return hrfVarI2;
                }
                k530.f("Unable to map event response");
                return null;
            case 3:
                qx10 qx10Var = (qx10) obj2;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                Iterable iterable = qx10Var.a;
                if (iterable == null) {
                    iterable = y9a.b;
                }
                ArrayList arrayList = new ArrayList();
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    hrf hrfVarI4 = auf.i((rwa) it.next());
                    if (hrfVarI4 != null) {
                        arrayList.add(hrfVarI4);
                    }
                }
                iuo iuoVar = qx10Var.b;
                return new tsf(arrayList, iuoVar != null ? iuoVar.b : null, (iuoVar == null || (bool = iuoVar.a) == null) ? false : bool.booleanValue());
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return auf.h((xwa) obj2);
            default:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                rwa rwaVar3 = ((pya) obj2).a;
                if (rwaVar3 != null && (hrfVarI3 = auf.i(rwaVar3)) != null) {
                    return hrfVarI3;
                }
                k530.f("Unable to map event response");
                return null;
        }
    }
}
