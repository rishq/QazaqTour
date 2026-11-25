package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wip extends lwx implements Function1 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ doj j;
    public final /* synthetic */ String k;
    public final /* synthetic */ byte l;
    public final /* synthetic */ zae m;
    public final /* synthetic */ Object n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wip(Object obj, doj dojVar, String str, int i, zae zaeVar, Continuation continuation, byte b) {
        super(1, continuation);
        this.h = b;
        this.n = obj;
        this.j = dojVar;
        this.k = str;
        this.l = i;
        this.m = zaeVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        Object obj = this.n;
        switch (b) {
            case 0:
                return new wip((ajp) obj, this.j, this.k, this.l, this.m, continuation, (byte) 0);
            default:
                return new wip((ze00) obj, this.j, this.k, this.l, this.m, continuation, (byte) 1);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((wip) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        zae zaeVar = this.m;
        byte b2 = this.l;
        doj dojVar = this.j;
        Object obj2 = this.n;
        switch (b) {
            case 0:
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
                g9e g9eVar = ((ajp) obj2).a;
                long jG = dojVar.G();
                Integer num = new Integer(b2);
                String str = zaeVar.a;
                this.i = true;
                Object objA = g9eVar.a(jG, this.k, num, str, this);
                return objA == vo6Var ? vo6Var : objA;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (z2) {
                    if (z2) {
                        hzg.W(obj);
                        return obj;
                    }
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                g9e g9eVar2 = ((ze00) obj2).a;
                long jG2 = dojVar.G();
                Integer num2 = new Integer(b2);
                String str2 = zaeVar.a;
                this.i = true;
                Object objB = g9eVar2.b(jG2, this.k, num2, str2, this);
                return objB == vo6Var2 ? vo6Var2 : objB;
        }
    }
}
