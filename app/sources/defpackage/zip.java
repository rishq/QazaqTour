package defpackage;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zip extends lwx implements Function1 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public final /* synthetic */ doj j;
    public final /* synthetic */ String k;
    public final /* synthetic */ String l;
    public final /* synthetic */ String m;
    public final /* synthetic */ Integer n;
    public final /* synthetic */ zae o;
    public final /* synthetic */ Object p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zip(ajp ajpVar, doj dojVar, zae zaeVar, String str, String str2, String str3, Integer num, Continuation continuation) {
        super(1, continuation);
        this.p = ajpVar;
        this.j = dojVar;
        this.o = zaeVar;
        this.k = str;
        this.l = str2;
        this.m = str3;
        this.n = num;
    }

    @Override // defpackage.x23
    public final Continuation create(Continuation continuation) {
        byte b = this.h;
        Object obj = this.p;
        switch (b) {
            case 0:
                return new zip((ajp) obj, this.j, this.o, this.k, this.l, this.m, this.n, continuation);
            default:
                return new zip((ze00) obj, this.j, this.k, this.l, this.m, this.n, this.o, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.h) {
            case 0:
                break;
        }
        return ((zip) create(continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        zae zaeVar = this.o;
        doj dojVar = this.j;
        Object obj2 = this.p;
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
                String str = zaeVar.a;
                this.i = true;
                Object objD = g9eVar.d(jG, this.k, this.l, this.m, this.n, str, this);
                return objD == vo6Var ? vo6Var : objD;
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
                String str2 = zaeVar.a;
                this.i = true;
                Object objE = g9eVar2.e(jG2, this.k, this.l, this.m, this.n, str2, this);
                return objE == vo6Var2 ? vo6Var2 : objE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zip(ze00 ze00Var, doj dojVar, String str, String str2, String str3, Integer num, zae zaeVar, Continuation continuation) {
        super(1, continuation);
        this.p = ze00Var;
        this.j = dojVar;
        this.k = str;
        this.l = str2;
        this.m = str3;
        this.n = num;
        this.o = zaeVar;
    }
}
