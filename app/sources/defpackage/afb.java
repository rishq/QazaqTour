package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class afb extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public final /* synthetic */ bfb j;
    public final /* synthetic */ String k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ afb(bfb bfbVar, String str, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = bfbVar;
        this.k = str;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        String str = this.k;
        bfb bfbVar = this.j;
        switch (b) {
            case 0:
                return new afb(bfbVar, str, continuation, (byte) 0);
            default:
                return new afb(bfbVar, str, continuation, (byte) 1);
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
        return ((afb) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Object webVar;
        Object objB;
        byte b = this.h;
        String str = this.k;
        bfb bfbVar = this.j;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    int iQ = StringsKt.Q(str, CoreConstants.DASH_CHAR, 0, 6);
                    Long lP0 = iQ > 0 ? StringsKt.p0(10, str.substring(iQ + 1)) : null;
                    if (lP0 != null) {
                        long jLongValue = lP0.longValue();
                        switch (str.substring(0, iQ)) {
                            case "area":
                                webVar = new web(jLongValue);
                                break;
                            case "cityo":
                                webVar = new xeb(jLongValue, apb.CITY);
                                break;
                            case "state":
                                webVar = new xeb(jLongValue, apb.STATE);
                                break;
                            case "country":
                                webVar = new xeb(jLongValue, apb.COUNTRY);
                                break;
                            default:
                                webVar = null;
                                break;
                        }
                    } else {
                        webVar = null;
                    }
                    if (webVar == null) {
                        return null;
                    }
                    if (!(webVar instanceof web)) {
                        if (!(webVar instanceof xeb)) {
                            k530.a();
                            return null;
                        }
                        xeb xebVar = (xeb) webVar;
                        return new veb(Long.valueOf(xebVar.a), "", null, null, 0.0d, null, null, null, dpb.PLACE, xebVar.b, null, null, null, null, 127968);
                    }
                    long j = ((web) webVar).a;
                    this.i = true;
                    objB = bfbVar.b(j, this);
                    if (objB == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                    objB = obj;
                }
                return (veb) objB;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    this.i = true;
                    Object objC = bfbVar.c(str, this);
                    return objC == vo6Var2 ? vo6Var2 : objC;
                }
                if (z2) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
