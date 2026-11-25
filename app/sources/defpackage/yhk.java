package defpackage;

import com.mapbox.maps.MapboxMap;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yhk extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ cik k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yhk(cik cikVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = cikVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        cik cikVar = this.k;
        switch (b) {
            case 0:
                yhk yhkVar = new yhk(cikVar, continuation, (byte) 0);
                yhkVar.j = obj;
                return yhkVar;
            case 1:
                yhk yhkVar2 = new yhk(cikVar, continuation, (byte) 1);
                yhkVar2.j = obj;
                return yhkVar2;
            case 2:
                yhk yhkVar3 = new yhk(cikVar, continuation, (byte) 2);
                yhkVar3.j = obj;
                return yhkVar3;
            default:
                yhk yhkVar4 = new yhk(cikVar, continuation, (byte) 3);
                yhkVar4.j = obj;
                return yhkVar4;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        acr acrVar = (acr) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((yhk) create(acrVar, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        cik cikVar = this.k;
        switch (b) {
            case 0:
                acr acrVar = (acr) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    xhk xhkVar = new xhk(cikVar, acrVar);
                    MapboxMap mapboxMap = cikVar.b;
                    if (mapboxMap != null) {
                        mapboxMap.gesturesPlugin(new y31(xhkVar, (byte) 9));
                    }
                    xfi xfiVar = new xfi(cikVar, xhkVar, HttpConstants.CR);
                    this.j = null;
                    this.i = true;
                    if (hzg.f(acrVar, xfiVar, this) == vo6Var) {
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
                acr acrVar2 = (acr) this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    zhk zhkVar = new zhk(cikVar, acrVar2);
                    MapboxMap mapboxMap2 = cikVar.b;
                    if (mapboxMap2 != null) {
                        mapboxMap2.gesturesPlugin(new y31(zhkVar, (byte) 10));
                    }
                    xfi xfiVar2 = new xfi((Object) cikVar, (Object) zhkVar, (byte) 14);
                    this.j = null;
                    this.i = true;
                    if (hzg.f(acrVar2, xfiVar2, this) == vo6Var2) {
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
            case 2:
                acr acrVar3 = (acr) this.j;
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    aik aikVar = new aik(cikVar, acrVar3);
                    MapboxMap mapboxMap3 = cikVar.b;
                    if (mapboxMap3 != null) {
                        mapboxMap3.gesturesPlugin(new y31(aikVar, (byte) 11));
                    }
                    xfi xfiVar3 = new xfi((Object) cikVar, (Object) aikVar, (byte) 15);
                    this.j = null;
                    this.i = true;
                    if (hzg.f(acrVar3, xfiVar3, this) == vo6Var3) {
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
            default:
                acr acrVar4 = (acr) this.j;
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    bik bikVar = new bik(cikVar, acrVar4);
                    MapboxMap mapboxMap4 = cikVar.b;
                    if (mapboxMap4 != null) {
                        mapboxMap4.gesturesPlugin(new y31(bikVar, (byte) 12));
                    }
                    xfi xfiVar4 = new xfi((Object) cikVar, (Object) bikVar, (byte) 16);
                    this.j = null;
                    this.i = true;
                    if (hzg.f(acrVar4, xfiVar4, this) == vo6Var4) {
                        return vo6Var4;
                    }
                } else {
                    if (!z4) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
