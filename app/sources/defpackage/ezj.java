package defpackage;

import com.mapbox.maps.MapView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ezj extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ y3e k;
    public final /* synthetic */ MapView l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ezj(y3e y3eVar, MapView mapView, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = y3eVar;
        this.l = mapView;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        MapView mapView = this.l;
        y3e y3eVar = this.k;
        switch (b) {
            case 0:
                ezj ezjVar = new ezj(y3eVar, mapView, continuation, (byte) 0);
                ezjVar.j = obj;
                return ezjVar;
            case 1:
                ezj ezjVar2 = new ezj(y3eVar, mapView, continuation, (byte) 1);
                ezjVar2.j = obj;
                return ezjVar2;
            case 2:
                ezj ezjVar3 = new ezj(y3eVar, mapView, continuation, (byte) 2);
                ezjVar3.j = obj;
                return ezjVar3;
            default:
                ezj ezjVar4 = new ezj(y3eVar, mapView, continuation, (byte) 3);
                ezjVar4.j = obj;
                return ezjVar4;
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
            case 2:
                break;
        }
        return ((ezj) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        MapView mapView = this.l;
        y3e y3eVar = this.k;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    to6 to6Var = (to6) this.j;
                    this.i = true;
                    if (y3eVar.invoke(to6Var, mapView, this) == vo6Var) {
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
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    to6 to6Var2 = (to6) this.j;
                    this.i = true;
                    if (y3eVar.invoke(to6Var2, mapView, this) == vo6Var2) {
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
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    to6 to6Var3 = (to6) this.j;
                    this.i = true;
                    if (y3eVar.invoke(to6Var3, mapView, this) == vo6Var3) {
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
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                boolean z4 = this.i;
                if (!z4) {
                    hzg.W(obj);
                    to6 to6Var4 = (to6) this.j;
                    this.i = true;
                    if (y3eVar.invoke(to6Var4, mapView, this) == vo6Var4) {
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
