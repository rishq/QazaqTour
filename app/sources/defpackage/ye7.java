package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ye7 extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ mq50 i;
    public final /* synthetic */ cgc j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ye7(Continuation continuation, mq50 mq50Var, cgc cgcVar, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = mq50Var;
        this.j = cgcVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        cgc cgcVar = this.j;
        mq50 mq50Var = this.i;
        switch (b) {
            case 0:
                return new ye7(continuation, mq50Var, cgcVar, (byte) 0);
            case 1:
                return new ye7(continuation, mq50Var, cgcVar, (byte) 1);
            default:
                return new ye7(continuation, mq50Var, cgcVar, (byte) 2);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        to6 to6Var = (to6) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((ye7) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        String str;
        byte b = this.h;
        cgc cgcVar = this.j;
        mq50 mq50Var = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hz0 hz0Var = (hz0) mq50Var.c;
                co0 co0Var = co0.AddToRoute;
                op0 op0Var = op0.CustomRouteBuilder;
                vie vieVar = cgcVar.c;
                double d = vieVar.b;
                double d2 = vieVar.c;
                String str2 = cgcVar.a;
                String str3 = str2 == null ? null : str2;
                String str4 = cgcVar.b;
                hz0Var.b(new tfn(str4 != null ? str4 : null, co0Var, new Double(d), new Double(d2), str3, op0Var));
                break;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((hz0) mq50Var.c).b(new iro(cgcVar != null ? gh0.Cta : gh0.Unknown, (cgcVar == null || (str = cgcVar.b) == null) ? null : str, null, op0.CustomRouteBuilder, qo0.Osm, null, 36));
                break;
            default:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hz0 hz0Var2 = (hz0) mq50Var.c;
                op0 op0Var2 = op0.CustomRouteBuilder;
                String str5 = cgcVar.a;
                String str6 = str5 == null ? null : str5;
                String str7 = cgcVar.b;
                String str8 = str7 == null ? null : str7;
                vie vieVar2 = cgcVar.c;
                hz0Var2.b(new kro(null, null, null, null, null, null, null, str8, co0.AddToRoute, new Double(vieVar2.b), new Double(vieVar2.c), str6, null, null, op0Var2, null, null, null, 32903167));
                break;
        }
        return Unit.a;
    }
}
