package defpackage;

import com.mapbox.maps.MapboxMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vhk extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ MapboxMap k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vhk(MapboxMap mapboxMap, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = mapboxMap;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.h) {
            case 0:
                vhk vhkVar = new vhk(this.k, continuation, (byte) 0);
                vhkVar.j = obj;
                return vhkVar;
            case 1:
                vhk vhkVar2 = new vhk(this.k, continuation, (byte) 1);
                vhkVar2.j = obj;
                return vhkVar2;
            case 2:
                vhk vhkVar3 = new vhk(this.k, continuation, (byte) 2);
                vhkVar3.j = obj;
                return vhkVar3;
            default:
                vhk vhkVar4 = new vhk(this.k, continuation, (byte) 3);
                vhkVar4.j = obj;
                return vhkVar4;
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
        return ((vhk) create(acrVar, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        switch (this.h) {
            case 0:
                acr acrVar = (acr) this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    MapboxMap mapboxMap = this.k;
                    uhk uhkVar = new uhk(mapboxMap.subscribeCameraChanged(new thk(acrVar, mapboxMap)), (byte) 0);
                    this.j = null;
                    this.i = true;
                    if (hzg.f(acrVar, uhkVar, this) == vo6Var) {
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
                    MapboxMap mapboxMap2 = this.k;
                    uhk uhkVar2 = new uhk(mapboxMap2.subscribeMapIdle(new thk(acrVar2, mapboxMap2)), (byte) 1);
                    this.j = null;
                    this.i = true;
                    if (hzg.f(acrVar2, uhkVar2, this) == vo6Var2) {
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
                    MapboxMap mapboxMap3 = this.k;
                    uhk uhkVar3 = new uhk(mapboxMap3.subscribeMapLoaded(new thk(acrVar3, mapboxMap3)), (byte) 2);
                    this.j = null;
                    this.i = true;
                    if (hzg.f(acrVar3, uhkVar3, this) == vo6Var3) {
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
                    uhk uhkVar4 = new uhk(this.k.subscribeSourceDataLoaded(new ro8(acrVar4)), (byte) 4);
                    this.j = null;
                    this.i = true;
                    if (hzg.f(acrVar4, uhkVar4, this) == vo6Var4) {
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
