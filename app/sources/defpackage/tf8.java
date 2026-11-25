package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tf8 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Function1 i;
    public final /* synthetic */ uhl j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tf8(byte b, uhl uhlVar, Continuation continuation, Function1 function1) {
        super(2, continuation);
        this.h = b;
        this.i = function1;
        this.j = uhlVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        uhl uhlVar = this.j;
        Function1 function1 = this.i;
        switch (b) {
            case 0:
                return new tf8((byte) 0, uhlVar, continuation, function1);
            default:
                return new tf8((byte) 1, uhlVar, continuation, function1);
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
        return ((tf8) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object fctVar;
        byte b = this.h;
        Function1 function1 = this.i;
        uhl uhlVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                List list = (List) uhlVar.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (!StringsKt.T(((wf8) obj2).a)) {
                        arrayList.add(obj2);
                    }
                }
                function1.invoke(arrayList);
                break;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                nml nmlVar = (nml) uhlVar.getValue();
                Object obj3 = null;
                if (nmlVar != null) {
                    try {
                        ect ectVar = gct.c;
                        fctVar = gfj.j0(nmlVar, tos.a.b(mwn.class));
                    } catch (Throwable th) {
                        ect ectVar2 = gct.c;
                        fctVar = new fct(th);
                    }
                    if (!(fctVar instanceof fct)) {
                        obj3 = fctVar;
                    }
                }
                function1.invoke(Boolean.valueOf(obj3 != null));
                break;
        }
        return Unit.a;
    }
}
